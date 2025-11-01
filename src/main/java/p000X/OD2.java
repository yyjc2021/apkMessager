package p000X;

import android.app.Activity;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class OD2 implements Runnable {
    public static final String __redex_internal_original_name = "BKBloksActionPrivacyConsentLogoutImpl$evaluate$1";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C273418w A02;

    @NeverInline
    public OD2(Activity activity, C273418w c273418w, C273418w c273418w2) {
        this.A00 = activity;
        this.A01 = c273418w;
        this.A02 = c273418w2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((NjO) C273418w.A0D(this.A01)).A2P(null, true);
        C30781Pp c30781Pp = (C30781Pp) C273418w.A0D(this.A02);
        Activity activity = this.A00;
        c30781Pp.A00(activity);
        if (activity != null) {
            activity.finishAffinity();
        }
    }
}
