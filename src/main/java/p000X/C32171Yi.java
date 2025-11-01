package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.build.BuildConstants;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Objects;

/* renamed from: X.1Yi */
/* loaded from: classes2.dex */
public final class C32171Yi {
    public final C4G1 A02;
    public final C30841Pv A04;
    public final EnumC32161Yh A06;
    public final C32151Yg A07;
    public final C0M4 A01 = new C271818c(65663);
    public final C0M4 A05 = new C271818c(114698);
    public final C27661Am A03 = (C27661Am) C272118f.A01(65933);
    public final C0M4 A00 = new C271818c(131160);

    public C32171Yi(EnumC32161Yh enumC32161Yh) {
        C32151Yg c32151Yg = (C32151Yg) C272118f.A01(16640);
        this.A07 = c32151Yg;
        this.A04 = (C30841Pv) C272118f.A01(65570);
        this.A06 = enumC32161Yh;
        this.A02 = c32151Yg.A00(enumC32161Yh);
    }

    public int A00() {
        int iAtr = ((FbSharedPreferences) this.A01.get()).Atr(this.A02.A0B, 0);
        if (iAtr < 0 || iAtr > 3) {
            return 0;
        }
        return iAtr;
    }

    public long A01() {
        return ((FbSharedPreferences) this.A01.get()).AxM(this.A02.A07, 0L);
    }

    public long A02() {
        long jA0D = C18P.A0D(this.A00);
        long jAxM = C18N.A0Q(this.A01).AxM(this.A02.A0E, 0L);
        if (jAxM > 0) {
            return jA0D - jAxM;
        }
        return -1L;
    }

    public String A03() {
        String str = C30851Pw.A00((C30851Pw) this.A05.get()).A01;
        C48c c48cEdit = ((FbSharedPreferences) this.A01.get()).edit();
        c48cEdit.CkF(this.A02.A09, str);
        c48cEdit.commit();
        return str;
    }

    public String A04() {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A01.get();
        C28051Cd c28051Cd = this.A02.A0C;
        C24750yX.A0G(c28051Cd, 1);
        return ((C19F) fbSharedPreferences).A3Y(c28051Cd, "");
    }

    public String A05() {
        switch (this.A06) {
            case ADM:
                return "https://api.amazon.com/messaging/registrations/";
            case NNA:
                return "https://nnapi.ovi.com/nnapi/2.0/send";
            case FCM:
                return "https://fcm.googleapis.com/fcm/send";
            case GCM:
            case GCM_V3:
                return C18N.A1W(C18N.A0Q(this.A01), this.A02.A04) ? "" : "https://android.googleapis.com/gcm/send";
            case FBNS:
            case FBNS_LITE:
                return AbstractC93724aA.A00(86);
            default:
                throw AnonymousClass001.A0P("Unsupported push notification service type.");
        }
    }

    public String A06(FbUserSession fbUserSession) {
        String strA02 = this.A04.A02(fbUserSession, C1QL.A0u);
        if (strA02 == null) {
            strA02 = "";
        }
        C48c c48cA0V = C18P.A0V(this.A01);
        c48cA0V.CkF(this.A02.A01, strA02);
        c48cA0V.commit();
        return strA02;
    }

    public void A07() {
        C48c c48cA0V = C18P.A0V(this.A01);
        C4G1 c4g1 = this.A02;
        c48cA0V.CkF(c4g1.A0C, "");
        c48cA0V.CkF(c4g1.A0D, "");
        c48cA0V.Ck8(c4g1.A08, 0);
        c48cA0V.CkF(c4g1.A09, "");
        c48cA0V.CkF(c4g1.A01, "");
        c48cA0V.CkB(c4g1.A05, C18P.A0D(this.A00));
        C48c c48cPutBoolean = c48cA0V.putBoolean(c4g1.A03, false);
        c48cPutBoolean.Co4(c4g1.A06);
        c48cPutBoolean.CkF(c4g1.A0F, "");
        c48cPutBoolean.commit();
    }

    public void A08() {
        C48c c48cA0V = C18P.A0V(this.A01);
        c48cA0V.CkB(this.A02.A0E, C18P.A0D(this.A00));
        c48cA0V.commit();
    }

    public void A09() {
        C18N.A1I(C18P.A0V(this.A01), this.A02.A03, false);
    }

    public void A0A(FbUserSession fbUserSession, String str, int i) {
        long jA0D = C18P.A0D(this.A00);
        C48c c48cA0V = C18P.A0V(this.A01);
        C4G1 c4g1 = this.A02;
        c48cA0V.CkF(c4g1.A0C, str);
        c48cA0V.CkB(c4g1.A05, jA0D);
        c48cA0V.CkB(c4g1.A07, jA0D);
        c48cA0V.CkB(c4g1.A06, jA0D);
        c48cA0V.Ck8(c4g1.A08, BuildConstants.A00());
        c48cA0V.CkF(c4g1.A09, C30851Pw.A01(this.A05.get()));
        String strA02 = this.A04.A02(fbUserSession, C1QL.A0u);
        C28051Cd c28051Cd = c4g1.A01;
        if (strA02 != null) {
            c48cA0V.CkF(c28051Cd, strA02);
        } else {
            c48cA0V.Co4(c28051Cd);
        }
        boolean z = false;
        if (i != A00()) {
            z = true;
            c48cA0V.Ck8(c4g1.A0B, i);
        }
        if (!Objects.equal(A04(), str) || z || A0C() || A0B() || A0E(fbUserSession)) {
            c48cA0V.putBoolean(c4g1.A03, false);
        }
        c48cA0V.commit();
    }

    public boolean A0B() {
        return BuildConstants.A00() != ((FbSharedPreferences) this.A01.get()).Atr(this.A02.A08, Integer.MIN_VALUE);
    }

    public boolean A0C() {
        return !C19F.A03(this.A02.A09, C18N.A0Q(this.A01)).equals(C30851Pw.A01(this.A05.get()));
    }

    public boolean A0D() {
        return ((FbSharedPreferences) this.A01.get()).Ac7(this.A02.A03, false);
    }

    public boolean A0E(FbUserSession fbUserSession) {
        return !C19F.A03(this.A02.A01, C18N.A0Q(this.A01)).equals(this.A04.A02(fbUserSession, C1QL.A0u));
    }
}
