package org.example.project.postomat;

import java.util.ArrayList;
import java.util.List;

public class CellCounterImp implements CallCounter {

    private List<Cell> listCell;
    private int countFreeCell;

    protected CellCounterImp(List<Cell> list) {
       this.listCell = list;
       this.countFreeCell = listCell.size();
    }

    @Override
    public void release() {
        countFreeCell++;
    }

    @Override
    public int getCountFreeCall() {
        return countFreeCell;
    }

    @Override
    public void populate() {
        countFreeCell--;
    }

    @Override
    public Cell getFreCell() {
        for (Cell cell : listCell) {
            if (cell.isFree()) {
                return cell;
            }
        }
        throw new RuntimeException("Нет свободных мест");
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
