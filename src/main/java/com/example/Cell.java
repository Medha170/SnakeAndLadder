package com.example;

public class Cell {
    private int row;
    private int col;
    private int val;

    public Cell(int row, int col, int val) {
        this.row = row;
        this.col = col;
        this.val = val;
    }

    public int getVal() {
        return val;
    }

    @Override
    public String toString() {
        return "Cell{" +
               "val=" + val +
               '}';
    }
}
