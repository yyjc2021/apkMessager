package p000X;

import android.view.MenuItem;

/* renamed from: X.GtK, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35495GtK implements InterfaceC36405HRf {
    public C273418w A00;
    public C33917Fy6 A01;
    public InterfaceC36404HRe A02;
    public C34127G8d A03;
    public C34110G5w A04;
    public String A05;
    public InterfaceC12750aj A06;

    private final void A00(FOS fos) {
        C34416GQh c34416GQh = this.A02.B0k().A0G;
        C185128nE c185128nE = (C185128nE) C273418w.A0D(this.A00);
        C209149wt c209149wt = new C209149wt();
        c209149wt.A00 = fos;
        c209149wt.A02 = FOQ.A03;
        String str = c34416GQh.A08;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        C34416GQh.A00(c209149wt, c185128nE, c34416GQh, str);
    }

    public void A01() {
        if (this.A02.B0k().A0G.A0E) {
            A00(FOS.A0B);
        }
        C34110G5w c34110G5w = this.A04;
        EnumC32454FKw enumC32454FKw = EnumC32454FKw.EXITED;
        C34110G5w.A00(enumC32454FKw, c34110G5w);
        C34127G8d c34127G8d = c34110G5w.A09;
        if (c34127G8d != null) {
            c34127G8d.A00(enumC32454FKw, C18N.A0c());
        }
        c34110G5w.A09 = null;
        ((C32941FfZ) this.A06.get()).A01 = -1;
        this.A05 = null;
    }

    @Override // p000X.InterfaceC36405HRf
    public void ARx() {
        if (this.A02.B0k().A0G.A0E) {
            A00(FOS.A0A);
        }
        MenuItem menuItem = this.A01.A00.A04;
        if (menuItem != null) {
            menuItem.expandActionView();
        }
    }

    @Override // p000X.InterfaceC36405HRf
    public void ASk() {
        A01();
        MenuItem menuItem = this.A01.A00.A04;
        if (menuItem != null) {
            menuItem.collapseActionView();
        }
    }

    @Override // p000X.InterfaceC36405HRf
    public boolean Bb2() {
        EnumC32454FKw enumC32454FKw = this.A04.A07;
        return (enumC32454FKw == EnumC32454FKw.UNSET || enumC32454FKw == EnumC32454FKw.EXITED) ? false : true;
    }
}
