package com.facebook.messaging.screenshotdetection;

import android.content.Context;
import com.facebook.inject.FbInjector;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.C06G;
import p000X.C24750yX;
import p000X.InterfaceC162457il;
import p000X.L8T;

/* loaded from: classes4.dex */
public final class ThreadScreenshotDetector extends L8T {
    public final Set A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public ThreadScreenshotDetector() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        super(contextA00);
        Set setSynchronizedSet = Collections.synchronizedSet(new C06G());
        C24750yX.A0C(setSynchronizedSet);
        this.A00 = setSynchronizedSet;
    }

    @Override // p000X.L8T
    public void A02() {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC162457il) it.next()).CRk();
        }
    }

    @Override // p000X.C45X
    public String BEC() {
        return "ThreadScreenshotDetector";
    }
}
