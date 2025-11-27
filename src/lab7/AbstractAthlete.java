package lab7;

/**
 * AbstractAthlete - Абстрактний клас, що є базовим для всіх спортсменів.
 * Демонструє: абстрактні методи, успадкування, реалізацію інтерфейсу.
 */
public abstract class AbstractAthlete implements Training {
    
    // Атрибути з protected доступом (ЛР 5)
    protected String name;
    protected int age;
    protected String discipline; 
    
    // Конструктор з параметрами (ЛР 5/6)
    public AbstractAthlete(String name, int age, String discipline) {
        this.name = name;
        this.age = age;
        this.discipline = discipline;
    }

    // Реалізація методу warmUp() з інтерфейсу Training 
    // (Успадковується нащадками як звичайний метод)
    @Override
    public void warmUp() {
        System.out.println("  > " + this.name + " (" + this.discipline + ") проводить обов'язкову розминку.");
    }
    
    // Реалізація методу getDiscipline() з інтерфейсу Training
    @Override
    public String getDiscipline() {
        return this.discipline;
    }
    
    // Абстрактний метод, який ПОВИНЕН бути реалізований КОЖНИМ нащадком
    public abstract void compete();

    // Звичайний, реалізований метод (для виведення інформації)
    public void showAthleteInfo() {
        System.out.println("-> Спортсмен: " + this.name + ", Вік: " + this.age);
    }
}