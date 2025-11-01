package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.35u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C678135u extends M21 {
    public C02C A00;

    public C678135u() {
        C02C c02cA00 = C02C.A06.A00();
        C24750yX.A0G(c02cA00, 1);
        this.A00 = c02cA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.M21
    public void A08(String str) {
        C24750yX.A0G(str, 1);
        this.A00.A01(str, C0RG.A0Y);
    }

    @Override // p000X.M21
    public void A09(String str, int i) {
        C24750yX.A0G(str, 1);
        this.A00.A01(str, i == 1 ? C0RG.A0C : C0RG.A0N);
    }
}
