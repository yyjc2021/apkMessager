package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.EzW */
/* loaded from: classes7.dex */
public abstract class AbstractC32132EzW extends EUE {
    public final C1737989p A00;
    public final String A01;

    public AbstractC32132EzW(C1737989p c1737989p, String str, String str2) {
        ((EUE) this).A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = str2;
        this.A00 = c1737989p;
    }

    public void A07(InterfaceC36417HRx interfaceC36417HRx) {
        ((EGB) this).A00.add(interfaceC36417HRx);
        this.A00.BDZ(interfaceC36417HRx, ((EUE) this).A00);
    }
}
