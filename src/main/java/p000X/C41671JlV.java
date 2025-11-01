package p000X;

import com.google.common.collect.ImmutableSet;

/* renamed from: X.JlV */
/* loaded from: classes8.dex */
public final class C41671JlV {
    public static final ImmutableSet A02 = ImmutableSet.A04("dialtone_photo_interstitial", "dialtone_video_interstitial", "dialtone_toggle_interstitial");
    public final C0M4 A01 = AbstractC93744aC.A0F();
    public final C40691qE A00 = (C40691qE) C272118f.A01(16674);

    public void A00(String str) {
        C28991He c28991HeA0N = C18O.A0N();
        C48c c48cA0V = C18P.A0V(this.A01);
        ImmutableSet immutableSet = A02;
        if (immutableSet.contains(str)) {
            C4GG it = immutableSet.iterator();
            while (it.hasNext()) {
                c48cA0V = c48cA0V.putBoolean(c28991HeA0N.A01(AnonymousClass001.A0h(it)), false);
            }
        } else {
            c48cA0V = c48cA0V.putBoolean(c28991HeA0N.A01(str), false);
        }
        c48cA0V.putBoolean(c28991HeA0N.A01(C18M.A00(59)), true);
        c48cA0V.commit();
    }
}
