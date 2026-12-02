package org.example;

public class MyArrayDataException extends Exception {
    public MyArrayDataException(int row, int col) {
        super ('Неверный данные в ячейке [" + row + "][" + col + "]");
    }
}
