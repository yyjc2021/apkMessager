package p000X;

import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RZ9 implements InterfaceC56005Ru9, InterfaceC55980Rtg, InterfaceC55773Rp8 {
    public RZ7 A00;
    public RZB A01;

    public /* synthetic */ RZ9(DefaultConstructorMarker defaultConstructorMarker, RZ7 rz7, RZB rzb, int i) {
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
        this.A00 = rz72;
        this.A01 = rzb2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC55773Rp8
    public /* bridge */ /* synthetic */ Object AIY() {
        RZ7 rz7AIY = this.A00.AIY();
        RZB rzbAIY = this.A01.AIY();
        C18P.A1I(rz7AIY, rzbAIY);
        RZ9 rz9 = new RZ9();
        rz9.A00 = rz7AIY;
        rz9.A01 = rzbAIY;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rz9;
    }

    @Override // p000X.InterfaceC56005Ru9
    public SUA AYl() {
        return this.A01.A05;
    }

    @Override // p000X.InterfaceC55980Rtg
    public Integer Aik() {
        return this.A00.A00;
    }

    @Override // p000X.InterfaceC56005Ru9
    public RKE Aph() {
        return this.A01.Aph();
    }

    @Override // p000X.InterfaceC56005Ru9
    public Integer Arv() {
        return this.A01.A00;
    }

    @Override // p000X.InterfaceC56005Ru9
    public Integer Arw() {
        return this.A01.A01;
    }

    @Override // p000X.InterfaceC55980Rtg
    public Integer Aub() {
        return this.A00.A01;
    }

    @Override // p000X.InterfaceC56005Ru9
    public Integer B0d() {
        return this.A01.A02;
    }

    @Override // p000X.InterfaceC55980Rtg
    public Integer B17() {
        return this.A00.A02;
    }

    @Override // p000X.InterfaceC56005Ru9
    public Integer BCI() {
        return this.A01.A04;
    }

    @Override // p000X.InterfaceC55980Rtg
    public Integer BPZ() {
        return this.A00.A03;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void Cw9(SUA sua) {
        this.A01.A05 = sua;
    }

    @Override // p000X.InterfaceC55980Rtg
    public void CyH(Integer num) {
        this.A00.A00 = num;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void CzJ(RKE rke) {
        this.A01.CzJ(rke);
    }

    @Override // p000X.InterfaceC56005Ru9
    public void Czp(Integer num) {
        this.A01.A00 = num;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void Czq(Integer num) {
        this.A01.A01 = num;
    }

    @Override // p000X.InterfaceC55980Rtg
    public void D0S(Integer num) {
        this.A00.A01 = num;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void D1P(Integer num) {
        this.A01.A02 = num;
    }

    @Override // p000X.InterfaceC55980Rtg
    public void D1T(Integer num) {
        this.A00.A02 = num;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void D4O(Integer num) {
        this.A01.A04 = num;
    }

    @Override // p000X.InterfaceC55980Rtg
    public void D6w(Integer num) {
        this.A00.A03 = num;
    }

    public RZ9() {
        this(null, null, null, 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
