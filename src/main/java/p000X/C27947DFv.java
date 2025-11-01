package p000X;

import android.app.Activity;
import android.view.View;

/* renamed from: X.DFv */
/* loaded from: classes6.dex */
public final class C27947DFv implements InterfaceC11400Ue {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ boolean A01;

    public C27947DFv(Activity activity, boolean z) {
        this.A01 = z;
        this.A00 = activity;
    }

    @Override // p000X.InterfaceC11400Ue
    public final C0A1 BpV(View view, C0A1 c0a1) {
        boolean zA0Q = C24750yX.A0Q(0, view, c0a1);
        C0PO c0poA0C = AbstractC22363AkO.A0C(c0a1, 135);
        boolean z = this.A01;
        Activity activity = this.A00;
        AbstractC11620Va abstractC11620Va = new C11670Vf(AbstractC22355AkG.A0B(activity), activity.getWindow()).A00;
        if (z) {
            abstractC11620Va.A01(zA0Q ? 1 : 0);
            view.setPadding(c0poA0C.A01, 0, c0poA0C.A02, 0);
        } else {
            abstractC11620Va.A02(zA0Q ? 1 : 0);
            view.setPadding(c0poA0C.A01, c0poA0C.A03, c0poA0C.A02, c0poA0C.A00);
        }
        return C0A1.A01;
    }
}
