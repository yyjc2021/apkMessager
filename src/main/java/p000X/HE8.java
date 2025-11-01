package p000X;

import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class HE8 implements Runnable {
    public static final String __redex_internal_original_name = "OtherAppsUserInfoCacheUtil$isSameUserLoggedIn$1";
    public final /* synthetic */ GIF A00;
    public final /* synthetic */ SettableFuture A01;
    public final /* synthetic */ String A02;

    public HE8(GIF gif, SettableFuture settableFuture, String str) {
        this.A00 = gif;
        this.A02 = str;
        this.A01 = settableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ECG.A1S(this.A01, GR2.A01(this.A00.A00, this.A02, "FACEBOOK_ANDROID_NATIVE_RELEASE", true).A05);
    }
}
