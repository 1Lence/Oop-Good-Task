package ru.oop.task2;

/**
 * Базовый интерфейс транспорта
 */
interface Transport extends Positioned {
    /**
     * Доехать до указанной позиции.
     * Место назначения, которое может достичь машина вычисляется внутри метода.
     * Внутри метода изменяется позиция пассажира.
     * @param newPosition позиция до которой необходимо доехать
     */
    void rideTo(Position newPosition);
}