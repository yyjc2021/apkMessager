package p000X;

import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.ViewGroup;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.resources.p103ui.FbTextView;

/* loaded from: classes9.dex */
public final class NwE implements InterfaceC50843OfD {
    public C0M4 A00;
    public InterfaceC76673fl A01;
    public CardFormParams A02;
    public LKB A03;
    public AbstractC48678NGv A04;

    @Override // p000X.InterfaceC50843OfD
    public OS4 ApK(ViewGroup viewGroup, CardFormParams cardFormParams) {
        this.A02 = cardFormParams;
        LKB lkb = new LKB(viewGroup.getContext());
        this.A03 = lkb;
        lkb.A03.setMovementMethod(new LinkMovementMethod());
        LKB lkb2 = this.A03;
        C0DK c0dk = new C0DK(lkb2.getResources());
        c0dk.A05(new C44997LIs(this), 17);
        c0dk.A02(2132023646);
        c0dk.A01();
        SpannableString spannableStringA00 = c0dk.A00();
        C0DK c0dk2 = new C0DK(this.A03.getResources());
        c0dk2.A02(NOo.A02() ? 2132026861 : 2132023645);
        c0dk2.A07("[[payments_terms_token]]", spannableStringA00);
        lkb2.A03.setText(c0dk2.A00());
        this.A03.A01.A00.setText(2132023647);
        LKB lkb3 = this.A03;
        lkb3.A04.setVisibility(8);
        lkb3.A02.setVisibility(8);
        FbTextView fbTextView = lkb3.A03;
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(fbTextView);
        marginLayoutParamsA0i.setMargins(marginLayoutParamsA0i.leftMargin, AbstractC36437HSs.A0S(lkb3).getDimensionPixelSize(C01882._name_removed__res_0x7f19000e), marginLayoutParamsA0i.rightMargin, marginLayoutParamsA0i.bottomMargin);
        fbTextView.setLayoutParams(marginLayoutParamsA0i);
        CardFormCommonParams cardFormCommonParamsAeC = this.A02.AeC();
        if (cardFormCommonParamsAeC.fbPaymentCard == null || !cardFormCommonParamsAeC.cardFormStyleParams.showDeleteButton) {
            this.A03.A05();
        } else {
            ViewOnClickListenerC48815NbS.A01(this.A03, this, 37);
        }
        return this.A03;
    }

    @Override // p000X.InterfaceC50843OfD
    public OS4 ArL(ViewGroup viewGroup, CardFormParams cardFormParams) {
        return null;
    }

    @Override // p000X.OUO
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A04 = abstractC48678NGv;
    }
}
