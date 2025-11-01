package p000X;

import android.content.Context;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.MtD, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48076MtD {
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public Context A00;
    public Context A01;
    public FbSharedPreferences A02;

    static {
        C28051Cd c28051CdA0K = C18O.A0K(AbstractC28041Cc.A00, "preloads/");
        A05 = c28051CdA0K;
        A04 = C18O.A0K(c28051CdA0K, "disclaimer_dialog_displayed");
        A03 = C18O.A0K(c28051CdA0K, "device_was_pre_android_13");
    }
}
