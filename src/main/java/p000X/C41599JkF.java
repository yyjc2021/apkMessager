package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.JkF */
/* loaded from: classes8.dex */
public final class C41599JkF {
    public final InterfaceC12540aG A00 = AbstractC93754aD.A0K();
    public final C273418w A01 = C273518x.A00(16437);

    public static final String A00() {
        C271818c c271818cA0F = AbstractC93744aC.A0F();
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c271818cA0F.get();
        C28051Cd c28051Cd = L87.A00;
        String strA3Y = fbSharedPreferences.A3Y(c28051Cd, "");
        if (strA3Y.length() != 0) {
            return strA3Y;
        }
        String strA0e = C18O.A0e();
        C48c c48cEdit = ((FbSharedPreferences) c271818cA0F.get()).edit();
        c48cEdit.CkF(c28051Cd, strA0e);
        c48cEdit.commit();
        return strA0e;
    }
}
