package p000X;

import android.view.View;
import com.facebook.messaging.aibot.nux.AiBotNuxFragment;

/* renamed from: X.Dd5 */
/* loaded from: classes6.dex */
public final class RunnableC28577Dd5 implements Runnable {
    public static final String __redex_internal_original_name = "AiBotNuxFragment$beforeOnResume$1";
    public final /* synthetic */ AiBotNuxFragment A00;

    public RunnableC28577Dd5(AiBotNuxFragment aiBotNuxFragment) {
        this.A00 = aiBotNuxFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A00.mView;
        if (view != null) {
            AbstractC22363AkO.A10(view);
        }
    }
}
