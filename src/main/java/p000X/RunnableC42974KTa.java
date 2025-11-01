package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.zero.optin.activity.ZeroOptinInterstitialActivity;

/* renamed from: X.KTa */
/* loaded from: classes8.dex */
public final class RunnableC42974KTa implements Runnable {
    public static final String __redex_internal_original_name = "ZeroOptinInterstitialActivity$5";
    public final /* synthetic */ ZeroOptinInterstitialActivity A00;

    public RunnableC42974KTa(ZeroOptinInterstitialActivity zeroOptinInterstitialActivity) {
        this.A00 = zeroOptinInterstitialActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        ZeroOptinInterstitialActivity zeroOptinInterstitialActivity = this.A00;
        CallerContext callerContext = ZeroOptinInterstitialActivity.A0f;
        AbstractC36441HSw.A0Y(zeroOptinInterstitialActivity.A06);
        zeroOptinInterstitialActivity.A07.Cus("com.facebook.zero.ACTION_FORCE_ZERO_HEADER_REFRESH");
    }
}
