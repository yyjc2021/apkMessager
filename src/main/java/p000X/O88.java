package p000X;

import android.view.View;
import com.facebook.common.activitycleaner.ActivityStackManager;

/* loaded from: classes9.dex */
public final class O88 implements Runnable {
    public static final String __redex_internal_original_name = "OneClickLoginUtil$1";
    public final /* synthetic */ C83933vB A00;

    public O88(C83933vB c83933vB) {
        this.A00 = c83933vB;
    }

    @Override // java.lang.Runnable
    public void run() {
        View viewA0B;
        C83933vB c83933vB = this.A00;
        C0M4 c0m4 = c83933vB.A01;
        if (((ActivityStackManager) c0m4.get()).A00() == null || (viewA0B = ECF.A0B(((ActivityStackManager) c0m4.get()).A00())) == null) {
            return;
        }
        C40986JaG.A00(viewA0B, c83933vB.A00.getString(2132029545)).A01();
    }
}
