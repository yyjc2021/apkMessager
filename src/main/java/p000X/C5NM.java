package p000X;

import android.graphics.Color;

/* renamed from: X.5NM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5NM implements InterfaceC161937hv {
    public static final C5NM A00 = new C5NM();

    @Override // p000X.InterfaceC161937hv
    public /* bridge */ /* synthetic */ Object CgR(C7BF c7bf, float f) throws NumberFormatException, C155077Mc {
        boolean z = false;
        if (c7bf.A0E() == C0RG.A00) {
            z = true;
            c7bf.A0I();
        }
        double dA0B = c7bf.A0B();
        double dA0B2 = c7bf.A0B();
        double dA0B3 = c7bf.A0B();
        double dA0B4 = c7bf.A0E() == C0RG.A0u ? c7bf.A0B() : 1.0d;
        if (z) {
            c7bf.A0K();
        }
        if (dA0B <= 1.0d && dA0B2 <= 1.0d && dA0B3 <= 1.0d) {
            dA0B *= 255.0d;
            dA0B2 *= 255.0d;
            dA0B3 *= 255.0d;
            if (dA0B4 <= 1.0d) {
                dA0B4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dA0B4, (int) dA0B, (int) dA0B2, (int) dA0B3));
    }
}
