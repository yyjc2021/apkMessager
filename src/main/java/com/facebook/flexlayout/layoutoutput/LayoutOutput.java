package com.facebook.flexlayout.layoutoutput;

import p000X.C0RG;

/* loaded from: classes6.dex */
public class LayoutOutput {
    public float[] arr;
    public final Object[] measureResults;

    public LayoutOutput(int i) {
        this.measureResults = new Object[i];
        this.arr = new float[C0RG.A00(3).length + (i * C0RG.A00(4).length)];
    }
}
