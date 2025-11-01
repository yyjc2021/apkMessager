package p000X;

import android.app.Activity;

/* renamed from: X.8G0 */
/* loaded from: classes5.dex */
public final class C8G0 extends AbstractC36456HTr {
    @Override // p000X.AbstractC36456HTr, p000X.C49N
    public boolean Bqs(Activity activity) {
        C24750yX.A0G(activity, 0);
        if (((C8QA) AbstractC29061Hl.A06(AbstractC175878It.A00(activity, "InCallBackPressActivityListener"), 67469)).A08) {
            return activity.moveTaskToBack(true);
        }
        return false;
    }
}
