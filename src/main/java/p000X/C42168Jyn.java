package p000X;

import android.text.util.Linkify;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.zero.optin.activity.NativeOptinInterstitialActivity;
import java.util.regex.Matcher;

/* renamed from: X.Jyn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42168Jyn implements Linkify.TransformFilter {
    public final /* synthetic */ NativeOptinInterstitialActivity A00;

    public C42168Jyn(NativeOptinInterstitialActivity nativeOptinInterstitialActivity) {
        this.A00 = nativeOptinInterstitialActivity;
    }

    @Override // android.text.util.Linkify.TransformFilter
    public String transformUrl(Matcher matcher, String str) {
        NativeOptinInterstitialActivity nativeOptinInterstitialActivity = this.A00;
        CallerContext callerContext = NativeOptinInterstitialActivity.A0I;
        return nativeOptinInterstitialActivity.A0G.mLearnMoreUrl.toString();
    }
}
