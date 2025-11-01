package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.7vZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169217vZ extends C1H4 {
    public final int A00;
    public final C29X A01;
    public final C44101wk A02;
    public final C6BA A03;
    public final InterfaceC21908AcS A04;
    public final C168337u4 A05;
    public final List A06;
    public final boolean A07;

    public C169217vZ(C29X c29x, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, C168337u4 c168337u4, List list, int i, boolean z) {
        C24750yX.A0G(c6ba, 2);
        C24750yX.A0G(c168337u4, 3);
        C24750yX.A0G(list, 6);
        this.A02 = c44101wk;
        this.A03 = c6ba;
        this.A05 = c168337u4;
        this.A00 = i;
        this.A04 = interfaceC21908AcS;
        this.A06 = list;
        this.A07 = z;
        this.A01 = c29x;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        AbstractC51872Rq[] abstractC51872RqArr;
        C24750yX.A0G(c479229a, 0);
        InterfaceC21908AcS interfaceC21908AcS = this.A04;
        boolean z2 = this.A07;
        C24750yX.A0G(interfaceC21908AcS, 0);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        if (c131016Ek.A01.A04 || !z2) {
            z = false;
        } else {
            z = true;
            if (c131016Ek.A00 instanceof C6EW) {
            }
        }
        if (z) {
            EnumC51922Rv enumC51922Rv = EnumC51922Rv.GLOBAL;
            C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "message_container_transition");
            c51932RwA00.A03(C2IU.A01);
            c51932RwA00.A02 = new C2S0(175);
            C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, "send_state_text");
            c51932RwA002.A03(C2IU.A00);
            c51932RwA002.A02(0.0f);
            c51932RwA002.A03(C2IU.A03);
            c51932RwA002.A02(0.8f);
            c51932RwA002.A02 = new C2S0(175);
            abstractC51872RqArr = new C51932Rw[]{c51932RwA00, c51932RwA002};
        } else {
            abstractC51872RqArr = new AbstractC51872Rq[0];
        }
        C2S1.A00(c479229a, new C123295rH(abstractC51872RqArr));
        C03R[] c03rArr = {new C03R(C2Y9.A00(C53582a8.class), new C53582a8(195771409088126L))};
        C29Y c29y = C29X.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA00 = new C29X(null, new C123305rI(c41681s6, EnumC51922Rv.GLOBAL, "message_container_transition")).A00(this.A01);
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        c2h4.A00(AbstractC169227va.A00(this.A02, this.A03, interfaceC21908AcS, this.A05, this.A06, this.A00));
        return new C2YA(C2H5.A0g(c41681s6, c2h4, c29xA00, null, null, null, null, null, false), null, c03rArr);
    }
}
