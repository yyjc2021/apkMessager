package p000X;

import android.view.View;
import com.facebook.common.util.TriState;

/* renamed from: X.3JA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3JA {
    public final /* synthetic */ C34271dg A00;

    public C3JA(C34271dg c34271dg) {
        this.A00 = c34271dg;
    }

    public void A00() {
        C34271dg c34271dg = this.A00;
        if (c34271dg.isAdded() && !c34271dg.isStateSaved()) {
            c34271dg.getChildFragmentManager().A0v();
        }
        C64492w3 c64492w3 = c34271dg.A09;
        if (c64492w3 != null) {
            c64492w3.A08(true, true);
            C64492w3 c64492w32 = c34271dg.A09;
            c64492w32.A06 = TriState.YES;
            View viewA01 = c64492w32.A0G.A01();
            C24750yX.A0C(viewA01);
            c64492w32.A02.showSoftInput(viewA01, 0);
        }
    }
}
