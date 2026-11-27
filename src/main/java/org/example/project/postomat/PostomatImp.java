package org.example.project.postomat;

import org.example.project.Package;
import org.example.project.PickupCode;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PostomatImp implements Postomat {

    private final List<Cell> cells;
    private final CallCounter counterImp;
    private final PickupCode pickupCode;
    private final Map<Integer, Cell> memory = new HashMap<>();

    private PostomatImp(List<Cell> cells, CellCounterImp counterImp) {
        this.cells = Cell.createCell(20);
        this.counterImp = new CellCounterImp(this.cells);
        this.pickupCode = new PickupCode();
    }

    public static PostomatImp cratePostomat() {
        List<Cell> cellList = Cell.createCell(20);
        CellCounterImp counterCell = new CellCounterImp(cellList);
        return new PostomatImp(cellList, counterCell);
    }

    @Override
    public int deposit(org.example.project.Package pak) {
        Cell cellFree = getFreeCell();
        cellFree.putPackage(pak);
        counterImp.populate();
        int code = pickupCode.getCode();
        memory.put(code, cellFree);
        return code;
    }

    @Override
    public org.example.project.Package retrieve(int code) {
        if (memory.containsKey(code)) {
            Cell cell = memory.get(code);
            Package getPackage = cell.extractPackage();
            memory.remove(code);
            counterImp.release();
            return getPackage;
        }
        return null;
    }

    @Override
    public String toString() {
        return super.toString();
    }

    private Cell getFreeCell() {
        int freeCall = counterImp.getCountFreeCall();
        if (freeCall > 0) {
            Cell cellFree = counterImp.getFreCell();
            return cellFree;
        }
        return null;
    }
}