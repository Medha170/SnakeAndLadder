package com.example;

public abstract class BoardEntity {
    protected Cell sourcePt;
    protected Cell destPt;

    BoardEntity(Cell sourcePt, Cell destPt) {
        this.sourcePt = sourcePt;
        this.destPt = destPt;
    }

    public Cell getSourcePt() {
        return sourcePt;
    }

    public Cell getDestPt() {
        return destPt;
    }

    abstract String getEncounterMessage();
}
