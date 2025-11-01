package p000X;

import androidx.media3.common.Timeline;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes10.dex */
public final class Pbw extends RHS {
    public long A00;
    public C132756Mc A01;
    public C6LV A02;
    public Timeline A03;
    public InterfaceC55766Rp1 A04;
    public C53717QYy A05;
    public Rl1 A06;
    public boolean A07;

    @Override // p000X.RHS
    public void A03() {
        A02(this.A03);
    }

    @Override // p000X.RHS
    public void A04() {
    }

    @Override // p000X.InterfaceC55962RtK
    public InterfaceC56198Rxz ALN(C52830Pu9 c52830Pu9, C52620PqR c52620PqR, long j) {
        C53717QYy c53717QYy = this.A05;
        InterfaceC55766Rp1 interfaceC55766Rp1 = this.A04;
        C132756Mc c132756Mc = this.A01;
        long j2 = this.A00;
        Rl1 rl1 = this.A06;
        C53858QhV c53858QhVA00 = C53858QhV.A00(c52830Pu9, super.A04, 0);
        boolean z = this.A07;
        RHP rhp = new RHP();
        rhp.A03 = c53717QYy;
        rhp.A02 = interfaceC55766Rp1;
        rhp.A01 = c132756Mc;
        rhp.A00 = j2;
        rhp.A06 = rl1;
        rhp.A04 = c53858QhVA00;
        rhp.A0A = z;
        C53748QaF c53748QaF = C53748QaF.A03;
        rhp.A05 = new C53748QaF(new C6M3("", c132756Mc));
        rhp.A08 = AnonymousClass001.A0t();
        rhp.A07 = new QZW("SingleSampleMediaPeriod");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rhp;
    }

    @Override // p000X.InterfaceC55962RtK
    public void Bjk() {
    }

    @Override // p000X.InterfaceC55962RtK
    public void Cn0(InterfaceC56198Rxz interfaceC56198Rxz) {
        ((RHP) interfaceC56198Rxz).A07.A00(null);
    }
}
