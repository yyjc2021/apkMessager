package com.facebook.graphservice.interfaces;

/* loaded from: classes11.dex */
public interface IncrementalResponseSuppressionHandler {
    Class getIncrementalResponseClass();

    String getLabel();

    void onIncrementalResponse(Tree tree);
}
