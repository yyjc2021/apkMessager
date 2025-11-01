package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.orca.R;

/* renamed from: X.Hou */
/* loaded from: classes8.dex */
public final class C37371Hou extends C40981JaB {
    public final /* synthetic */ K23 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37371Hou(Context context, View view, SubMenuC37368Hor subMenuC37368Hor, K23 k23) {
        super(context, view, subMenuC37368Hor, R.attr._name_removed__res_0x7f04003b, 0, false);
        this.A00 = k23;
        if ((((K2Q) subMenuC37368Hor.getItem()).A03 & 32) != 32) {
            View view2 = k23.A0B;
            this.A01 = view2 == null ? (View) k23.A07 : view2;
        }
        C42293K1y c42293K1y = k23.A0I;
        this.A04 = c42293K1y;
        K22 k22 = this.A03;
        if (k22 != null) {
            k22.Cwo(c42293K1y);
        }
    }

    @Override // p000X.C40981JaB
    public void A02() {
        this.A00.A08 = null;
        super.A02();
    }
}
