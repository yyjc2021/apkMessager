package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.orca.R;

/* renamed from: X.Hov */
/* loaded from: classes8.dex */
public final class C37372Hov extends C40981JaB {
    public final /* synthetic */ K23 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37372Hov(Context context, View view, K2O k2o, K23 k23) {
        super(context, view, k2o, R.attr._name_removed__res_0x7f04003b, 0, true);
        this.A00 = k23;
        super.A00 = 8388613;
        C42293K1y c42293K1y = k23.A0I;
        this.A04 = c42293K1y;
        K22 k22 = this.A03;
        if (k22 != null) {
            k22.Cwo(c42293K1y);
        }
    }

    @Override // p000X.C40981JaB
    public void A02() {
        K23 k23 = this.A00;
        K2O k2o = k23.A05;
        if (k2o != null) {
            k2o.close();
        }
        k23.A0C = null;
        super.A02();
    }
}
