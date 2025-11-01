package p000X;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* loaded from: classes8.dex */
public final class KXA implements Runnable {
    public static final String __redex_internal_original_name = "SwipeDismissBehavior$SettleRunnable";
    public final View A00;
    public final boolean A01;
    public final /* synthetic */ SwipeDismissBehavior A02;

    public KXA(View view, SwipeDismissBehavior swipeDismissBehavior, boolean z) {
        this.A02 = swipeDismissBehavior;
        this.A00 = view;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC44362KvQ interfaceC44362KvQ;
        SwipeDismissBehavior swipeDismissBehavior = this.A02;
        HW0 hw0 = swipeDismissBehavior.A03;
        if (hw0 != null && hw0.A0E()) {
            this.A00.postOnAnimation(this);
        } else {
            if (!this.A01 || (interfaceC44362KvQ = swipeDismissBehavior.A04) == null) {
                return;
            }
            interfaceC44362KvQ.C0z(this.A00);
        }
    }
}
