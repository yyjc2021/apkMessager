package p000X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.avatar.socialstickers.model.DisclaimerTriggerSource;
import com.facebook.messaging.avatar.socialstickers.p026ui.SocialStickersDisclaimerFragment;

/* renamed from: X.DfM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28699DfM implements Runnable {
    public static final String __redex_internal_original_name = "SocialStickersDisclaimerArmadilloHandler$onCreate$1$1";
    public final /* synthetic */ C145076pt A00;
    public final /* synthetic */ DisclaimerTriggerSource A01;

    public RunnableC28699DfM(C145076pt c145076pt, DisclaimerTriggerSource disclaimerTriggerSource) {
        this.A00 = c145076pt;
        this.A01 = disclaimerTriggerSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC90084Ig interfaceC90084Ig;
        C0X0 c0x0BjJ;
        LifecycleOwner lifecycleOwner = this.A00.A00;
        if (!(lifecycleOwner instanceof InterfaceC90084Ig) || (interfaceC90084Ig = (InterfaceC90084Ig) lifecycleOwner) == null || (c0x0BjJ = interfaceC90084Ig.BjJ()) == null) {
            return;
        }
        DisclaimerTriggerSource disclaimerTriggerSource = this.A01;
        C26290Caz c26290Caz = SocialStickersDisclaimerFragment.A05;
        if (c0x0BjJ.A0a("SocialStickersDisclaimerFragment") instanceof SocialStickersDisclaimerFragment) {
            return;
        }
        SocialStickersDisclaimerFragment socialStickersDisclaimerFragment = new SocialStickersDisclaimerFragment();
        AbstractC22362AkN.A19(socialStickersDisclaimerFragment, "arg_disclaimer_trigger_source", disclaimerTriggerSource);
        socialStickersDisclaimerFragment.A0t(c0x0BjJ, "SocialStickersDisclaimerFragment");
    }
}
