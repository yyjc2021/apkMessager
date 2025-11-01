package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6JC */
/* loaded from: classes4.dex */
public final class C6JC {
    public final C6JD A00;
    public final C0Js A01;
    public final C6JD A02;
    public final C119025j1 A03;

    public C6JC() {
        int iAxU;
        long jAxU;
        int iAxU2;
        long jAxU2;
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        C119025j1 c119025j1 = (C119025j1) C272118f.A01(147559);
        this.A03 = c119025j1;
        this.A01 = c0Js;
        if (c119025j1.A02) {
            iAxU = c119025j1.A00;
        } else {
            iAxU = (int) ((MobileConfigUnsafeContext) c119025j1.A06).AxU(C1DO.A09, 36592077693387188L);
            c119025j1.A00 = iAxU;
            c119025j1.A02 = true;
        }
        int iMax = Math.max(iAxU, 1);
        if (c119025j1.A03) {
            jAxU = c119025j1.A01;
        } else {
            jAxU = ((MobileConfigUnsafeContext) c119025j1.A06).AxU(C1DO.A09, 36592077693452725L);
            c119025j1.A01 = jAxU;
            c119025j1.A03 = true;
        }
        this.A02 = new C6JD(new C6JB(c0Js, iMax, jAxU));
        if (c119025j1.A02) {
            iAxU2 = c119025j1.A00;
        } else {
            iAxU2 = (int) ((MobileConfigUnsafeContext) c119025j1.A06).AxU(C1DO.A09, 36592077693387188L);
            c119025j1.A00 = iAxU2;
            c119025j1.A02 = true;
        }
        int iMax2 = Math.max(iAxU2, 1);
        if (c119025j1.A03) {
            jAxU2 = c119025j1.A01;
        } else {
            jAxU2 = ((MobileConfigUnsafeContext) c119025j1.A06).AxU(C1DO.A09, 36592077693452725L);
            c119025j1.A01 = jAxU2;
            c119025j1.A03 = true;
        }
        this.A00 = new C6JD(new C6JB(c0Js, iMax2, jAxU2));
    }

    public void A00(String str) {
        boolean zAcD;
        C119025j1 c119025j1 = this.A03;
        if (c119025j1.A05) {
            zAcD = c119025j1.A04;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c119025j1.A06).AcD(C1DO.A09, 36310602716611308L);
            c119025j1.A04 = zAcD;
            c119025j1.A05 = true;
        }
        if (zAcD) {
            this.A02.A00.A02(str);
        }
    }

    public void A01(String str) {
        boolean zAcD;
        C119025j1 c119025j1 = this.A03;
        if (c119025j1.A05) {
            zAcD = c119025j1.A04;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c119025j1.A06).AcD(C1DO.A09, 36310602716611308L);
            c119025j1.A04 = zAcD;
            c119025j1.A05 = true;
        }
        if (zAcD) {
            this.A02.A00.A03(str);
        }
    }
}
