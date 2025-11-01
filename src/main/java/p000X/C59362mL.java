package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Locale;

/* renamed from: X.2mL */
/* loaded from: classes2.dex */
public final class C59362mL {
    public static String A06;
    public static String A07;
    public final C273418w A02 = C273518x.A00(65663);
    public final C273418w A00 = C273318u.A00(131826);
    public final C1Ed A05 = C1CO.A06();
    public final C273418w A04 = C273518x.A00(131141);
    public final C273418w A01 = C273518x.A00(82891);
    public final C273418w A03 = C273318u.A00(131282);

    private final void A00(FbUserSession fbUserSession, boolean z, String str) {
        if (str == null || AbstractC18130li.A0Q(str)) {
            return;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C24750yX.A0C(lowerCase);
        if (lowerCase.equals(StrictModeDI.empty)) {
            return;
        }
        C22447Aln c22447Aln = (C22447Aln) this.A01.A00.get();
        C24750yX.A0G(fbUserSession, 0);
        if (c22447Aln.A05.Ac4(2324154005280020842L)) {
            if (z || !((FbSharedPreferences) c22447Aln.A04.A00.get()).Ac7(C1YC.A0X, false)) {
                AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A0N), new C29053DmF(c22447Aln, fbUserSession, str, null, 0), AbstractC43031uk.A06(C0RG.A00), 2);
            }
        }
    }

    public static final boolean A01(String str) {
        if (str == null || AbstractC18130li.A0Q(str)) {
            return true;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C24750yX.A0C(lowerCase);
        return lowerCase.equals(StrictModeDI.empty);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A02() {
        String strBGH = A07;
        if (strBGH == null) {
            strBGH = ((FbSharedPreferences) this.A02.A00.get()).BGH(C1YC.A08);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            if (strBGH != null) {
                A07 = strBGH;
                if (A01(strBGH)) {
                    C22I c22iA01 = ((C22447Aln) C273418w.A0D(this.A01)).A01(fbUserSessionA06);
                    if (c22iA01 != null) {
                        C22I.A02(c22iA01, this, fbUserSessionA06, 10);
                        return strBGH;
                    }
                } else {
                    A00(fbUserSessionA06, false, strBGH);
                }
            }
        }
        return strBGH;
    }

    public final void A03(String str, String str2, String str3, String str4) {
        L8B l8b;
        Integer num;
        FbUserSession fbUserSessionA03 = C1BN.A03();
        String strA02 = A02();
        if (A01(str)) {
            if (!A01(strA02)) {
                l8b = (L8B) C273418w.A0D(this.A00);
                num = C0RG.A0c;
                L8B.A02(l8b, num, str2, str3, str4);
            }
        } else if (!C24750yX.areEqual(str, strA02)) {
            boolean z = false;
            if (!A01(str)) {
                String strA022 = A02();
                if (!A01(strA022)) {
                    z = !C24750yX.areEqual(str, strA022);
                }
            }
            l8b = (L8B) C273418w.A0D(this.A00);
            num = z ? C0RG.A0d : C0RG.A0e;
            L8B.A02(l8b, num, str2, str3, str4);
        }
        if (C273418w.A0D(this.A04) == C02P.A0D) {
            if (!A01(str)) {
                if (!A01(A02()) && (!C24750yX.areEqual(str, r1))) {
                    C1Ed c1Ed = this.A05;
                    if (c1Ed.Ac4(18310308871296834L)) {
                        return;
                    }
                    if (AbstractC18130li.A0V(str2, "Fb4aAuthHandler", false) && c1Ed.Ac4(18310308871493445L)) {
                        return;
                    }
                }
            }
            if (A01(str)) {
                C1Ed c1Ed2 = this.A05;
                if (c1Ed2.Ac4(18310308871362371L)) {
                    return;
                }
                if (AbstractC18130li.A0V(str2, "Fb4aAuthHandler", false) && c1Ed2.Ac4(18310308871427908L)) {
                    return;
                }
            }
        }
        A07 = str;
        C48c c48cA0A = C273418w.A0A(this.A02);
        c48cA0A.CkF(C1YC.A08, str);
        c48cA0A.commit();
        A00(fbUserSessionA03, true, str);
    }
}
