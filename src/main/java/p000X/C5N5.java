package p000X;

import java.io.EOFException;

/* renamed from: X.5N5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5N5 implements InterfaceC161937hv {
    public static final C5N5 A00 = new C5N5();

    @Override // p000X.InterfaceC161937hv
    public /* bridge */ /* synthetic */ Object CgR(C7BF c7bf, float f) throws EOFException {
        boolean z = false;
        if (c7bf.A0E() == C0RG.A00) {
            z = true;
            c7bf.A0I();
        }
        float fA0B = (float) c7bf.A0B();
        float fA0B2 = (float) c7bf.A0B();
        while (c7bf.A0Q()) {
            c7bf.A0N();
        }
        if (z) {
            c7bf.A0K();
        }
        C5N6 c5n6 = new C5N6();
        c5n6.A00 = (fA0B / 100.0f) * f;
        c5n6.A01 = (fA0B2 / 100.0f) * f;
        return c5n6;
    }
}
