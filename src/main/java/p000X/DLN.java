package p000X;

import android.view.View;

/* loaded from: classes6.dex */
public final class DLN implements E7U {
    public final /* synthetic */ CxN A00;
    public final /* synthetic */ boolean A01;

    public DLN(CxN cxN, boolean z) {
        this.A00 = cxN;
        this.A01 = z;
    }

    @Override // p000X.E7U
    public void CQT(boolean z) {
        if (z) {
            CxN cxN = this.A00;
            View view = cxN.A02.mView;
            if (view != null) {
                view.post(new RunnableC28712DfZ(cxN, this.A01));
            }
        }
    }
}
