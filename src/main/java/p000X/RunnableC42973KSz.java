package p000X;

import android.transition.TransitionManager;
import com.facebook.smartcapture.p109ui.ResourcesTextView;
import com.facebook.smartcapture.view.HelpButton;

/* renamed from: X.KSz */
/* loaded from: classes8.dex */
public final class RunnableC42973KSz implements Runnable {
    public static final String __redex_internal_original_name = "HelpButton$showRunnable$1";
    public final /* synthetic */ HelpButton A00;

    public RunnableC42973KSz(HelpButton helpButton) {
        this.A00 = helpButton;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HelpButton helpButton = this.A00;
        if (helpButton.A01) {
            return;
        }
        helpButton.A01 = true;
        ResourcesTextView resourcesTextView = helpButton.A00;
        if (resourcesTextView == null) {
            C24750yX.A0O("title");
            throw C0RU.createAndThrow();
        }
        resourcesTextView.setVisibility(0);
        TransitionManager.beginDelayedTransition(helpButton);
    }
}
