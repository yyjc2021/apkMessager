package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Deprecated;

@Deprecated(message = "Use BusinessInboxNuxImpressionManager instead")
/* renamed from: X.9xr */
/* loaded from: classes5.dex */
public final class C209569xr {
    public final FbSharedPreferences A01 = C18P.A0W();
    public final C0Js A00 = (C0Js) C272118f.A01(65750);

    public final void A00(C28051Cd c28051Cd) {
        C18N.A1I(this.A01.edit(), c28051Cd, true);
    }

    @NeverInline
    public final void A01(C28051Cd c28051Cd, C28051Cd c28051Cd2) {
        FbSharedPreferences fbSharedPreferences = this.A01;
        int iAtr = fbSharedPreferences.Atr(c28051Cd, 0) + 1;
        C48c c48cEdit = fbSharedPreferences.edit();
        c48cEdit.Ck8(c28051Cd, iAtr);
        c48cEdit.CkB(c28051Cd2, this.A00.now());
        c48cEdit.commit();
    }

    @NeverInline
    public final boolean A02(int i, long j, long j2, long j3, boolean z) {
        return !z && (j == 0 || this.A00.now() - j > j2) && ((long) (i + 1)) <= j3;
    }
}
