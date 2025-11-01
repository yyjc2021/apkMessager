package p000X;

import com.google.common.base.Preconditions;

/* loaded from: classes10.dex */
public final class P3I extends P3M implements InterfaceC56164Rx3 {
    public volatile InterfaceC56148Rwn A00;
    public volatile InterfaceC56131RwW A01;

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        P3F p3f = InterfaceC56148Rwn.A01;
        InterfaceC56103Rvt interfaceC56103Rvt = ((P3M) this).A00;
        Preconditions.checkNotNull(interfaceC56103Rvt);
        this.A00 = (InterfaceC56148Rwn) interfaceC56103Rvt.AfJ(p3f);
        P3F p3f2 = InterfaceC56131RwW.A00;
        if (interfaceC56103Rvt.BVx(p3f2)) {
            this.A01 = (InterfaceC56131RwW) interfaceC56103Rvt.AfJ(p3f2);
        }
    }

    @Override // p000X.InterfaceC56169Rx8
    public P3B Auv() {
        P3B p3b = InterfaceC56164Rx3.A00;
        C24750yX.A0D(p3b);
        return p3b;
    }
}
