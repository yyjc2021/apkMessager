package p000X;

import android.net.Uri;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5nS */
/* loaded from: classes4.dex */
public final class C121245nS {
    public final C273418w A00 = C273518x.A00(65663);

    @NeverInline
    public C121245nS() {
    }

    public Integer A00(String str) {
        C24750yX.A0G(str, 0);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A00.A00.get();
        C4JC c4jcA06 = AbstractC121185nL.A03.A06(Uri.encode(str));
        C24750yX.A0C(c4jcA06);
        return C0RG.A00(4)[fbSharedPreferences.Atr((C28051Cd) c4jcA06, 0)];
    }
}
