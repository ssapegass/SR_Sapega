package calc; 

import java.lang.Math;

/**
 * Клас ExpressionCalculator: Містить логіку обчислення виразу U та перевірку ОДЗ.
 * Використовується для демонстрації ЛР 1-5 у фінальному GUI.
 */
public class ExpressionCalculator {
    
    // Атрибути (поля) класу - параметри виразу
    private double x;
    private double y;
    private double a;
    private double b;
    private double c;

    // Конструктор за замовчуванням
    public ExpressionCalculator() {
        this.x = 0.5;
        this.y = 1.0;
        this.a = 10.0;
        this.b = 5.0;
        this.c = 2.0;
    }
    
    // Конструктор з параметрами (для демонстрації ЛР 5)
    public ExpressionCalculator(double x, double y, double a, double b, double c) {
        this.x = x;
        this.y = y;
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Геттер для x
    public double getX() {
        return x;
    }
    
    // Сеттер для x
    public void setX(double x) {
        this.x = x;
    }

    /**
     * Статичний метод для обчислення U. 
     * Включає перевірку ОДЗ та викидає винятки (ЛР 2, 3).
     * @param x, y, a, b, c - параметри виразу
     * @return значення U
     * @throws IllegalArgumentException якщо порушено ОДЗ
     */
    public static double calculateU_GUI(double x, double y, double a, double b, double c) 
                                                                        throws IllegalArgumentException {
        // 1. Перевірка кореня в чисельнику: b - c >= 0
        if (b - c < 0) {
            throw new IllegalArgumentException("b-c < 0. Вираз під коренем у чисельнику має бути >= 0.");
        }
        // 2. Перевірка кореня в знаменнику: a - b + c > 0
        if (a - b + c <= 0) {
            throw new IllegalArgumentException("a-b+c <= 0. Вираз під коренем у знаменнику має бути > 0.");
        }
        // 3. Перевірка тангенса: y не повинно бути pi/2 + pi*k
        if (Double.isInfinite(Math.tan(y))) {
            throw new IllegalArgumentException("tg(y) не визначений.");
        }

        // Обчислення чисельника: tg^3 y + sin^5 x * sqrt(b-c)
        double numerator = Math.pow(Math.tan(y), 3) + 
                           Math.pow(Math.sin(x), 5) * Math.sqrt(b - c);
                           
        // Обчислення знаменника: sqrt(a-b+c)
        double denominator = Math.sqrt(a - b + c);

        return numerator / denominator;
    }
}