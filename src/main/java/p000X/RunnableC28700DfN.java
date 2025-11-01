package p000X;

import com.facebook.messaging.avatar.socialstickers.model.DisclaimerTriggerSource;
import com.facebook.messaging.avatar.socialstickers.p026ui.SocialStickersDisclaimerFragment;

/* renamed from: X.DfN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28700DfN implements Runnable {
    public static final String __redex_internal_original_name = "SocialStickersDisclaimerOpenHandler$onThreadVisible$1$1";
    public final /* synthetic */ C181118fe A00;
    public final /* synthetic */ DisclaimerTriggerSource A01;

    public RunnableC28700DfN(C181118fe c181118fe, DisclaimerTriggerSource disclaimerTriggerSource) {
        this.A00 = c181118fe;
        this.A01 = disclaimerTriggerSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C26290Caz c26290Caz = SocialStickersDisclaimerFragment.A05;
        C0X0 c0x0BH4 = this.A00.A01.BH4();
        DisclaimerTriggerSource disclaimerTriggerSource = this.A01;
        if (c0x0BH4.A0a("SocialStickersDisclaimerFragment") instanceof SocialStickersDisclaimerFragment) {
            return;
        }
        SocialStickersDisclaimerFragment socialStickersDisclaimerFragment = new SocialStickersDisclaimerFragment();
        AbstractC22362AkN.A19(socialStickersDisclaimerFragment, "arg_disclaimer_trigger_source", disclaimerTriggerSource);
        socialStickersDisclaimerFragment.A0t(c0x0BH4, "SocialStickersDisclaimerFragment");
    }
}
