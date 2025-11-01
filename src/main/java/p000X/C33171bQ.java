package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.1bQ */
/* loaded from: classes2.dex */
public final class C33171bQ {
    public final C273418w A00;
    public final C273418w A01;
    public final String A02;

    public C33171bQ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = C273518x.A00(65663);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 67553);
        this.A02 = ((FbUserSessionImpl) fbUserSession).A00;
    }

    public static final Integer A00(C33171bQ c33171bQ, boolean z) {
        Integer numA00;
        if (z) {
            C0M4 c0m4 = c33171bQ.A01.A00;
            String strBGH = ((FbSharedPreferences) c0m4.get()).BGH(C28061Ce.A01.A03(AbstractC33181bR.A02, c33171bQ.A02));
            if (strBGH == null) {
                strBGH = "MDS_SHARED_PREFERENCES_DEFAULT_VALUE";
            }
            if (!(!strBGH.equals("MDS_SHARED_PREFERENCES_DEFAULT_VALUE"))) {
                Integer[] numArr = AbstractC33191bS.A00;
                int length = numArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Integer num = numArr[i];
                    String strA00 = AbstractC33191bS.A00(num);
                    String strBGH2 = ((FbSharedPreferences) c0m4.get()).BGH(AbstractC33181bR.A00);
                    if (strBGH2 == null) {
                        strBGH2 = "MDS_SHARED_PREFERENCES_DEFAULT_VALUE";
                    }
                    if (!C24750yX.areEqual(strA00, strBGH2)) {
                        i++;
                    } else if (num.intValue() == 1) {
                        numA00 = C0RG.A01;
                    }
                }
                numA00 = ((C33201bT) c33171bQ.A00.A00.get()).A00();
                c33171bQ.A01(numA00);
            }
        }
        for (Integer num2 : AbstractC33191bS.A00) {
            String strA002 = AbstractC33191bS.A00(num2);
            String strBGH3 = ((FbSharedPreferences) c33171bQ.A01.A00.get()).BGH(C28061Ce.A01.A03(AbstractC33181bR.A02, c33171bQ.A02));
            if (strBGH3 == null) {
                strBGH3 = "MDS_SHARED_PREFERENCES_DEFAULT_VALUE";
            }
            if (C24750yX.areEqual(strA002, strBGH3)) {
                return num2;
            }
        }
        return ((C33201bT) c33171bQ.A00.A00.get()).A00();
    }

    public final void A01(Integer num) {
        C24750yX.A0G(num, 0);
        if (A00(this, false) != num) {
            C48c c48cA0A = C273418w.A0A(this.A01);
            c48cA0A.CkF(C28061Ce.A01.A03(AbstractC33181bR.A02, this.A02), AbstractC33191bS.A00(num));
            c48cA0A.commit();
        }
    }
}
