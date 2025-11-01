package com.facebook.quicksilver.screenshot;

import android.content.Context;
import com.facebook.inject.FbInjector;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.C24750yX;
import p000X.InterfaceC162777jL;
import p000X.L8T;

/* loaded from: classes4.dex */
public final class QuicksilverScreenshotDetector extends L8T {
    public final Set A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public QuicksilverScreenshotDetector() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        super(contextA00);
        this.A00 = Collections.synchronizedSet(new HashSet());
    }

    @Override // p000X.L8T
    public void A02() {
        Set set = this.A00;
        C24750yX.A0B(set);
        synchronized (set) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((InterfaceC162777jL) it.next()).CRl();
            }
        }
    }

    @Override // p000X.C45X
    public String BEC() {
        return "QuicksilverScreenshotDetector";
    }
}
