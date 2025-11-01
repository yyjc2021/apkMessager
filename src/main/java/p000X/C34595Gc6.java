package p000X;

import android.content.Context;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;

/* renamed from: X.Gc6 */
/* loaded from: classes7.dex */
public final class C34595Gc6 implements OT8 {

    /* renamed from: $t */
    public final int f1822$t;
    public final Object A00;

    public C34595Gc6(Object obj, int i) {
        this.f1822$t = i;
        this.A00 = obj;
    }

    @Override // p000X.OT8
    public void onDismiss() {
        String str;
        switch (this.f1822$t) {
            case 0:
                ((F4I) this.A00).A1e();
                return;
            case 1:
                F4F f4f = (F4F) this.A00;
                C34106G5n c34106G5n = f4f.A04;
                if (c34106G5n == null) {
                    str = "presenter";
                } else {
                    Context contextRequireContext = f4f.requireContext();
                    ReachabilitySetting reachabilitySetting = f4f.A05;
                    if (reachabilitySetting != null) {
                        C2AH c2ahA01 = ((GJn) AbstractC272018e.A05(99792)).A01(contextRequireContext, c34106G5n.A01);
                        C273418w.A0J(c34106G5n.A08, ED8.A00(c34106G5n, reachabilitySetting, 70), c2ahA01);
                        return;
                    }
                    str = "reachabilitySetting";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            default:
                ((FbFragmentActivity) this.A00).finish();
                return;
        }
    }
}
