package p000X;

import android.os.Build;
import android.os.Trace;

/* renamed from: X.SnA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57431SnA {
    public static final void A00(String str, long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            Trace.setCounter(str, j);
        }
    }
}
