package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import com.facebook.litho.LithoView;

/* loaded from: classes9.dex */
public final class NzO implements OX1 {
    public C4EB A00;

    @Override // p000X.OX1
    public void BU7(Context context, FrameLayout frameLayout, LithoView lithoView, LithoView lithoView2, InterfaceC50540OXo interfaceC50540OXo, C48412N3v c48412N3v) {
        C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(AbstractC93734aB.A12(context)), new C28352DVv(interfaceC50540OXo, 11), "SANDBOX_ENROLLMENT_COMPLETE");
        this.A00 = c28301DrA0N;
        c28301DrA0N.Cm1();
    }

    @Override // p000X.OX1
    public void onDetachedFromWindow() {
        C4EB c4eb = this.A00;
        if (c4eb != null) {
            c4eb.DGl();
        }
    }
}
