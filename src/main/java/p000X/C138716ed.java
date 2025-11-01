package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Locale;

/* renamed from: X.6ed */
/* loaded from: classes4.dex */
public final class C138716ed {
    public final C273418w A00 = C273318u.A00(68353);

    public static final Integer A00(String str) {
        String strA0t = AbstractC93754aD.A0t(str);
        if (strA0t.equals("MEDIA_LABEL")) {
            return C0RG.A00;
        }
        if (strA0t.equals("POST_COVER")) {
            return C0RG.A01;
        }
        if (strA0t.equals("POST_LABEL")) {
            return C0RG.A0C;
        }
        if (strA0t.equals("WARNING_SCREENS")) {
            return C0RG.A0N;
        }
        throw AnonymousClass001.A0L(strA0t);
    }

    public static final C03R A01(C58462jc c58462jc) {
        String strA0t;
        int i;
        String strA0t2 = c58462jc.A0t(-1342710015);
        if (strA0t2 == null || (strA0t = c58462jc.A0t(-1342911918)) == null) {
            return null;
        }
        if (strA0t2.length() > 0) {
            try {
                A00(strA0t2);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        int iIntValue = A00(strA0t2).intValue();
        if (iIntValue == 0 || iIntValue == 2) {
            i = 6;
        } else {
            if (iIntValue != 1 && iIntValue != 3) {
                return null;
            }
            i = 7;
        }
        return C18N.A17(Integer.valueOf(i), AbstractC203389kh.A00(EnumC179148bW.A06, strA0t).name());
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A02(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS) {
        C118275hO c118275hOAzx;
        C58462jc c58462jcA0x;
        C03R c03rA01;
        C24750yX.A0G(fbUserSession, 0);
        if (interfaceC22305AjS != null && (c118275hOAzx = interfaceC22305AjS.Azx()) != null && (c58462jcA0x = c118275hOAzx.A0x()) != null && (c03rA01 = A01(c58462jcA0x)) != null && c03rA01.first != null) {
            String strA0t = c58462jcA0x.A0t(-1342911918);
            if (strA0t != null) {
                Locale locale = Locale.getDefault();
                C24750yX.A0C(locale);
                if (!strA0t.equals(AbstractC93734aB.A1B(locale, "AI_GENERATED_CONTENT")) || !C18N.A1X(C1CO.A03(), 72340752641890128L)) {
                    if (C18N.A1X(C273418w.A09(this.A00), 36312956351944898L)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
