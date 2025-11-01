package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class KH4 implements InterfaceC44536KyI {
    public final /* synthetic */ IZJ A00;

    public KH4(IZJ izj) {
        this.A00 = izj;
    }

    @Override // p000X.InterfaceC44536KyI
    public void CV8() {
        View viewA04 = this.A00.A04();
        if (viewA04 != null) {
            viewA04.setPadding(viewA04.getPaddingLeft(), viewA04.getPaddingTop(), viewA04.getPaddingRight(), 0);
        }
    }

    @Override // p000X.InterfaceC44536KyI
    public void CV9(int i) {
        if (i != this.A00.A00) {
            CVA(i);
        }
    }

    @Override // p000X.InterfaceC44536KyI
    public void CVA(int i) {
        IZJ izj = this.A00;
        View viewA04 = izj.A04();
        if (viewA04 != null) {
            izj.A00 = i;
            viewA04.setPadding(viewA04.getPaddingLeft(), viewA04.getPaddingTop(), viewA04.getPaddingRight(), i);
        }
    }
}
