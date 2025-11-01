package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.ECz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC30206ECz implements Runnable {
    public static final String __redex_internal_original_name = "FxFbFetaUserInfoHelper$readFetaUserInfoFromDisk$1";
    public final /* synthetic */ ED0 A00;

    public RunnableC30206ECz(ED0 ed0) {
        this.A00 = ed0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ED0 ed0 = this.A00;
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(ed0.A05);
        int iAtr = ((FbSharedPreferences) C272118f.A01(65663)).Atr(ED2.A00(), -1);
        boolean z = false;
        if (iAtr != -1 && iAtr != 0 && iAtr == 1) {
            z = true;
        }
        ((AbstractC30205ECy) ed0).A01 = z;
        c0m4A0I.get();
        ((AbstractC30205ECy) ed0).A00 = C18O.A06((FbSharedPreferences) C272118f.A01(65663), ED2.A01());
    }
}
