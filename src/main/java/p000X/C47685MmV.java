package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.MmV, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47685MmV {
    public final MS5 A00;

    public C47685MmV(String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        MS5 ms5 = new MS5();
        ms5.A00 = C1Y9.A02;
        ms5.A01 = C1YE.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = ms5;
    }
}
