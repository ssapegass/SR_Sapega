package lab7;

/**
 * TeamSport - Конкретний клас. 
 * Успадковує AbstractAthlete, демонструє агрегацію (teamSize), 
 * конструктори та перевантаження/перевизначення (ЛР 6).
 */
public class TeamSport extends AbstractAthlete {
    
    private int teamSize; 

    // 1. Конструктор з параметрами (викликає конструктор предка)
    public TeamSport(String name, int age, String discipline, int teamSize) {
        // Виклик конструктора AbstractAthlete (службове слово super)
        super(name, age, discipline); 
        this.teamSize = teamSize;
    }
    
    // 2. Конструктор за замовчуванням (ЛР 6)
    public TeamSport() {
        // Виклик конструктора AbstractAthlete за замовчуванням
        this("Невідомий гравець", 20, "Футбол", 11);
    }
    
    // Реалізація абстрактного методу mainPractice() з інтерфейсу Training
    @Override
    public void mainPractice() {
        System.out.println("  > " + this.name + " проводить командне тренування з " + this.discipline + ".");
    }

    // Реалізація абстрактного методу compete() з AbstractAthlete
    @Override
    public void compete() {
        System.out.println("  > " + this.name + " бере участь у змаганнях (команда з " + this.teamSize + " гравців).");
    }

    // Перевантаження методу showAthleteInfo (ЛР 6)
    public void showAthleteInfo(String clubName) {
        // Виклик методу предка (службове слово super)
        super.showAthleteInfo(); 
        System.out.println("  > Гравець клубу: " + clubName);
    }
    
    // Звичайний метод для виводу детальної інформації
    public void showTeamInfo() {
        System.out.println("  > Назва дисципліни: " + super.getDiscipline() + ", Розмір команди: " + this.teamSize);
    }
}