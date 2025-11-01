package p000X;

import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RZA implements InterfaceC56005Ru9, InterfaceC55981Rth, InterfaceC55980Rtg, InterfaceC55773Rp8 {
    public String A00;
    public RZ7 A01;
    public RZB A02;
    public RZC A03;

    public /* synthetic */ RZA(String str, DefaultConstructorMarker defaultConstructorMarker, RZ7 rz7, RZB rzb, RZC rzc, int i) {
        RZ7 rz72 = new RZ7();
        rz72.A03 = null;
        rz72.A02 = null;
        rz72.A00 = null;
        rz72.A01 = null;
        RZB rzb2 = new RZB();
        rzb2.A00 = null;
        rzb2.A01 = null;
        rzb2.A05 = null;
        rzb2.A02 = null;
        rzb2.A04 = null;
        rzb2.A03 = null;
        RZC rzc2 = new RZC();
        rzc2.A00 = null;
        rzc2.A03 = null;
        rzc2.A01 = null;
        rzc2.A02 = null;
        this.A01 = rz72;
        this.A02 = rzb2;
        this.A03 = rzc2;
        this.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC55773Rp8
    public /* bridge */ /* synthetic */ Object AIY() {
        RZ7 rz7AIY = this.A01.AIY();
        RZB rzbAIY = this.A02.AIY();
        RZC rzc = this.A03;
        Boolean bool = rzc.A00;
        Integer num = rzc.A03;
        Integer num2 = rzc.A01;
        Integer num3 = rzc.A02;
        RZC rzc2 = new RZC();
        rzc2.A00 = bool;
        rzc2.A03 = num;
        rzc2.A01 = num2;
        rzc2.A02 = num3;
        String str = this.A00;
        C18P.A1I(rz7AIY, rzbAIY);
        RZA rza = new RZA();
        rza.A01 = rz7AIY;
        rza.A02 = rzbAIY;
        rza.A03 = rzc2;
        rza.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rza;
    }

    @Override // p000X.InterfaceC56005Ru9
    public SUA AYl() {
        return this.A02.A05;
    }

    @Override // p000X.InterfaceC55980Rtg
    public Integer Aik() {
        return this.A01.A00;
    }

    @Override // p000X.InterfaceC56005Ru9
    public RKE Aph() {
        return this.A02.Aph();
    }

    @Override // p000X.InterfaceC56005Ru9
    public Integer Arv() {
        return this.A02.A00;
    }

    @Override // p000X.InterfaceC56005Ru9
    public Integer Arw() {
        return this.A02.A01;
    }

    @Override // p000X.InterfaceC55980Rtg
    public Integer Aub() {
        return this.A01.A01;
    }

    @Override // p000X.InterfaceC56005Ru9
    public Integer B0d() {
        return this.A02.A02;
    }

    @Override // p000X.InterfaceC55981Rth
    public Integer B0e() {
        return this.A03.A01;
    }

    @Override // p000X.InterfaceC55980Rtg
    public Integer B17() {
        return this.A01.A02;
    }

    @Override // p000X.InterfaceC56005Ru9
    public Integer BCI() {
        return this.A02.A04;
    }

    @Override // p000X.InterfaceC55981Rth
    public Integer BCU() {
        return this.A03.A02;
    }

    @Override // p000X.InterfaceC55981Rth
    public Integer BKQ() {
        return this.A03.A03;
    }

    @Override // p000X.InterfaceC55980Rtg
    public Integer BPZ() {
        return this.A01.A03;
    }

    @Override // p000X.InterfaceC55981Rth
    public Boolean BZa() {
        return this.A03.A00;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void Cw9(SUA sua) {
        this.A02.A05 = sua;
    }

    @Override // p000X.InterfaceC55980Rtg
    public void CyH(Integer num) {
        this.A01.A00 = num;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void CzJ(RKE rke) {
        this.A02.CzJ(rke);
    }

    @Override // p000X.InterfaceC56005Ru9
    public void Czp(Integer num) {
        this.A02.A00 = num;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void Czq(Integer num) {
        this.A02.A01 = num;
    }

    @Override // p000X.InterfaceC55980Rtg
    public void D0S(Integer num) {
        this.A01.A01 = num;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void D1P(Integer num) {
        this.A02.A02 = num;
    }

    @Override // p000X.InterfaceC55981Rth
    public void D1Q(Integer num) {
        this.A03.A01 = num;
    }

    @Override // p000X.InterfaceC55980Rtg
    public void D1T(Integer num) {
        this.A01.A02 = num;
    }

    @Override // p000X.InterfaceC55981Rth
    public void D1k(Boolean bool) {
        this.A03.A00 = bool;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void D4O(Integer num) {
        this.A02.A04 = num;
    }

    @Override // p000X.InterfaceC55981Rth
    public void D4P(Integer num) {
        this.A03.A02 = num;
    }

    @Override // p000X.InterfaceC55981Rth
    public void D5g(Integer num) {
        this.A03.A03 = num;
    }

    @Override // p000X.InterfaceC55980Rtg
    public void D6w(Integer num) {
        this.A01.A03 = num;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RZA)) {
            return false;
        }
        RZA rza = (RZA) obj;
        return C24750yX.areEqual(rza.A01, this.A01) && C24750yX.areEqual(rza.A02, this.A02) && C24750yX.areEqual(rza.A03, this.A03) && C24750yX.areEqual(rza.A00, this.A00);
    }

    public int hashCode() {
        return ((this.A01.hashCode() ^ this.A02.hashCode()) ^ this.A03.hashCode()) ^ C18P.A06(this.A00);
    }

    public RZA() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 15);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
