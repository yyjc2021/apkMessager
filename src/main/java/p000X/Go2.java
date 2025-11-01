package p000X;

import com.google.common.base.Function;

/* loaded from: classes7.dex */
public final class Go2 implements InterfaceC36418HRy {
    public C4G2 A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;
    public C36051h5 A04;
    public C36021h2 A05;
    public Function A06;

    @Override // p000X.C4EX
    public void AEA() {
        C36051h5 c36051h5 = this.A04;
        if (c36051h5 != null) {
            c36051h5.AEA();
        }
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A00 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        C1BN.A0G(AbstractC272018e.A09(this.A03, 65552));
        C36051h5 c36051h5A01 = C36021h2.A01(30);
        this.A04 = c36051h5A01;
        c36051h5A01.A01 = new EGY(obj, this, 3);
        c36051h5A01.A0A();
    }
}
