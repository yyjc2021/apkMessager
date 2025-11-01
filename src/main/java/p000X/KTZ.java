package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.zero.optin.activity.NativeOptinInterstitialActivity;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class KTZ implements Runnable {
    public static final String __redex_internal_original_name = "NativeOptinInterstitialActivity$9";
    public final /* synthetic */ NativeOptinInterstitialActivity A00;

    public KTZ(NativeOptinInterstitialActivity nativeOptinInterstitialActivity) {
        this.A00 = nativeOptinInterstitialActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        NativeOptinInterstitialActivity nativeOptinInterstitialActivity = this.A00;
        CallerContext callerContext = NativeOptinInterstitialActivity.A0I;
        C49Y c49y = nativeOptinInterstitialActivity.A04;
        Preconditions.checkNotNull(c49y);
        AbstractC36441HSw.A0Y(c49y);
        C49Y c49y2 = nativeOptinInterstitialActivity.A05;
        Preconditions.checkNotNull(c49y2);
        c49y2.Cus("com.facebook.zero.ACTION_FORCE_ZERO_HEADER_REFRESH");
    }
}
