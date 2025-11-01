package com.facebook.mobileboost.apps.extra;

import android.os.Process;
import p000X.AbstractC103494sh;
import p000X.AbstractC103504si;
import p000X.C0M4;
import p000X.C271818c;

/* loaded from: classes4.dex */
public class BoostAppJob {
    public final C0M4 A00 = C271818c.A00(68645);

    public static final BoostAppJob A00() {
        return new BoostAppJob();
    }

    public void A01() throws Throwable {
        AbstractC103504si.A00 = true;
        AbstractC103494sh.A00();
        this.A00.get();
        try {
            int[] iArrA00 = AbstractC103504si.A00("(FinalizerDaemon)");
            if (iArrA00.length == 1) {
                int i = iArrA00[0];
                if (i != -1) {
                    Process.getThreadPriority(i);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
