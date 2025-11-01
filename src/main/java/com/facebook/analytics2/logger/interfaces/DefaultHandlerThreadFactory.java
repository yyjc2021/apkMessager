package com.facebook.analytics2.logger.interfaces;

import android.content.Context;
import android.os.HandlerThread;
import p000X.AbstractC11190Tg;
import p000X.C4GN;

/* loaded from: classes2.dex */
public class DefaultHandlerThreadFactory implements C4GN {
    public DefaultHandlerThreadFactory(Context context) {
    }

    @Override // p000X.C4GN
    public HandlerThread AJW(String str, int i) {
        HandlerThread handlerThread = new HandlerThread(str, i);
        AbstractC11190Tg.A00(handlerThread);
        handlerThread.start();
        return handlerThread;
    }
}
