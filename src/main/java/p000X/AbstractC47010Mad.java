package p000X;

import android.os.Bundle;

/* renamed from: X.Mad, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47010Mad {
    public static final LDW A00(Bundle bundle, int i, boolean z) {
        LDW ldw = new LDW();
        bundle.putBoolean("MSGBloksScreenFragment:is_elevated", z);
        bundle.putInt("MSGBloksScreenFragment:default_height_pct", i);
        ldw.setArguments(bundle);
        return ldw;
    }
}
