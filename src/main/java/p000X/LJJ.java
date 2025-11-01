package p000X;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.paymentmethods.view.SimplePaymentMethodView;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LJJ extends ArrayAdapter {
    public C0M4 A00;
    public InterfaceC76673fl A01;
    public OUJ A02;

    public static final LJJ A00(C45U c45u) {
        LJJ ljj = new LJJ(ECF.A0A(null), 0);
        ljj.A00 = ECF.A0W(null, 115481);
        ljj.A02 = new C49724Nvi(ljj);
        ljj.A01 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ljj;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        FbDraweeView fbDraweeView;
        int i2;
        FbDraweeView fbDraweeView2;
        int i3;
        String string;
        Uri uri;
        Uri uri2;
        HT4 ht4 = (HT4) getItem(i);
        if (view == null) {
            view = ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e062f);
        }
        SimplePaymentMethodView simplePaymentMethodView = (SimplePaymentMethodView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b10e6);
        simplePaymentMethodView.A01.setText(ht4.A0l());
        String strA0t = ht4.A0t(-737588055);
        if (strA0t == null || (uri2 = Uri.parse(strA0t)) == null) {
            fbDraweeView = simplePaymentMethodView.A03;
            i2 = 8;
        } else {
            simplePaymentMethodView.A03.A08(uri2, CallerContext.A06(SimplePaymentMethodView.class));
            fbDraweeView = simplePaymentMethodView.A03;
            i2 = 0;
        }
        fbDraweeView.setVisibility(i2);
        String strA0t2 = ht4.A0t(316698388);
        if (strA0t2 == null || (uri = Uri.parse(strA0t2)) == null) {
            fbDraweeView2 = simplePaymentMethodView.A02;
            i3 = 8;
        } else {
            simplePaymentMethodView.A02.A08(uri, CallerContext.A06(SimplePaymentMethodView.class));
            fbDraweeView2 = simplePaymentMethodView.A02;
            i3 = 0;
        }
        fbDraweeView2.setVisibility(i3);
        HT4 ht4A0J = C18N.A0J(ht4, C58462jc.class, -576957429, 103802029);
        if (ht4A0J != null) {
            HT4 ht4A0J2 = C18N.A0J(ht4, C58462jc.class, -1422887516, 103802029);
            if (ht4A0J2 != null) {
                string = getContext().getString(2132030179, ht4A0J.A0t(1814466875), ht4A0J2.A0t(1814466875));
            }
            C0M4 c0m4 = this.A00;
            simplePaymentMethodView.A01.setTextColor(AbstractC44810L6p.A0H(c0m4).A1C(getContext()).A08());
            simplePaymentMethodView.A00.setTextColor(AbstractC44810L6p.A0H(c0m4).A1C(getContext()).A09());
            return view;
        }
        string = getContext().getString(2132030290);
        simplePaymentMethodView.A02(string);
        C0M4 c0m42 = this.A00;
        simplePaymentMethodView.A01.setTextColor(AbstractC44810L6p.A0H(c0m42).A1C(getContext()).A08());
        simplePaymentMethodView.A00.setTextColor(AbstractC44810L6p.A0H(c0m42).A1C(getContext()).A09());
        return view;
    }
}
