package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.5nV */
/* loaded from: classes4.dex */
public final class C121275nV {
    public Integer A00(ImmutableSet immutableSet) {
        C24750yX.A0G(immutableSet, 0);
        if (immutableSet.size() != 1) {
            return null;
        }
        InterstitialTrigger interstitialTrigger = (InterstitialTrigger) immutableSet.iterator().next();
        return Integer.valueOf(C0CV.A00(interstitialTrigger, interstitialTrigger.A01));
    }
}
