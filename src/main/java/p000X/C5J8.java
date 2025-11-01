package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.5J8 */
/* loaded from: classes4.dex */
public final class C5J8 implements InterfaceC165397nt {
    public final Context A00;
    public final C61612qq A01;
    public final InterfaceC50466OUd A03;
    public final C32171Yi A04;
    public final C0M4 A02 = new C271818c(16640);
    public final C5J9 A09 = (C5J9) C272118f.A01(49267);
    public final C5JA A05 = (C5JA) C272118f.A01(49268);
    public final C0G3 A0A = (C0G3) C272118f.A01(13);
    public final C0P4 A06 = (C0P4) C272118f.A01(17);
    public final C0M4 A08 = new C271818c(81921);
    public final C02S A07 = (C02S) C272118f.A01(131140);

    public C5J8() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = (C61612qq) AbstractC272018e.A05(16930);
        C32141Yf c32141Yf = (C32141Yf) C272118f.A01(16639);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        this.A04 = c32141Yf.A00(EnumC32161Yh.FBNS_LITE);
        this.A03 = new C44833L7q(this, 1);
    }

    public static C5JF A00(C5J8 c5j8) {
        C61612qq c61612qq = c5j8.A01;
        Context context = c5j8.A00;
        EnumC32161Yh enumC32161Yh = EnumC32161Yh.FBNS_LITE;
        return c61612qq.A05(context, ((C32151Yg) c5j8.A02.get()).A00(enumC32161Yh), enumC32161Yh, c5j8.A04);
    }

    private Integer A01(FbUserSession fbUserSession) {
        C32171Yi c32171Yi = this.A04;
        if (!AbstractC29281Ij.A0A(c32171Yi.A04())) {
            if (c32171Yi.A00() == (this.A0A.A04(fbUserSession) ? 3 : 2)) {
                return c32171Yi.A0B() ? C0RG.A0N : C0RG.A00;
            }
        }
        return C0RG.A0Y;
    }

    public void A02() {
        C5JF c5jfA00 = A00(this);
        c5jfA00.A04();
        c5jfA00.A05();
    }

    public void A03(FbUserSession fbUserSession, boolean z) {
        if (((FbUserSessionImpl) fbUserSession).A04) {
            return;
        }
        Integer numA01 = A01(fbUserSession);
        C5J9 c5j9 = this.A09;
        EnumC32161Yh enumC32161Yh = EnumC32161Yh.FBNS_LITE;
        String strA00 = C5JI.A00(numA01);
        c5j9.A01("FBNS_LITE", strA00, this.A04.A04());
        int iIntValue = numA01.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 3 && iIntValue != 4) {
                throw AnonymousClass001.A0P(strA00);
            }
            Cm4(fbUserSession);
            return;
        }
        C5JA c5ja = this.A05;
        InterfaceC50466OUd interfaceC50466OUd = this.A03;
        if (z) {
            c5ja.A09(fbUserSession, interfaceC50466OUd, enumC32161Yh);
        } else {
            c5ja.A08(fbUserSession, interfaceC50466OUd, enumC32161Yh);
        }
    }

    public void A04(String str, String str2) {
        AbstractC93764aE.A0g();
        A00(this).A08(str, str2);
    }

    public void A05(String str, boolean z) {
        Context context = this.A00;
        if (A01(AbstractC93754aD.A0N(context)) != C0RG.A0Y) {
            this.A06.A01.A00();
            A02();
            C61612qq c61612qq = this.A01;
            EnumC32161Yh enumC32161Yh = EnumC32161Yh.FBNS_LITE;
            C4G1 c4g1A00 = ((C32151Yg) this.A02.get()).A00(enumC32161Yh);
            C32171Yi c32171Yi = this.A04;
            C32171Yi c32171Yi2 = c61612qq.A05(context, c4g1A00, enumC32161Yh, c32171Yi).A02;
            c32171Yi2.A04();
            if (this.A05.A0A(enumC32161Yh, str, z)) {
                c32171Yi.A07();
            }
            c32171Yi2.A04();
        }
    }

    @Override // p000X.InterfaceC165397nt
    public void AFB() {
        A05(C18M.A00(139), true);
    }

    @Override // p000X.InterfaceC50539OXn
    public InterfaceC50466OUd AdO() {
        return this.A03;
    }

    @Override // p000X.InterfaceC50539OXn
    public EnumC32161Yh BDM() {
        return EnumC32161Yh.FBNS_LITE;
    }

    @Override // p000X.InterfaceC50539OXn
    public void Cm4(FbUserSession fbUserSession) throws PackageManager.NameNotFoundException {
        if (((FbUserSessionImpl) fbUserSession).A04) {
            return;
        }
        C5JF c5jfA00 = A00(this);
        c5jfA00.A08("ATTEMPT", null);
        C0K4 c0k4 = ((C5JJ) this.A08.get()).A01;
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0k4.getValue();
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(875314571);
        }
        QuickPerformanceLogger quickPerformanceLogger2 = (QuickPerformanceLogger) c0k4.getValue();
        if (quickPerformanceLogger2 != null) {
            quickPerformanceLogger2.markerPoint(875314571, C46394LzN.A00.A00);
        }
        this.A06.A01(fbUserSession);
        c5jfA00.A06();
    }
}
