package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.interstitial.triggers.InterstitialTrigger;

/* renamed from: X.MeW, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47223MeW {
    public static final InterstitialTrigger A00(Context context, AbstractC120575mF abstractC120575mF) {
        C24750yX.A0G(abstractC120575mF, 0);
        Intent intentAu6 = abstractC120575mF.Au6(context, AbstractC93764aE.A08(context));
        if (intentAu6 != null) {
            return (InterstitialTrigger) intentAu6.getParcelableExtra("qp_trigger");
        }
        return null;
    }
}
