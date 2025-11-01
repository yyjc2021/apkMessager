package p000X;

import android.content.Context;
import com.facebook.flexiblesampling.SamplingPolicyConfig;

/* renamed from: X.40F, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C40F {
    public final C40H A00;
    public final C40G A01;
    public final AnonymousClass067 A02;

    public C40F(Context context, AnonymousClass067 anonymousClass067, SamplingPolicyConfig samplingPolicyConfig, String str) {
        this.A02 = anonymousClass067;
        this.A01 = new C40G(context, str);
        this.A00 = samplingPolicyConfig != null ? new C40H(samplingPolicyConfig) : null;
    }
}
