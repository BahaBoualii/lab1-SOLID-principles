package com.directi.training.ocp.exercise;

public interface Resource {
    public abstract void markFree(int id);
    public abstract void markBusy(int id);
    public abstract boolean isFree(int id);
}
