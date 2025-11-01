package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.D8m */
/* loaded from: classes6.dex */
public final class C27830D8m {
    public static final C27830D8m A01 = new C27830D8m();
    public static final C273418w A00 = AbstractC22354AkF.A0G();

    public static final BRS A00(BOR bor, String str) {
        String strA0l;
        C23598BEl c23598BElA0w;
        String strA0t;
        HT4 ht4A0J;
        String strA0l2;
        HT4 ht4A0J2;
        String strA0t2;
        C23598BEl c23598BElA0w2 = bor.A0w();
        if (c23598BElA0w2 == null || (strA0l = c23598BElA0w2.A0l()) == null || (c23598BElA0w = bor.A0w()) == null || (strA0t = c23598BElA0w.A0t(-174080651)) == null || (ht4A0J = C18N.A0J(bor, C23596BEj.class, 1028554796, 1877067334)) == null || (strA0l2 = ht4A0J.A0l()) == null || (ht4A0J2 = C18N.A0J(bor, C23597BEk.class, -28707597, -1082155917)) == null || (strA0t2 = ht4A0J2.A0t(-1383249261)) == null) {
            return null;
        }
        HT4 ht4A0J3 = C18N.A0J(bor, C23597BEk.class, -28707597, -1082155917);
        String strA0t3 = ht4A0J3 != null ? ht4A0J3.A0t(-1562235024) : null;
        boolean booleanValue = bor.getBooleanValue(1565553213);
        C23598BEl c23598BElA0w3 = bor.A0w();
        return new BRS(C0C4.A04(strA0t), c23598BElA0w3 != null ? (EnumC25989CMj) AbstractC22363AkO.A0g(c23598BElA0w3) : null, 0, bor.A0m(), strA0l, str, bor.A0t(-1371925340), null, strA0l2, strA0t3, null, bor.A0t(-1371925340), 1, Long.parseLong(strA0t2), booleanValue);
    }

    public final BRS A01(EnumC25988CMi enumC25988CMi, FbUserSession fbUserSession, BOS bos, String str) {
        String strA0l;
        HT4 ht4A0J;
        String strA0t;
        HT4 ht4A0J2;
        int i;
        String strA0t2;
        String strA0t3;
        C18O.A1K(fbUserSession, 0, bos);
        HT4 ht4A0J3 = C18N.A0J(bos, BF5.class, 1842358085, -1316185557);
        if (ht4A0J3 != null && (strA0l = ht4A0J3.A0l()) != null && (ht4A0J = C18N.A0J(bos, BF5.class, 1842358085, -1316185557)) != null && (strA0t = ht4A0J.A0t(-174080651)) != null) {
            if (enumC25988CMi == EnumC25988CMi.LISTVIEW && AbstractC22357AkI.A0P(A00).A1H(fbUserSession)) {
                ht4A0J2 = bos.A0w();
                if (ht4A0J2 != null) {
                    i = 1365360682;
                    strA0t2 = ht4A0J2.A0t(i);
                }
                strA0t2 = null;
            } else {
                ht4A0J2 = C18N.A0J(bos, BF5.class, 1842358085, -1316185557);
                if (ht4A0J2 != null) {
                    i = -1548283250;
                    strA0t2 = ht4A0J2.A0t(i);
                }
                strA0t2 = null;
            }
            HT4 ht4A0J4 = C18N.A0J(bos, BF3.class, 1028554796, -463968583);
            String strA0l2 = ht4A0J4 != null ? ht4A0J4.A0l() : null;
            HT4 ht4A0J5 = C18N.A0J(bos, BF4.class, -28707597, 382627659);
            if (ht4A0J5 != null && (strA0t3 = ht4A0J5.A0t(-1383249261)) != null) {
                HT4 ht4A0J6 = C18N.A0J(bos, BF4.class, -28707597, 382627659);
                String strA0t4 = ht4A0J6 != null ? ht4A0J6.A0t(-1562235024) : null;
                boolean booleanValue = bos.getBooleanValue(1565553213);
                int intValue = bos.getIntValue(-1559058670);
                BF6 bf6A0w = bos.A0w();
                String strA0t5 = bf6A0w != null ? bf6A0w.A0t(-1807731308) : null;
                BF6 bf6A0w2 = bos.A0w();
                return new BRS(C0C4.A04(strA0t), bf6A0w2 != null ? (EnumC25989CMj) AbstractC22363AkO.A0g(bf6A0w2) : null, 0, bos.A0m(), strA0l, str, strA0t2, strA0t5, strA0l2, strA0t4, null, null, intValue, Long.parseLong(strA0t3), booleanValue);
            }
        }
        return null;
    }
}
