package p000X;

import java.util.List;

/* renamed from: X.2H4 */
/* loaded from: classes2.dex */
public final class C2H4 implements InterfaceC881248q {
    public final C41681s6 A00;
    public final List A01;

    public C2H4(C41681s6 c41681s6, List list) {
        C24750yX.A0G(c41681s6, 1);
        this.A00 = c41681s6;
        this.A01 = list;
    }

    public final void A00(C1GB c1gb) {
        if (c1gb != null) {
            this.A01.add(c1gb);
        }
    }

    @Override // p000X.InterfaceC881248q
    public C41681s6 AgU() {
        return this.A00;
    }

    @Override // p000X.C49D
    public C41731sB BAl() {
        return AbstractC480329m.A01(this);
    }
}
