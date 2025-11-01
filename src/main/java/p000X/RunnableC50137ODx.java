package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.quicksilver.QuicksilverActivity;
import java.util.Queue;

/* renamed from: X.ODx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class RunnableC50137ODx implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverActivity$$ExternalSyntheticLambda8";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ QuicksilverActivity A01;
    public final /* synthetic */ boolean A02;

    public /* synthetic */ RunnableC50137ODx(FbUserSession fbUserSession, QuicksilverActivity quicksilverActivity, boolean z) {
        this.A01 = quicksilverActivity;
        this.A00 = fbUserSession;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QuicksilverActivity quicksilverActivity = this.A01;
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A02;
        LithoView lithoView = quicksilverActivity.A0A;
        if (lithoView != null) {
            C27831D8n c27831D8n = quicksilverActivity.A0D;
            C41681s6 c41681s6 = quicksilverActivity.A09;
            boolean zA1P = AnonymousClass001.A1P(quicksilverActivity.A00, 11);
            boolean zA1S = QuicksilverActivity.A1S(quicksilverActivity);
            lithoView.A10(c27831D8n.A02(fbUserSession, null, QuicksilverActivity.A1A(quicksilverActivity), c41681s6, quicksilverActivity.A0Y, 0, zA1P, zA1S, z, QuicksilverActivity.A1T(quicksilverActivity), C0RG.A01.equals(quicksilverActivity.A0E.A0E), false, false));
            Queue queue = quicksilverActivity.A0Z;
            queue.poll();
            Runnable runnable = (Runnable) queue.peek();
            if (runnable != null) {
                AbstractC93734aB.A0I(quicksilverActivity.A08).postDelayed(runnable, 250L);
            }
        }
    }
}
