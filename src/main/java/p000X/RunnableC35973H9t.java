package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.H9t */
/* loaded from: classes7.dex */
public final class RunnableC35973H9t implements Runnable {
    public static final String __redex_internal_original_name = "FxMsgrFetaUserInfoHelper$readFetaUserInfoFromDisk$1";
    public final /* synthetic */ C36264HLp A00;

    public RunnableC35973H9t(C36264HLp c36264HLp) {
        this.A00 = c36264HLp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C36264HLp c36264HLp = this.A00;
        C273418w.A0G(c36264HLp.A05);
        int iAtr = ((FbSharedPreferences) C272118f.A01(65663)).Atr(ED2.A00(), -1);
        boolean z = false;
        if (iAtr != -1 && iAtr != 0 && iAtr == 1) {
            z = true;
        }
        ((AbstractC30205ECy) c36264HLp).A01 = z;
        C273418w.A0G(c36264HLp.A05);
        ((AbstractC30205ECy) c36264HLp).A00 = C18O.A06((FbSharedPreferences) C272118f.A01(65663), ED2.A01());
    }
}
