package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes8.dex */
public final class HVW implements Runnable {
    public static final String __redex_internal_original_name = "VideoAutoplaySettingsServerMigrationHelper$getAndUpdateEffectiveSettingFromServer$runnable$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FbSharedPreferences A01;
    public final /* synthetic */ HVS A02;

    public HVW(FbUserSession fbUserSession, FbSharedPreferences fbSharedPreferences, HVS hvs) {
        this.A02 = hvs;
        this.A00 = fbUserSession;
        this.A01 = fbSharedPreferences;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HVS hvs = this.A02;
        HXG hxg = (HXG) C273418w.A0D(hvs.A02);
        FbUserSession fbUserSession = this.A00;
        C64352vo c64352voA00 = C64352vo.A00(133);
        c64352voA00.A08("input", hxg.A00.A03());
        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
        c84793wtA00.A0C(86400L);
        c84793wtA00.A0B(86400L);
        C1OB c1ob = (C1OB) C1C7.A05(fbUserSession, 16586);
        AbstractC93734aB.A1N(c84793wtA00, 900907473652242L);
        C85303yD c85303yDA03 = c1ob.A03(c84793wtA00);
        HXH hxh = HXH.A00;
        C1E5 c1e5 = C1E5.A01;
        C1E6.A0E(new HXI(10, this.A01, hvs, fbUserSession), C2AA.A02(hxh, c85303yDA03, c1e5), c1e5);
    }
}
