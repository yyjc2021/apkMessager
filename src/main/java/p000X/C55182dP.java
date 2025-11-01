package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.2dP */
/* loaded from: classes2.dex */
public final class C55182dP {
    public final C273418w A00;
    public final C28051Cd A01;

    public C55182dP() {
        C4JC c4jcA06 = AbstractC28041Cc.A04.A06("language_pack_debug/");
        C24750yX.A0C(c4jcA06);
        this.A01 = (C28051Cd) c4jcA06;
        this.A00 = C273518x.A00(65663);
    }

    public final void A00(String str, String str2, boolean z) {
        C24750yX.A0G(str, 0);
        C4JC c4jcA06 = this.A01.A06(str);
        C24750yX.A0C(c4jcA06);
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(':');
        sb.append(z);
        String string = sb.toString();
        C48c c48cEdit = ((FbSharedPreferences) this.A00.A00.get()).edit();
        c48cEdit.CkF((C28051Cd) c4jcA06, string);
        c48cEdit.commit();
    }
}
