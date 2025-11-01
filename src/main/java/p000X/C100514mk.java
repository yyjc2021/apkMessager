package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4mk */
/* loaded from: classes4.dex */
public final class C100514mk {
    public final C273418w A00 = C273518x.A00(131160);
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A02 = C273318u.A00(67220);

    @NeverInline
    public static final C462721s A00(C100514mk c100514mk) {
        return (C462721s) c100514mk.A02.A00.get();
    }

    @NeverInline
    public static final FbSharedPreferences A01(C100514mk c100514mk) {
        return (FbSharedPreferences) c100514mk.A01.A00.get();
    }

    public static void A02(C100514mk c100514mk, C48c c48c, C28061Ce c28061Ce, boolean z) {
        c48c.putBoolean(AbstractC462821t.A01(A00(c100514mk), c28061Ce), z).commitImmediately();
    }

    @NeverInline
    public final void A03(boolean z) {
        A02(this, A01(this).edit(), C1DM.A6F, z);
    }

    public final void A04(boolean z) {
        A02(this, A01(this).edit(), C1DM.A6U, z);
    }

    @NeverInline
    public final boolean A05() {
        return A01(this).Ac7(AbstractC462821t.A01(A00(this), C1DM.A6F), false);
    }
}
