package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.ctabutton.DualTextCtaButtonView;
import com.facebook.payments.p093ui.ctabutton.PaymentCtaButtonView;
import com.facebook.payments.p093ui.ctabutton.SingleTextCtaButtonView;
import com.facebook.payments.p2m.attachreceipt.models.ConfirmButtonComponent;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;

/* renamed from: X.HxG */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC37775HxG extends C62082rd implements View.OnClickListener {
    public static final String __redex_internal_original_name = "AttachReceiptConfirmFragment";
    public Uri A00;
    public View A01;
    public ConstraintLayout A02;
    public FbUserSession A03;
    public DialogC37896Hzm A04;
    public InterfaceC44114KrK A05;
    public ConfirmButtonComponent A06;
    public boolean A07;
    public String A08;
    public final C273418w A0B = C273518x.A00(3);
    public final C273418w A09 = AbstractC22354AkF.A0V(this);
    public final C273418w A0A = C273518x.A00(132004);

    public static final void A01(ViewOnClickListenerC37775HxG viewOnClickListenerC37775HxG) {
        CharSequence transformation;
        boolean z;
        View view = viewOnClickListenerC37775HxG.A01;
        if (view == null || viewOnClickListenerC37775HxG.A06 == null) {
            return;
        }
        PaymentCtaButtonView paymentCtaButtonView = (PaymentCtaButtonView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b054e);
        Context context = paymentCtaButtonView.getContext();
        AbstractC36440HSv.A0m(context, paymentCtaButtonView, C01903.payments_button_enabled_green_background);
        View view2 = (View) paymentCtaButtonView.A01;
        Drawable drawable = view2.getContext().getDrawable(C01903.payments_button_enabled_green_background);
        if (drawable != null) {
            view2.setBackground(drawable);
        }
        ConfirmButtonComponent confirmButtonComponent = viewOnClickListenerC37775HxG.A06;
        C24750yX.A0F(confirmButtonComponent);
        String str = confirmButtonComponent.A01;
        ConfirmButtonComponent confirmButtonComponent2 = viewOnClickListenerC37775HxG.A06;
        C24750yX.A0F(confirmButtonComponent2);
        String str2 = confirmButtonComponent2.A00;
        if (str == null || str2 != null) {
            paymentCtaButtonView.A01 = paymentCtaButtonView.A00;
            paymentCtaButtonView.A02.setVisibility(8);
            paymentCtaButtonView.A00.setVisibility(0);
            DualTextCtaButtonView dualTextCtaButtonView = paymentCtaButtonView.A00;
            boolean z2 = dualTextCtaButtonView.A03;
            BetterTextView betterTextView = dualTextCtaButtonView.A01;
            if (z2) {
                CharSequence transformation2 = null;
                if (str == null) {
                    transformation = null;
                } else {
                    C5EU c5eu = dualTextCtaButtonView.A00;
                    Preconditions.checkNotNull(c5eu);
                    transformation = c5eu.getTransformation(str, dualTextCtaButtonView.A01);
                }
                betterTextView.setText(transformation);
                BetterTextView betterTextView2 = dualTextCtaButtonView.A02;
                if (str2 != null) {
                    C5EU c5eu2 = dualTextCtaButtonView.A00;
                    Preconditions.checkNotNull(c5eu2);
                    transformation2 = c5eu2.getTransformation(str2, dualTextCtaButtonView.A02);
                }
                betterTextView2.setText(transformation2);
            } else {
                betterTextView.setText(str);
                dualTextCtaButtonView.A02.setText(str2);
            }
        } else {
            SingleTextCtaButtonView singleTextCtaButtonView = paymentCtaButtonView.A02;
            paymentCtaButtonView.A01 = singleTextCtaButtonView;
            singleTextCtaButtonView.setVisibility(0);
            paymentCtaButtonView.A00.setVisibility(8);
            paymentCtaButtonView.A02.A05(str);
        }
        paymentCtaButtonView.setOnClickListener(viewOnClickListenerC37775HxG);
        if (viewOnClickListenerC37775HxG.A07) {
            AbstractC36440HSv.A0m(context, paymentCtaButtonView, C01903.payments_button_enabled_green_background);
            View view3 = (View) paymentCtaButtonView.A01;
            Drawable drawable2 = view3.getContext().getDrawable(C01903.payments_button_enabled_green_background);
            if (drawable2 != null) {
                view3.setBackground(drawable2);
            }
            z = true;
        } else {
            AbstractC36440HSv.A0m(context, paymentCtaButtonView, C01903.payments_button_enabled_gray_background);
            View view4 = (View) paymentCtaButtonView.A01;
            AbstractC36440HSv.A0m(view4.getContext(), view4, C01903.payments_button_enabled_gray_background);
            z = false;
        }
        paymentCtaButtonView.setEnabled(z);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1N(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        C24750yX.A0G(layoutInflater, 0);
        super.A1N(bundle, layoutInflater, view, viewGroup);
        if (view != null) {
            this.A01 = view;
            MigColorScheme migColorSchemeA0W = AbstractC36439HSu.A0W(view);
            this.A02 = (ConstraintLayout) view.requireViewById(R.id._name_removed__res_0x7f0b054f);
            View view2 = this.A01;
            C24750yX.A0F(view2);
            C18P.A11(view2, migColorSchemeA0W);
            A01(this);
            View view3 = this.A01;
            if (view3 == null || this.A06 == null) {
                return;
            }
            TextView textViewA0C = ECI.A0C(view3, R.id._name_removed__res_0x7f0b0449);
            AbstractC36439HSu.A1F(textViewA0C, this.A09.A00);
            String strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A05(this), 2132019601);
            String strA0k2 = AbstractC93744aC.A0k(AbstractC93744aC.A05(this), 2132021327);
            SpannableString spannableStringA0d = AbstractC36435HSq.A0d(strA0k);
            C37176Hju c37176Hju = new C37176Hju(this, 5);
            int iA08 = AbstractC18130li.A08(strA0k, strA0k2, 0, false);
            spannableStringA0d.setSpan(c37176Hju, iA08, strA0k2.length() + iA08, 33);
            textViewA0C.setText(spannableStringA0d);
            AbstractC36439HSu.A1E(textViewA0C);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A03 = C18P.A0L(this);
        this.A05 = (InterfaceC44114KrK) context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        int iA05 = C0DX.A05(-1980060918);
        if (this.A00 != null && (str = this.A08) != null && str.length() != 0) {
            C41695Jlw c41695Jlw = (C41695Jlw) AbstractC165617oR.A0l(this, 115144);
            FbUserSession fbUserSession = this.A03;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            Context contextRequireContext = requireContext();
            Uri uri = this.A00;
            C24750yX.A0F(uri);
            String str2 = this.A08;
            C24750yX.A0F(str2);
            c41695Jlw.A02(contextRequireContext, uri, fbUserSession, new KF0(this), str2);
        }
        C0DX.A0B(-411772130, iA05);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1733834150);
        C24750yX.A0G(layoutInflater, 0);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A08 = bundle2.getString("invoice_id");
            Bundle bundle3 = this.mArguments;
            C24750yX.A0F(bundle3);
            this.A06 = (ConfirmButtonComponent) bundle3.getParcelable("confirm_button_param_key");
        }
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e007a, viewGroup, false);
        C0DX.A08(688195478, iA02);
        return viewInflate;
    }
}
