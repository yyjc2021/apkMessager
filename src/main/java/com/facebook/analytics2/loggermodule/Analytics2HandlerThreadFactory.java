package com.facebook.analytics2.loggermodule;

import android.content.Context;
import android.os.HandlerThread;
import p000X.C1BI;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C30091Md;
import p000X.C30111Mf;
import p000X.C4GN;

/* loaded from: classes2.dex */
public class Analytics2HandlerThreadFactory implements C4GN {
    public C30091Md A00 = (C30091Md) C272118f.A01(16569);
    public C30111Mf A01 = (C30111Mf) C272118f.A01(67681);

    public Analytics2HandlerThreadFactory(Context context) {
    }

    @Override // p000X.C4GN
    public HandlerThread AJW(String str, int i) {
        HandlerThread handlerThreadA00;
        C30091Md c30091Md = this.A00;
        synchronized (c30091Md) {
            handlerThreadA00 = ((C1BI) c30091Md.A01.get()).A00(c30091Md.A00, str, i);
        }
        C24750yX.A0G(handlerThreadA00, 0);
        handlerThreadA00.getThreadId();
        return handlerThreadA00;
    }
}
