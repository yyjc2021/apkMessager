package p000X;

import android.app.Application;
import android.content.Context;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.whitehatoverlay.WhitehatOverlay;

/* renamed from: X.1Dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C28341Dv implements C4GU {
    public boolean A00;
    public final C273418w A04 = C273518x.A00(65663);
    public final C273418w A01 = C273518x.A00(65725);
    public final C273418w A02 = C273318u.A00(67710);
    public final C273418w A03 = C273518x.A00(16474);
    public final C273418w A05 = C273318u.A00(114941);

    public static final void A00(C28341Dv c28341Dv) {
        boolean z;
        if (c28341Dv.A00 || !((C1E2) c28341Dv.A02.A00.get()).A00()) {
            return;
        }
        WhitehatOverlay whitehatOverlay = (WhitehatOverlay) C273418w.A0D(c28341Dv.A05);
        Context context = whitehatOverlay.A00;
        if (context instanceof Application) {
            C24750yX.A0K(context, AnonymousClass000.A00(2));
            ((Application) context).registerActivityLifecycleCallbacks(whitehatOverlay);
            z = true;
        } else {
            z = false;
        }
        c28341Dv.A00 = z;
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        A00(this);
        if (this.A00) {
            ((WhitehatOverlay) C273418w.A0D(this.A05)).A00(((C1GO) C273418w.A0D(this.A01)).A0C());
        }
    }
}
