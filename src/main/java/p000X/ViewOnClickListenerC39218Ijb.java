package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.payments.p093ui.ctabutton.SingleTextCtaButtonView;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterTextView;
import java.util.List;

/* renamed from: X.Ijb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC39218Ijb extends CustomLinearLayout implements View.OnClickListener, InterfaceC50537OXl, InterfaceC44528KyA, InterfaceC44321Kug, CallerContextable {
    public static final CallerContext A0A = CallerContext.A06(ViewOnClickListenerC39218Ijb.class);
    public static final String __redex_internal_original_name = "PaymentsSectionFileUploadView";
    public Uri A00;
    public View A01;
    public View A02;
    public FbDraweeView A03;
    public SingleTextCtaButtonView A04;
    public N0J A05;
    public BetterTextView A06;
    public List A07;
    public boolean A08;
    public C58462jc A09;

    @Override // p000X.InterfaceC44528KyA
    public void A68(C40774JRt c40774JRt) {
        this.A07.add(c40774JRt);
    }

    @Override // p000X.InterfaceC50537OXl
    public void BtF(Uri uri) {
        this.A08 = false;
    }

    @Override // p000X.InterfaceC50537OXl
    public void CEV(Uri uri) {
        this.A08 = false;
        this.A00 = uri;
        this.A03.A08(uri, A0A);
        this.A02.setVisibility(0);
        this.A04.setVisibility(8);
        DKE();
        for (C40774JRt c40774JRt : this.A07) {
            c40774JRt.A01.put(this.A09.A0t(-929008000), this.A00);
        }
    }

    @Override // p000X.InterfaceC50537OXl
    public void CJk() {
        this.A08 = false;
    }

    @Override // p000X.InterfaceC44321Kug
    public void Cy8(C58462jc c58462jc) {
        AnonymousClass066.A04("FILE_UPLOAD".equals(c58462jc.A1L()));
        this.A09 = c58462jc;
        this.A04.A05(c58462jc.A0s());
    }

    @Override // p000X.InterfaceC44528KyA
    public boolean DKE() {
        BetterTextView betterTextView;
        int i;
        Uri uri = this.A00;
        String string = uri == null ? "" : uri.toString();
        C4GG it = this.A09.A1K(2117924273, 1366449572).iterator();
        while (it.hasNext()) {
            C58462jc c58462jcA0S = ECF.A0S(it);
            if (!AbstractC47320Mg8.A00(c58462jcA0S, string)) {
                String strA0t = c58462jcA0S.A0t(-1938755376);
                if (strA0t == null) {
                    betterTextView = this.A06;
                    i = 8;
                } else {
                    this.A06.setText(strA0t);
                    betterTextView = this.A06;
                    i = 0;
                }
                betterTextView.setVisibility(i);
                return false;
            }
        }
        this.A06.setVisibility(8);
        return true;
    }

    @Override // p000X.InterfaceC44528KyA
    public /* bridge */ /* synthetic */ Object getValue() {
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int iA05 = C0DX.A05(608143020);
        if (this.A08) {
            i = -1078181886;
        } else {
            this.A05.A01(AbstractC93754aD.A0N(getContext()), this);
            this.A08 = true;
            i = -107964760;
        }
        C0DX.A0B(i, iA05);
    }
}
