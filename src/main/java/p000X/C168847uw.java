package p000X;

import android.view.View;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;

/* renamed from: X.7uw */
/* loaded from: classes5.dex */
public final class C168847uw {
    public void A00(View view) {
        try {
            C0X0 parentFragmentManager = C0X0.A02(view).getParentFragmentManager();
            AbstractC76803hP.A06().A0A(AbstractC93734aB.A0B(view), parentFragmentManager, new MSGBloksBottomSheetBehavior(true, true, true), null, AbstractC165607oQ.A0D("com.bloks.www.messenger.gen_ai_agent.education").A00(), 30, 60);
        } catch (IllegalStateException e) {
            AbstractC93754aD.A1H(C18P.A0X(), "Unable to find fragment for Learn More text view", e, 337316432);
        }
    }
}
