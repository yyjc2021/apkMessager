package p000X;

import android.text.util.Linkify;
import com.facebook.zero.optin.activity.ZeroOptinInterstitialActivity;
import java.util.regex.Matcher;

/* renamed from: X.Jyo */
/* loaded from: classes8.dex */
public final class C42169Jyo implements Linkify.TransformFilter {
    public final /* synthetic */ ZeroOptinInterstitialActivity A00;

    public C42169Jyo(ZeroOptinInterstitialActivity zeroOptinInterstitialActivity) {
        this.A00 = zeroOptinInterstitialActivity;
    }

    @Override // android.text.util.Linkify.TransformFilter
    public String transformUrl(Matcher matcher, String str) {
        return this.A00.A00.toString();
    }
}
