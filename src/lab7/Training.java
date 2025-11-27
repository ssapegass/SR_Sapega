package lab7;

/**
 * Training - Інтерфейс для демонстрації поліморфізму та контракту.
 * Всі класи, що імплементують його, повинні мати методи для розминки та тренування.
 */
public interface Training {
    
    // Всі методи абстрактні за замовчуванням
    void warmUp();
    
    void mainPractice();
    
    String getDiscipline(); 
}