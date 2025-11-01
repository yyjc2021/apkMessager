package p000X;

import android.view.View;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.smartcapture.p109ui.PhotoRequirementsView;
import redex.C$StoreFenceHelper;

/* renamed from: X.Iev, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39023Iev extends PhotoRequirementsView {
    @Override // com.facebook.smartcapture.p109ui.PhotoRequirementsView
    public void A00(C41788JnZ c41788JnZ, int i, int i2, boolean z, boolean z2) {
        super.A00(c41788JnZ, i, i2, z, z2);
        View view = this.A00;
        LithoView lithoViewA0R = view != null ? AbstractC22352AkD.A0R(view, R.id._name_removed__res_0x7f0b17b3) : null;
        C24750yX.A0F(lithoViewA0R);
        long jA03 = AbstractC165617oR.A03();
        C43775Kkx c43775Kkx = new C43775Kkx(lithoViewA0R, 0, jA03, jA03);
        EnumC36988Hgc enumC36988Hgc = EnumC36988Hgc.A05;
        C38408IKf c38408IKf = new C38408IKf();
        c38408IKf.A00 = enumC36988Hgc;
        c38408IKf.A01 = c43775Kkx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA0R.A10(c38408IKf);
    }
}
