package org.sebi;


import java.util.List;

public class Brain {
    private List<Double> brainChunks;

    private List<Double> harmonizedChunks;

    public Brain(List<Double> brainChunks) {
        this.brainChunks = brainChunks;
    }

    public Brain() {
    }

    public List<Double> getBrainChunks() {
        return brainChunks;
    }

    public void setBrainChunks(List<Double> brainChunks) {
        this.brainChunks = brainChunks;
    }

    public List<Double> getHarmonizedChunks() {
        return harmonizedChunks;
    }

    public void setHarmonizedChunks(List<Double> harmonizedChunks) {
        this.harmonizedChunks = harmonizedChunks;
    }

}
