package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes7.dex */
public final class GLI {
    public static final C28061Ce A06;
    public static final C28061Ce A07;
    public final C273418w A01 = AbstractC93734aB.A0d();
    public final C273418w A02 = C18N.A0L();
    public final C273418w A03 = C273318u.A00(99317);
    public final C273418w A04 = ECG.A0L();
    public final C273418w A05 = C273518x.A00(99243);
    public final C273418w A00 = C273318u.A00(99345);

    static {
        C28061Ce c28061Ce = C1DM.A6u;
        A06 = c28061Ce.A06("bcf_last_timeout_request_ts");
        A07 = c28061Ce.A06("bcf_share_count_after_timeout");
    }

    public final long A00() {
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A04);
        C1BN.A0G(AbstractC272018e.A05(65552));
        c0m4A0I.get();
        long jA0B = C18N.A0B(ECJ.A0S(), 36597407740268349L);
        c0m4A0I.get();
        long jA0B2 = C18N.A0B(ECJ.A0S(), 36597407740202812L);
        c0m4A0I.get();
        long jA0B3 = C18N.A0B(ECJ.A0S(), 36597407740399422L);
        if (jA0B3 > 0) {
            C273418w.A0G(this.A03);
            long jA00 = C3KG.A00();
            if (jA00 > 0) {
                if (jA00 <= jA0B3 && jA0B > 0) {
                    return jA0B;
                }
                if (jA0B2 > 0) {
                    return jA0B2;
                }
            }
        }
        return 1200L;
    }

    public final void A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (C18N.A1X(C273418w.A09(this.A00), 36318870520216250L)) {
            C18P.A13(this.A01.A00, C273418w.A0A(this.A02), A06);
        }
    }

    public final boolean A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (!((FbSharedPreferences) ECJ.A0d(((C33942FyZ) C273418w.A0D(this.A05)).A00)).Ac7(C18O.A0K(AbstractC33610FsU.A00, "sharing_force_bcf_ns_rtr"), false)) {
            if (C18N.A1X(C273418w.A09(this.A04), 36315932762646989L)) {
                C0M4 c0m4 = this.A00.A00;
                if (C18N.A1X(C1CO.A09(c0m4), 36318870520216250L)) {
                    long jA0B = C18N.A0B(C1CO.A09(c0m4), 36600345497048411L);
                    long jA0B2 = C18N.A0B(C1CO.A09(c0m4), 36600345496982874L) * 60000;
                    long jA00 = C273418w.A00(this.A01);
                    C0M4 c0m42 = this.A02.A00;
                    if (jA0B2 >= jA00 - C18N.A0R(c0m42).AxM(A06, 0L)) {
                        if (jA0B > 0) {
                            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
                            C28061Ce c28061Ce = A07;
                            int iAtr = fbSharedPreferencesA0R.Atr(c28061Ce, 0);
                            long j = iAtr;
                            C48c c48cA0U = C18P.A0U(c0m42);
                            if (j >= jA0B) {
                                c48cA0U.Ck8(c28061Ce, 0);
                                c48cA0U.commit();
                            } else {
                                C18O.A1H(c48cA0U, c28061Ce, iAtr);
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
