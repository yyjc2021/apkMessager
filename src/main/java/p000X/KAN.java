package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class KAN implements InterfaceC44629Kzn {
    public final /* synthetic */ C2JG A00;

    public KAN(C2JG c2jg) {
        this.A00 = c2jg;
    }

    @Override // p000X.InterfaceC44629Kzn
    public void CS0(View view, int i) {
        C2JG c2jg;
        boolean zA0g;
        if (i == 0) {
            c2jg = this.A00;
            zA0g = true;
        } else {
            if (i != 1) {
                return;
            }
            c2jg = this.A00;
            zA0g = C18N.A0g();
        }
        AbstractC41456Jhw.A00(c2jg, zA0g);
    }
}
