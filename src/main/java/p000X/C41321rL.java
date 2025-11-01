package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1rL */
/* loaded from: classes2.dex */
public final class C41321rL {
    public final C273418w A08 = C273518x.A00(131091);
    public final C02P A06 = (C02P) C272118f.A01(131141);
    public final C273418w A01 = C273518x.A00(67424);
    public final C273418w A07 = C273518x.A00(67762);
    public final C273418w A04 = C273518x.A00(67656);
    public final C273418w A02 = C273518x.A00(148148);
    public final C273418w A00 = C273518x.A00(67779);
    public final C273418w A03 = C273518x.A00(68039);
    public final C273418w A05 = C273518x.A00(68201);

    public static final C34781ei A00(C41321rL c41321rL) {
        return (C34781ei) c41321rL.A07.A00.get();
    }

    public static final InterfaceC90164Io A01(C41321rL c41321rL) {
        return (InterfaceC90164Io) c41321rL.A08.A00.get();
    }

    public Long A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (this.A06 != C02P.A0Q || ((C1YA) this.A04.A00.get()).A00()) {
            return null;
        }
        A00(this);
        String strA0E = C34781ei.A0E(fbUserSession);
        if (TextUtils.isDigitsOnly(strA0E)) {
            return Long.valueOf(Long.parseLong(strA0E));
        }
        return null;
    }

    public boolean A03() {
        return C37651ju.A00((C37651ju) C273418w.A0D(this.A03)) && C18N.A1X(C1CO.A03(), 72339618771372305L);
    }

    public boolean A04() {
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343054744298960L);
    }

    public boolean A05() {
        return ((MobileConfigUnsafeContext) A01(this)).Ac4(36324423912937003L);
    }

    public boolean A06() {
        return !((C1YA) C273418w.A0D(this.A04)).A00() && A00(this).A0u();
    }

    public boolean A07() {
        return ((C1YA) this.A04.A00.get()).A00();
    }

    public boolean A08() {
        return ((MobileConfigUnsafeContext) A01(this)).Ac4(36324136152225002L);
    }

    public boolean A09() {
        A00(this);
        C1BN.A0C();
        return C18N.A1X(C1CO.A08(), 36321052369962090L);
    }

    public boolean A0A(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) A01(this)).Ac4(36321408848119335L) || ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342182866067829L);
    }

    public boolean A0B(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A00(this);
        return (!(C34781ei.A04(fbUserSession) instanceof C5X2) || ((C45401z8) C273418w.A0D(this.A00)).A0I()) && C18N.A1X(A01(this), 36324673021171510L);
    }

    public boolean A0C(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343123463775819L);
    }

    public boolean A0D(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A05(fbUserSession), 72343604500113479L);
    }

    @NeverInline
    public boolean A0E(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A05(fbUserSession), 72343772003838137L);
    }

    @NeverInline
    public boolean A0F(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A05(fbUserSession), 72341615930776885L);
    }

    public boolean A0G(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343308147697483L);
    }

    public boolean A0H(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return !((C1YA) C273418w.A0D(this.A04)).A00() || (C37651ju.A00((C37651ju) C273418w.A0D(this.A03)) && C18N.A1X(C1CO.A03(), 72339618771372305L));
    }
}
