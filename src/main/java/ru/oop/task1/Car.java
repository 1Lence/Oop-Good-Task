package ru.oop.task1;

/**
 * Класс машины.
 * Необходим для перевозки человека Person до точки назначения.
 */
public class Car {
    private Person person;

    /**
     * Создает новый экземпляр класса Car
     * @param person пассажир
     */
    public Car(Person person) {
        this.person = person;
    }

    /**
     * Доехать до необходимой позиции, изменить текущую позицию пассажира.
     * Место назначения, которое может достичь машина вычисляется внутри метода.
     * @param destination новая позиция
     */
    public void rideTo(Position destination) {
        // TODO
    }
}