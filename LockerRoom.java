public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }

    public String addLocker(int size) {
        if (count >= lockers.length) {
            return "Error: locker room is full";
        }
        if (size < 1 || size > 100) {
            return "Error: a locker size must be 1-100";
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
        return null; // null означает успех без ошибки
    }

    public String put(Student student) {
        // Правило 3: у студента может быть только один шкафчик
        if (findLockerByStudentName(student.getName()) != null) {
            return "Error: " + student.getName() + " already has a locker";
        }

        // Правило 2: самый маленький свободный шкафчик, куда поместится сумка
        // Если размеры равны, выбираем с меньшим номером (строгое <)
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                if (best == null || current.getSize() < best.getSize()) {
                    best = current;
                }
            }
        }

        if (best == null) {
            return "Error: no free locker for " + student.getName();
        }

        best.put(student);
        return student.getName() + " -> locker " + best.getNumber() + " (" + best.getSize() + " l)";
    }

    public String take(String name) {
        Locker locker = findLockerByStudentName(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        locker.take();
        return name + " took the bag from locker " + locker.getNumber();
    }

    public String where(String name) {
        Locker locker = findLockerByStudentName(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        return name + ": locker " + locker.getNumber();
    }

    public String getStatus() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(lockers[i].toString()).append("\n");
        }
        return sb.toString().trim();
    }

    public String getReport() {
        StringBuilder sb = new StringBuilder();
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyInOccupied = 0;

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            sb.append(l.toReportString()).append("\n");
            if (l.isFree()) {
                freeVolume += l.getSize();
            } else {
                occupiedCount++;
                occupiedVolume += l.getSize();
                bagsVolume += l.getOwner().getBagSize();
                emptyInOccupied += l.getEmptySpace();
            }
        }

        sb.append("Occupied lockers: ").append(occupiedCount).append(" of ").append(count).append("\n");
        sb.append("Free volume: ").append(freeVolume).append(" l\n");
        sb.append("Occupied volume: ").append(occupiedVolume).append(" l (bags ")
                .append(bagsVolume).append(" l, empty ").append(emptyInOccupied).append(" l)");
        return sb.toString();
    }

    private Locker findLockerByStudentName(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }
}