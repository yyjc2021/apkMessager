package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.5Fe */
/* loaded from: classes4.dex */
public final class C110365Fe {
    public final C273418w A00;
    public final C273418w A01;

    public C110365Fe(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = C273518x.A00(65663);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 67934);
    }

    public final C28061Ce A00(Integer num) {
        C24750yX.A0G(num, 0);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return ((C25A) this.A01.A00.get()).A02();
        }
        if (iIntValue == 1) {
            return ((C25A) C273418w.A0D(this.A01)).A03();
        }
        C25A c25a = (C25A) this.A01.A00.get();
        return iIntValue != 2 ? c25a.A01() : c25a.A00();
    }

    public final void A01(Integer num, Object obj) {
        C24750yX.A0G(num, 0);
        C48c c48cEdit = ((FbSharedPreferences) this.A00.A00.get()).edit();
        c48cEdit.CkH(A00(num), obj);
        c48cEdit.commit();
    }
}
