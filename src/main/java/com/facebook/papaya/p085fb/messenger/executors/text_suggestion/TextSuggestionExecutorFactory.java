package com.facebook.papaya.p085fb.messenger.executors.text_suggestion;

import android.content.Context;
import android.os.Bundle;
import com.facebook.papaya.client.executor.IExecutorFactory;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutionException;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C4GJ;
import p000X.ECr;

/* loaded from: classes7.dex */
public final class TextSuggestionExecutorFactory extends IExecutorFactory {
    public final String TAG = AnonymousClass001.A0X(this);

    public TextSuggestionExecutorFactory(Context context, Bundle bundle) {
        C20050pB.loadLibrary("papaya-fb-messenger-text-suggestion-executor-mobile");
        C24750yX.A0F(context);
        C4GJ c4gj = (C4GJ) AbstractC29061Hl.A06(AbstractC93754aD.A0M(context), 16585);
        SettableFuture settableFutureA0f = C18N.A0f();
        if (!c4gj.A09(new ECr(settableFutureA0f, 111))) {
            settableFutureA0f.cancel(false);
        }
        try {
            Object obj = settableFutureA0f.get();
            C24750yX.A0C(obj);
            initHybrid(obj);
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    private final native void initHybrid(Object obj);
}
