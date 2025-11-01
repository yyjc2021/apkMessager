package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class MWT {
    public FbUserSession A00;

    public final void A00(String str, String str2) {
        C46087Lpo c46087Lpo;
        C24750yX.A0I(str, str2);
        FbUserSession fbUserSession = this.A00;
        C46973MYs c46973MYsA00 = AbstractC47238Mel.A00(fbUserSession);
        synchronized (c46973MYsA00) {
            c46087Lpo = (C46087Lpo) c46973MYsA00.A01.get(str);
        }
        if (c46087Lpo != null) {
            if (c46087Lpo.A04) {
                Long l = c46087Lpo.A01;
                if (l == null) {
                    return;
                }
                ((C37781kC) AbstractC29061Hl.A06(fbUserSession, 65700)).A0C(4, l.longValue());
            } else {
                String str3 = c46087Lpo.A03;
                if (str3 == null) {
                    return;
                }
                ((C140186hC) AbstractC29061Hl.A06(fbUserSession, 66927)).A02(str3, c46087Lpo.A02, 4, c46087Lpo.A00);
            }
            synchronized (c46973MYsA00) {
                c46973MYsA00.A01.remove(str);
            }
        }
    }
}
