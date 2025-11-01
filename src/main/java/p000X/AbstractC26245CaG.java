package p000X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.messaging.aibot.autopin.AiBotAutoPinNuxFragment;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.CaG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26245CaG {
    @NeverInline
    public static final void A00(Context context, C0X0 c0x0) {
        FragmentActivity activity;
        AiBotAutoPinNuxFragment aiBotAutoPinNuxFragment = new AiBotAutoPinNuxFragment();
        if ((AbstractC31971Xk.A00(context) || (activity = aiBotAutoPinNuxFragment.getActivity()) == null || !activity.isFinishing()) && !c0x0.A1S()) {
            aiBotAutoPinNuxFragment.A0x(c0x0, "AiBotAutoPinNuxFragment");
        }
    }
}
