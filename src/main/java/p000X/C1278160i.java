package p000X;

import android.content.Context;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.60i */
/* loaded from: classes4.dex */
public final class C1278160i {
    public final Context A00;
    public final C273418w A01;
    public final C2Pl A02;

    public C1278160i(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A01 = C273518x.A00(65663);
        this.A02 = (C2Pl) C272118f.A01(98439);
    }

    public final void A00(boolean z) {
        ((FbSharedPreferences) this.A01.A00.get()).edit().putBoolean(C1DM.A4d, z).commit();
    }
}
