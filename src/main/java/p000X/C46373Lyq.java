package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.FloatingLabelTextView;
import com.facebook.payments.p093ui.ReceiptTextItemView;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Lyq */
/* loaded from: classes9.dex */
public final class C46373Lyq extends M2J implements CallerContextable {
    public static final String __redex_internal_original_name = "ReceiptComponentView";
    public C0M4 A00;
    public FloatingLabelTextView A01;
    public ReceiptTextItemView A02;
    public View A03;
    public final List A04;

    public C46373Lyq(Context context) {
        super(context);
        this.A04 = AnonymousClass001.A0t();
        this.A00 = AbstractC44814L6t.A0H();
        AbstractC44814L6t.A1L(this, C01932._name_removed__res_0x7f1e06b5);
        HTL htl = (HTL) ECG.A0t(this.A00);
        Context context2 = getContext();
        C48719NNc.A01(context2, this, htl);
        this.A01 = (FloatingLabelTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b12a9);
        this.A02 = (ReceiptTextItemView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b12aa);
        C48719NNc.A01(context2, this.A01, (HTL) ECG.A0t(this.A00));
        C48719NNc.A01(context2, this.A02, (HTL) ECG.A0t(this.A00));
    }

    public View A0G(int i) {
        View view = this.A03;
        if (view != null) {
            return view;
        }
        View viewA04 = AbstractC44811L6q.A04((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b12a8), i);
        this.A03 = viewA04;
        return viewA04;
    }

    public void A0H(FbUserSession fbUserSession, InterfaceC50840OfA interfaceC50840OfA, Nxa nxa) throws Resources.NotFoundException {
        C1GB c1gbA2N;
        if (nxa.A02 == null && nxa.A01 == null) {
            this.A01.setVisibility(8);
            this.A02.setVisibility(8);
        } else {
            ReceiptTextItemView receiptTextItemView = this.A02;
            receiptTextItemView.setVisibility(0);
            String str = nxa.A02;
            if (str == null) {
                receiptTextItemView.A01.setVisibility(8);
            } else {
                receiptTextItemView.A01.setVisibility(0);
                receiptTextItemView.A01.setText(str);
                receiptTextItemView.A01.setTextColor(AbstractC44815L6u.A0P(this, this.A00).A08());
            }
            String str2 = nxa.A01;
            if (str2 == null) {
                receiptTextItemView.A00.setVisibility(8);
            } else {
                receiptTextItemView.A00.setVisibility(0);
                receiptTextItemView.A00.setText(str2);
                receiptTextItemView.A00.setTextIsSelectable(true);
                receiptTextItemView.A00.setTextColor(AbstractC44815L6u.A0P(this, this.A00).A09());
            }
        }
        List list = this.A04;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            removeView((View) it.next());
        }
        list.clear();
        AbstractC48278MyV abstractC48278MyV = nxa.A00;
        if (abstractC48278MyV != null) {
            C4GG it2 = abstractC48278MyV.A00.iterator();
            while (it2.hasNext()) {
                MVC mvc = (MVC) it2.next();
                Context context = getContext();
                C46370Lyf c46370Lyf = new C46370Lyf(context);
                c46370Lyf.A01 = (N1X) AbstractC272018e.A05(132135);
                Context context2 = c46370Lyf.getContext();
                c46370Lyf.A00 = AbstractC22352AkD.A0J(context2, 66203);
                c46370Lyf.setOrientation(1);
                int dimensionPixelSize = context2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                int dimensionPixelSize2 = context2.getResources().getDimensionPixelSize(2132344832);
                c46370Lyf.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context2);
                LithoView lithoView = new LithoView(context2);
                ViewOnClickListenerC48803NbG viewOnClickListenerC48803NbG = new ViewOnClickListenerC48803NbG(4, mvc, fbUserSession, interfaceC50840OfA, c46370Lyf);
                if ("NORMAL".equals(mvc.A04)) {
                    C24068BZp c24068BZpA05 = C25458Bww.A05(c41681s6A0L);
                    c24068BZpA05.A2Q(fbUserSession);
                    c24068BZpA05.A2L("");
                    c24068BZpA05.A2R(ECF.A0v(c46370Lyf.A00));
                    c24068BZpA05.A2T(mvc.A05);
                    c24068BZpA05.A2M(true);
                    c24068BZpA05.A01.A03 = viewOnClickListenerC48803NbG;
                    c1gbA2N = c24068BZpA05.A2N();
                } else {
                    C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6A0L);
                    c22824AsIA05.A2L("");
                    c22824AsIA05.A2R(ECF.A0v(c46370Lyf.A00));
                    c22824AsIA05.A2T(mvc.A05);
                    c22824AsIA05.A2M(true);
                    c22824AsIA05.A01.A03 = viewOnClickListenerC48803NbG;
                    c1gbA2N = c22824AsIA05.A2N();
                }
                ECI.A1N(c1gbA2N, c41681s6A0L, lithoView);
                c46370Lyf.addView(lithoView);
                C48719NNc.A01(context, c46370Lyf, (HTL) ECG.A0t(this.A00));
                list.add(c46370Lyf);
                addView(c46370Lyf);
            }
        }
    }
}
