package com.facebook.papaya.p085fb.messenger.executors.text_suggestion.synthetic;

import android.content.Context;
import android.os.Bundle;
import com.facebook.papaya.client.executor.IExecutorFactory;
import p000X.C20050pB;
import p000X.C33462Fq1;

/* loaded from: classes7.dex */
public final class SyntheticTextSuggestionExecutorFactory extends IExecutorFactory {
    public static final C33462Fq1 Companion = new C33462Fq1();

    public SyntheticTextSuggestionExecutorFactory(Context context, Bundle bundle) {
        C20050pB.loadLibrary("papaya-fb-messenger-text-suggestion-executor-mobile-synthetic");
        initHybrid();
    }

    private final native void initHybrid();
}
