package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.5xj */
/* loaded from: classes4.dex */
public final class C126635xj implements InterfaceC88784By {
    public C4KU A00;
    public InterfaceC88784By A01;
    public Executor A02;

    @Override // p000X.InterfaceC88784By
    public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        C46J c46j = (C46J) c4Hb;
        InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
        C4ZN c4zn = c46j.A07.A0F;
        C0CO.A02(c4zn);
        final C126665xm c126665xm = new C126665xm(interfaceC877346o, this, c4Hb, interfaceC90394Jt, c4zn);
        this.A01.CjS(new C4L0(c126665xm) { // from class: X.5xn
            @Override // p000X.C4EF
            public /* bridge */ /* synthetic */ void A05(Object obj, int i) {
                if ((i & 1) == 1) {
                    ((C4L0) this).A00.CHQ(obj, i);
                }
            }
        }, c4Hb);
    }
}
