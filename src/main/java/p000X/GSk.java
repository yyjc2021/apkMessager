package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GSk {
    public final C273418w A00 = C273318u.A00(100605);

    public static final EU2 A00(FOX fox, FOI foi, FbUserSession fbUserSession, ThreadKey threadKey, GSk gSk, String str) {
        return ((C34135G8m) C273418w.A0D(gSk.A00)).A00(fox, foi, null, fbUserSession, threadKey, str);
    }

    public static String A01(AbstractC09640Lv abstractC09640Lv, ThreadKey threadKey, Long l) {
        abstractC09640Lv.A07("id", A02(threadKey, l));
        return "id";
    }

    public static final String A02(ThreadKey threadKey, Long l) {
        String strA0r;
        String string;
        return (l == null || (string = l.toString()) == null) ? (threadKey == null || (strA0r = AbstractC165617oR.A0r(threadKey.A04)) == null) ? "" : strA0r : string;
    }

    public static final void A03(FOX fox, FbUserSession fbUserSession, ThreadKey threadKey, GSk gSk) {
        AbstractC93754aD.A1K(fbUserSession, fox);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1777)), 141);
        if (C0JZ.A00(c56332fOA0I)) {
            ETL etl = new ETL();
            String strA01 = A01(etl, threadKey, null);
            ETK etk = new ETK();
            ECG.A1E(etk, strA01, -1L);
            ECJ.A0u(c56332fOA0I, A00(fox, null, fbUserSession, threadKey, gSk, ""), etl, etk);
        }
    }

    public static final void A04(FOX fox, FbUserSession fbUserSession, ThreadKey threadKey, GSk gSk) {
        AbstractC93754aD.A1K(fbUserSession, fox);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1778)), 142);
        if (C0JZ.A00(c56332fOA0I)) {
            ETN etn = new ETN();
            String strA01 = A01(etn, threadKey, null);
            ETM etm = new ETM();
            ECG.A1E(etm, strA01, -1L);
            ECJ.A0u(c56332fOA0I, A00(fox, null, fbUserSession, threadKey, gSk, ""), etn, etm);
        }
    }

    public static final void A05(FOX fox, FbUserSession fbUserSession, ThreadKey threadKey, GSk gSk) {
        AbstractC93754aD.A1K(fbUserSession, fox);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1781)), 145);
        if (C0JZ.A00(c56332fOA0I)) {
            ETT ett = new ETT();
            String strA01 = A01(ett, threadKey, null);
            ETS ets = new ETS();
            ECG.A1E(ets, strA01, -1L);
            ECJ.A0u(c56332fOA0I, A00(fox, null, fbUserSession, threadKey, gSk, ""), ett, ets);
        }
    }
}
