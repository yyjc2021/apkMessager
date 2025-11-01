package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.Guideline;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.locale.Country;
import com.facebook.common.locale.LocaleMember;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.checkout.configuration.model.bubble.BubbleComponent;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.ImageDetailView;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.p093ui.PaymentMethodBubbleView;
import com.facebook.payments.p093ui.PaymentsErrorView;
import com.facebook.payments.p2p.util.P2pCardFormParams;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.cardform.CardFormStyle;
import com.facebook.payments.paymentmethods.cardform.CardFormStyleParams;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.paymentmethods.model.VerifyField;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbTextView;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public class LTH extends C62082rd implements InterfaceC876245z {
    public static final ImmutableList A0t = ImmutableList.m412of((Object) Country.A00(null, "GB"), (Object) Country.A00(null, "FR"));
    public static final String __redex_internal_original_name = "CardFormV2Fragment";
    public Context A00;
    public View A01;
    public ViewGroup A02;
    public ImageView A03;
    public LinearLayout A04;
    public LinearLayout A05;
    public LinearLayout A06;
    public LinearLayout A07;
    public ProgressBar A08;
    public FbUserSession A09;
    public Country A0A;
    public HTL A0B;
    public OUP A0C;
    public InterfaceC50535OXi A0D;
    public InterfaceC50843OfD A0E;
    public NPb A0F;
    public C46458M2p A0G;
    public C48785Nax A0H;
    public C48784Naw A0I;
    public C48786Nay A0J;
    public PaymentFormEditTextView A0K;
    public PaymentFormEditTextView A0L;
    public PaymentFormEditTextView A0M;
    public PaymentFormEditTextView A0N;
    public PaymentFormEditTextView A0O;
    public PaymentFormEditTextView A0P;
    public PaymentMethodBubbleView A0Q;
    public OS4 A0R;
    public PaymentsErrorView A0S;
    public PaymentsErrorView A0T;
    public PaymentsErrorView A0U;
    public C41962JsX A0V;
    public AbstractC46369Lyd A0W;
    public C48351Mzo A0X;
    public FbFrameLayout A0Y;
    public FbFrameLayout A0Z;
    public FbTextView A0a;
    public FbTextView A0b;
    public FbTextView A0c;
    public FbTextView A0d;
    public I00 A0e;
    public ListenableFuture A0f;
    public Executor A0g;
    public boolean A0h;
    public boolean A0i;
    public NOr A0j;
    public String A0k;
    public final C0M4 A0n = C271918d.A00(164032);
    public final C0M4 A0m = AbstractC93744aC.A0G();
    public final C0M4 A0l = new C27801Bb(this, 132003);
    public final C0M4 A0o = AbstractC44814L6t.A0H();
    public final AtomicBoolean A0s = AbstractC36435HSq.A1K(true);
    public final AbstractC48678NGv A0r = new Lz9(this, 4);
    public final C48781Nat A0p = new C48781Nat(this);
    public final C48781Nat A0q = new C48781Nat(this);

    public static AbstractC48405N3e A01(LTH lth) {
        MXO mxo = (MXO) lth.A0l.get();
        PaymentsLoggingSessionData paymentsLoggingSessionData = CardFormParams.A00(lth).cardFormAnalyticsParams.paymentsLoggingSessionData;
        AnonymousClass066.A00(paymentsLoggingSessionData);
        return mxo.A00(paymentsLoggingSessionData.sessionId);
    }

    public static void A02(Country country, LTH lth) {
        lth.A0K.setVisibility(AbstractC165627oS.A01(lth.A0F.A0C(lth.A0A, VerifyField.ZIP) ? 1 : 0));
        AbstractC44814L6t.A12(AbstractC93744aC.A05(lth), lth.A0K, A0t.contains(country) ? 2132023563 : 2132033928);
        lth.A0K.A0k(lth.A0F.A0B.A00.Ay2(lth.A0A));
        AbstractC44813L6s.A16(lth.A0K, T9P.A03.contains(LocaleMember.A01(country)) ? 524433 : 3);
    }

    public static void A03(LTH lth) throws Resources.NotFoundException {
        PaymentsErrorView paymentsErrorView = lth.A0S;
        if (paymentsErrorView != null) {
            paymentsErrorView.setVisibility(0);
            lth.A0i = true;
        }
        PaymentsErrorView paymentsErrorView2 = lth.A0S;
        String string = paymentsErrorView2.getResources().getString(2132029351);
        paymentsErrorView2.A00.setVisibility(0);
        paymentsErrorView2.A00.setText(string);
        lth.A0P.A0i();
        lth.A0K.A0i();
        lth.A0O.A0i();
    }

    public static void A04(LTH lth) {
        if (lth.A02 != null) {
            C48653NEr c48653NEr = (C48653NEr) C272118f.A01(115068);
            AnonymousClass066.A00(lth.A09);
            c48653NEr.A01(lth.A02, 2132034965, lth.A0h);
        }
    }

    private void A05(boolean z) {
        this.A0L.setEnabled(z);
        this.A0O.setEnabled(z);
        this.A0P.setEnabled(z);
        this.A0K.setEnabled(z);
        this.A0N.setEnabled(z);
        if (A07(this)) {
            PaymentFormEditTextView paymentFormEditTextView = this.A0M;
            paymentFormEditTextView.getClass();
            paymentFormEditTextView.setEnabled(z);
        }
    }

    private boolean A06() {
        return NOr.A01() && CardFormParams.A00(this).paymentItemType == PaymentItemType.A01;
    }

    public static boolean A07(LTH lth) {
        FbFrameLayout fbFrameLayout = lth.A0Z;
        return (fbFrameLayout == null || lth.A0M == null || fbFrameLayout.getVisibility() != 0) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e7  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        NPb nPb;
        Country countryAbT;
        boolean z;
        this.A09 = AbstractC44815L6u.A0B(this);
        this.A0H = (C48785Nax) AbstractC272018e.A05(132260);
        this.A0I = (C48784Naw) AbstractC272018e.A05(82141);
        this.A0J = (C48786Nay) AbstractC272018e.A05(115056);
        this.A0G = (C46458M2p) AbstractC272018e.A05(132271);
        this.A0B = AbstractC36435HSq.A0s(643);
        this.A0X = (C48351Mzo) AbstractC165617oR.A0l(this, 115419);
        this.A0g = ECH.A17();
        this.A0V = (C41962JsX) AbstractC272018e.A05(114852);
        this.A0j = AbstractC44814L6t.A0W();
        this.A00 = AbstractC44815L6u.A09(this);
        Context context = getContext();
        CardFormParams cardFormParams = (CardFormParams) requireArguments().getParcelable("card_form_params");
        AbstractC48678NGv abstractC48678NGv = this.A0r;
        if (this instanceof Ly5) {
            Ly6 ly6 = new Ly6(context, cardFormParams, this, abstractC48678NGv);
            ly6.A01 = (C49767Nxv) AbstractC272018e.A05(132265);
            ly6.A00 = (C49766Nxu) AbstractC272018e.A05(132266);
            ly6.A02 = (C59130Tii) AbstractC272018e.A05(164137);
            nPb = ly6;
        } else {
            nPb = new NPb(context, cardFormParams, this, abstractC48678NGv);
        }
        this.A0F = nPb;
        if (bundle != null) {
            this.A0k = bundle.getString("fragment_tag");
            this.A0A = (Country) bundle.getParcelable("selected_country");
            z = bundle.getBoolean("EXTRA_DISABLED_PAYMENT_METHOD");
        } else {
            CardFormCommonParams cardFormCommonParamsA02 = CardFormParams.A02(nPb);
            FbPaymentCard fbPaymentCard = cardFormCommonParamsA02.fbPaymentCard;
            if (fbPaymentCard == null || (countryAbT = fbPaymentCard.AbT()) == null) {
                countryAbT = cardFormCommonParamsA02.A00;
            }
            this.A0A = countryAbT;
            FbPaymentCard fbPaymentCard2 = CardFormParams.A00(this).fbPaymentCard;
            if (fbPaymentCard2 instanceof PayPalBillingAgreement) {
                z = ((PayPalBillingAgreement) fbPaymentCard2).A05;
            } else if (fbPaymentCard2 != 0) {
                boolean zBbK = fbPaymentCard2.BbK();
                z = true;
                if (!zBbK) {
                    z = false;
                }
            }
        }
        this.A0h = z;
    }

    public void A1X() {
        this.A08.setVisibility(8);
        this.A01.setAlpha(1.0f);
        A05(true);
    }

    public void A1Y() {
        CardFormStyleParams cardFormStyleParams = CardFormParams.A00(this).cardFormStyleParams;
        this.A0W.setVisibility(AbstractC165627oS.A01(cardFormStyleParams.showSubmitButton ? 1 : 0));
        this.A0W.A0V(cardFormStyleParams.saveButtonText);
        ViewOnClickListenerC48815NbS.A01(this.A0W, this, 36);
    }

    public void A1Z() throws Resources.NotFoundException {
        String string;
        if (NOr.A01()) {
            string = AbstractC93744aC.A05(this).getString(NOr.A03() ? 2132029840 : 2132034659);
        } else {
            NPb nPb = this.A0F;
            String string2 = AbstractC93744aC.A05(this).getString(2132019797);
            String string3 = AbstractC93744aC.A05(this).getString(2132019798);
            CardFormCommonParams cardFormCommonParamsA01 = CardFormParams.A01(nPb);
            FbPaymentCard fbPaymentCard = cardFormCommonParamsA01.fbPaymentCard;
            String str = cardFormCommonParamsA01.cardFormStyleParams.title;
            string = (String) (fbPaymentCard == null ? MoreObjects.firstNonNull(str, string2) : MoreObjects.firstNonNull(str, string3));
        }
        OUP oup = this.A0C;
        if (oup != null) {
            oup.Cxh(C0RG.A00, string);
            AnonymousClass066.A00(this.mView);
            OUP oup2 = this.A0C;
            Integer num = C0RG.A01;
            NPb nPb2 = this.A0F;
            oup2.Cxh(num, nPb2.A06.getTransformation((String) MoreObjects.firstNonNull(CardFormParams.A01(nPb2).cardFormStyleParams.saveButtonText, getString(2132019799)), this.mView).toString());
        }
    }

    public void A1a() {
        boolean z;
        String strA0p;
        if (this instanceof Ly5) {
            Ly5 ly5 = (Ly5) this;
            NPb nPb = ly5.A0F;
            FbUserSession fbUserSession = ly5.A01;
            AnonymousClass066.A00(fbUserSession);
            String strA0p2 = AbstractC22356AkH.A0p(ly5.A0L.A02);
            String strA0p3 = AbstractC22356AkH.A0p(ly5.A0O.A02);
            String strA0p4 = AbstractC22356AkH.A0p(ly5.A0P.A02);
            String strA0p5 = AbstractC22356AkH.A0p(ly5.A0K.A02);
            Country country = ly5.A0A;
            String strA0p6 = AbstractC22356AkH.A0p(ly5.A04.A02);
            String strA0p7 = AbstractC22356AkH.A0p(ly5.A02.A02);
            String strA0p8 = AbstractC22356AkH.A0p(ly5.A03.A02);
            PaymentFormEditTextView paymentFormEditTextView = ly5.A0M;
            nPb.A09(fbUserSession, country, strA0p2, strA0p3, strA0p4, strA0p5, strA0p6, strA0p7, strA0p8, paymentFormEditTextView != null ? AbstractC22356AkH.A0p(paymentFormEditTextView.A02) : null, false);
            return;
        }
        OS4 os4 = this.A0R;
        if (os4 instanceof OS1) {
            C45240LaU c45240LaU = (C45240LaU) ((OS1) os4);
            z = false;
            if ((c45240LaU.A04 instanceof P2pCardFormParams) && c45240LaU.A06.isChecked() && !((P2pCardFormParams) c45240LaU.A04).A08) {
                z = true;
            }
        } else {
            z = false;
        }
        NPb nPb2 = this.A0F;
        FbUserSession fbUserSession2 = this.A09;
        AnonymousClass066.A00(fbUserSession2);
        String strA0p9 = AbstractC22356AkH.A0p(this.A0L.A02);
        String strA0p10 = AbstractC22356AkH.A0p(this.A0O.A02);
        String strA0p11 = AbstractC22356AkH.A0p(this.A0P.A02);
        String strA0p12 = AbstractC22356AkH.A0p(this.A0K.A02);
        Country country2 = this.A0A;
        if (A07(this)) {
            PaymentFormEditTextView paymentFormEditTextView2 = this.A0M;
            paymentFormEditTextView2.getClass();
            strA0p = AbstractC22356AkH.A0p(paymentFormEditTextView2.A02);
        } else {
            strA0p = null;
        }
        nPb2.A09(fbUserSession2, country2, strA0p9, strA0p10, strA0p11, strA0p12, null, null, null, strA0p, z);
    }

    public void A1b() {
        this.A0L.A0l("");
        this.A0O.A0l("");
        this.A0P.A0l("");
        this.A0K.A0l("");
        this.A0N.A0l("");
        if (A07(this)) {
            PaymentFormEditTextView paymentFormEditTextView = this.A0M;
            paymentFormEditTextView.getClass();
            paymentFormEditTextView.A0l("");
        }
    }

    public void A1c() {
        this.A08.setVisibility(0);
        this.A01.setAlpha(0.2f);
        A05(false);
    }

    public void A1d() {
        if (this.A0i) {
            PaymentsErrorView paymentsErrorView = this.A0T;
            if (paymentsErrorView != null) {
                paymentsErrorView.setVisibility(8);
                this.A0i = false;
            }
            PaymentsErrorView paymentsErrorView2 = this.A0U;
            if (paymentsErrorView2 != null) {
                paymentsErrorView2.setVisibility(8);
                this.A0i = false;
            }
            PaymentsErrorView paymentsErrorView3 = this.A0S;
            if (paymentsErrorView3 != null) {
                paymentsErrorView3.setVisibility(8);
                this.A0i = false;
            }
            this.A0P.A0j();
            this.A0K.A0j();
            this.A0O.A0j();
        }
    }

    public void A1e() {
        this.A07.setPadding((int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f190091), 0, (int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f19001b), 0);
        C48719NNc.A01(this.A00, this.A07, AbstractC44810L6p.A0H(this.A0o));
        this.A0Y.setPadding(0, 0, 0, 0);
        this.A05.setPadding(0, 0, 0, 0);
        this.A0T.setPadding(0, (int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f190004), 0, (int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f190004));
        this.A0K.setPadding(0, 0, 0, 0);
        this.A0U.setPadding(0, (int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f190004), 0, (int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f190004));
        this.A0N.setPadding(0, 0, 0, 0);
        this.A0S.setPadding(0, 0, 0, 0);
        FbFrameLayout fbFrameLayout = this.A0Z;
        if (fbFrameLayout != null) {
            fbFrameLayout.setPadding(0, 0, 0, 0);
        }
    }

    public void A1f(FbPaymentCardType fbPaymentCardType) {
        ImageView imageView = this.A03;
        Context context = getContext();
        Integer num = C0RG.A0C;
        imageView.setImageDrawable(context.getDrawable(fbPaymentCardType.mRectangularDrawableResourceIdModern));
        OUP oup = this.A0C;
        if (oup != null) {
            oup.Cxh(num, fbPaymentCardType.mPaymentCardType.association);
        }
    }

    public void A1g(Integer num) {
        C41962JsX c41962JsX;
        PaymentFormEditTextView paymentFormEditTextView;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            c41962JsX = this.A0V;
            paymentFormEditTextView = this.A0L;
        } else if (iIntValue == 1) {
            c41962JsX = this.A0V;
            paymentFormEditTextView = this.A0O;
        } else if (iIntValue == 2) {
            c41962JsX = this.A0V;
            paymentFormEditTextView = this.A0P;
        } else if (iIntValue != 3) {
            if (iIntValue != 7 || !A07(this)) {
                return;
            }
            c41962JsX = this.A0V;
            paymentFormEditTextView = this.A0M;
            paymentFormEditTextView.getClass();
        } else {
            if (this.A0K.getVisibility() != 0) {
                return;
            }
            c41962JsX = this.A0V;
            paymentFormEditTextView = this.A0K;
        }
        c41962JsX.A03(paymentFormEditTextView);
    }

    public void A1h(Integer num) {
        PaymentFormEditTextView paymentFormEditTextView;
        if (num.intValue() != 2) {
            this.A0K.A0l("");
            paymentFormEditTextView = this.A0K;
        } else {
            this.A0P.A0l("");
            paymentFormEditTextView = this.A0P;
        }
        paymentFormEditTextView.A0Y(null);
        paymentFormEditTextView.A0e(false);
    }

    public void A1i(Integer num) {
        String strA0p;
        boolean zA0D;
        InterfaceC50535OXi interfaceC50535OXi;
        if (this instanceof Ly5) {
            Ly5 ly5 = (Ly5) this;
            NPb nPb = ly5.A0F;
            String strA0p2 = AbstractC22356AkH.A0p(ly5.A0L.A02);
            String strA0p3 = AbstractC22356AkH.A0p(ly5.A0O.A02);
            String strA0p4 = AbstractC22356AkH.A0p(ly5.A0P.A02);
            String strA0p5 = AbstractC22356AkH.A0p(ly5.A0K.A02);
            Country country = ly5.A0A;
            String strA0p6 = AbstractC22356AkH.A0p(ly5.A04.A02);
            String strA0p7 = AbstractC22356AkH.A0p(ly5.A02.A02);
            String strA0p8 = AbstractC22356AkH.A0p(ly5.A03.A02);
            PaymentFormEditTextView paymentFormEditTextView = ly5.A0M;
            zA0D = nPb.A0D(country, num, strA0p2, strA0p3, strA0p4, strA0p5, strA0p6, strA0p7, strA0p8, paymentFormEditTextView != null ? AbstractC22356AkH.A0p(paymentFormEditTextView.A02) : null);
            interfaceC50535OXi = ly5.A0D;
            if (interfaceC50535OXi == null) {
                return;
            }
        } else {
            NPb nPb2 = this.A0F;
            String strA0p9 = AbstractC22356AkH.A0p(this.A0L.A02);
            String strA0p10 = AbstractC22356AkH.A0p(this.A0O.A02);
            String strA0p11 = AbstractC22356AkH.A0p(this.A0P.A02);
            String strA0p12 = AbstractC22356AkH.A0p(this.A0K.A02);
            Country country2 = this.A0A;
            String strA0p13 = null;
            if (A07(this)) {
                PaymentFormEditTextView paymentFormEditTextView2 = this.A0M;
                paymentFormEditTextView2.getClass();
                strA0p = AbstractC22356AkH.A0p(paymentFormEditTextView2.A02);
            } else {
                strA0p = null;
            }
            zA0D = nPb2.A0D(country2, num, strA0p9, strA0p10, strA0p11, strA0p12, null, null, null, strA0p);
            if (this.A0D == null) {
                return;
            }
            if (zA0D) {
                if (A07(this)) {
                    PaymentFormEditTextView paymentFormEditTextView3 = this.A0M;
                    paymentFormEditTextView3.getClass();
                    strA0p13 = AbstractC22356AkH.A0p(paymentFormEditTextView3.A02);
                }
                new C48200Mvp(this.A0A, null, null, null, AbstractC22356AkH.A0p(this.A0K.A02), AbstractC22356AkH.A0p(this.A0L.A02), strA0p13, AbstractC22356AkH.A0p(this.A0O.A02), AbstractC22356AkH.A0p(this.A0P.A02), 0, 0, false);
            }
            interfaceC50535OXi = this.A0D;
        }
        interfaceC50535OXi.C6i(zA0D);
    }

    public void A1j(Integer num, String str, boolean z) {
        PaymentFormEditTextView paymentFormEditTextView;
        FbTextView fbTextView;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            paymentFormEditTextView = this.A0L;
            boolean z2 = paymentFormEditTextView.A04;
            if (z) {
                if (z2) {
                    this.A0a.setVisibility(8);
                }
                paymentFormEditTextView = this.A0L;
                paymentFormEditTextView.A0Y(null);
                paymentFormEditTextView.A0e(false);
                return;
            }
            if (z2) {
                this.A0a.setText(str);
                fbTextView = this.A0a;
                fbTextView.setVisibility(0);
                return;
            }
            paymentFormEditTextView.A0m(str);
        }
        if (iIntValue == 1) {
            paymentFormEditTextView = this.A0O;
            boolean z3 = paymentFormEditTextView.A04;
            if (z) {
                if (z3) {
                    this.A0c.setVisibility(8);
                }
                paymentFormEditTextView = this.A0O;
                paymentFormEditTextView.A0Y(null);
                paymentFormEditTextView.A0e(false);
                return;
            }
            if (z3) {
                this.A0c.setText(str);
                fbTextView = this.A0c;
                fbTextView.setVisibility(0);
                return;
            }
            paymentFormEditTextView.A0m(str);
        }
        if (iIntValue == 2) {
            paymentFormEditTextView = this.A0P;
            boolean z4 = paymentFormEditTextView.A04;
            if (z) {
                if (z4) {
                    this.A0b.setVisibility(8);
                }
                paymentFormEditTextView = this.A0P;
                paymentFormEditTextView.A0Y(null);
                paymentFormEditTextView.A0e(false);
                return;
            }
            if (z4) {
                this.A0b.setText(str);
                fbTextView = this.A0b;
                fbTextView.setVisibility(0);
                return;
            }
            paymentFormEditTextView.A0m(str);
        }
        if (iIntValue != 3) {
            if (iIntValue == 7 && A07(this)) {
                paymentFormEditTextView = this.A0M;
                if (!z) {
                    paymentFormEditTextView.getClass();
                    paymentFormEditTextView.A0m(str);
                } else {
                    paymentFormEditTextView.getClass();
                    paymentFormEditTextView.A0Y(null);
                    paymentFormEditTextView.A0e(false);
                    return;
                }
            }
            return;
        }
        paymentFormEditTextView = this.A0K;
        boolean z5 = paymentFormEditTextView.A04;
        if (z) {
            if (z5) {
                this.A0d.setVisibility(8);
            }
            paymentFormEditTextView = this.A0K;
            paymentFormEditTextView.A0Y(null);
            paymentFormEditTextView.A0e(false);
            return;
        }
        if (z5) {
            this.A0d.setText(str);
            fbTextView = this.A0d;
            fbTextView.setVisibility(0);
            return;
        }
        paymentFormEditTextView.A0m(str);
    }

    public void A1k(boolean z, Integer num) {
        int iIntValue = num.intValue();
        (iIntValue != 1 ? iIntValue != 2 ? this.A0K : this.A0P : this.A0O).setEnabled(z);
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        NPb.A04(this.A0F, "payflows_cancel");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0068  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) {
        C0NH c0nhA0I;
        String str;
        String str2;
        C0NH c0nhA0I2;
        String str3;
        String str4;
        if (i == 1) {
            if (i2 != -1) {
                if (i2 == 0) {
                    A01(this).A03(CardFormParams.A00(this).paymentItemType.mValue);
                    return;
                }
                return;
            }
            if (intent != null) {
                String stringExtra = intent.getStringExtra("credit_card_number");
                String stringExtra2 = intent.getStringExtra(AbstractC50862Ofx.A00(81));
                if (stringExtra != null) {
                    String strA01 = AbstractC48603NBv.A01(getContext(), stringExtra);
                    if (TextUtils.isEmpty(strA01)) {
                        c0nhA0I2 = C18N.A0I(this.A0m);
                        str3 = __redex_internal_original_name;
                        str4 = "Card Scan : failed to decrypt the card number";
                    } else {
                        this.A0L.A0l(strA01);
                        this.A0p.A00 = true;
                        if (stringExtra2 == null) {
                            String strA012 = AbstractC48603NBv.A01(getContext(), stringExtra2);
                            if (!TextUtils.isEmpty(strA012) && strA012.contains("/")) {
                                this.A0O.A0l(strA012.replace("/", ""));
                                this.A0q.A00 = true;
                                A01(this).A05(CardFormParams.A00(this).paymentItemType.mValue);
                            }
                            c0nhA0I = C18N.A0I(this.A0m);
                            str = __redex_internal_original_name;
                            str2 = "Card Scan : failed to decrypt the expiration date";
                        } else {
                            c0nhA0I = C18N.A0I(this.A0m);
                            str = __redex_internal_original_name;
                            str2 = "Card Scan : expiration date did not come in scanned result";
                        }
                    }
                } else {
                    c0nhA0I2 = C18N.A0I(this.A0m);
                    str3 = __redex_internal_original_name;
                    str4 = "Card Scan : Card Number did not come in scanned result";
                }
                c0nhA0I2.DBI(str3, str4);
                if (stringExtra2 == null) {
                }
            } else {
                c0nhA0I = C18N.A0I(this.A0m);
                str = __redex_internal_original_name;
                str2 = "Card Scan : resultCode is success but data is null from Card Scan SDK";
            }
            c0nhA0I.DBI(str, str2);
            A01(this).A05(CardFormParams.A00(this).paymentItemType.mValue);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1418639203);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A00), viewGroup, this instanceof Ly5 ? C01932._name_removed__res_0x7f1e0799 : this instanceof Ly4 ? C01932._name_removed__res_0x7f1e0101 : A06() ? C01932._name_removed__res_0x7f1e07d1 : C01932._name_removed__res_0x7f1e0798);
        C0DX.A08(-1741809234, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1112651006);
        this.A07 = null;
        this.A06 = null;
        this.A01 = null;
        this.A0Y = null;
        this.A0L = null;
        this.A05 = null;
        this.A0O = null;
        this.A0P = null;
        this.A0T = null;
        this.A0K = null;
        this.A0U = null;
        this.A0N = null;
        this.A0S = null;
        this.A03 = null;
        this.A08 = null;
        this.A0W = null;
        this.A0Q = null;
        NPb nPb = this.A0F;
        AbstractC44814L6t.A1E(nPb.A08);
        nPb.A02 = null;
        nPb.A01 = null;
        nPb.A04 = null;
        nPb.A03 = null;
        ListenableFuture listenableFuture = this.A0f;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
            this.A0f = null;
        }
        this.A02 = null;
        this.A04 = null;
        this.A0Z = null;
        this.A0M = null;
        super.onDestroyView();
        C0DX.A08(1232150634, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("fragment_tag", this.A0k);
        bundle.putParcelable("selected_country", this.A0A);
        bundle.putBoolean("EXTRA_DISABLED_PAYMENT_METHOD", this.A0h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        C0M4 c0m4;
        PaymentFormEditTextView paymentFormEditTextView;
        String strA0b;
        super.onViewCreated(view, bundle);
        this.A07 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1346);
        this.A06 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0c59);
        this.A01 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0d27);
        this.A0Y = (FbFrameLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b03fb);
        this.A0L = (PaymentFormEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b03fc);
        this.A05 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b07df);
        this.A0O = (PaymentFormEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b07de);
        this.A0P = (PaymentFormEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1400);
        this.A0T = (PaymentsErrorView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1256);
        this.A0K = (PaymentFormEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0228);
        this.A0U = (PaymentsErrorView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1257);
        this.A0N = (PaymentFormEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05da);
        this.A0S = (PaymentsErrorView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0fa9);
        this.A03 = (ImageView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b03fd);
        this.A08 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b03f9);
        this.A0W = (AbstractC46369Lyd) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b15bf);
        this.A0Q = (PaymentMethodBubbleView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b081d);
        this.A02 = (ViewGroup) AbstractC07540Bh.A01(this.mView, R.id._name_removed__res_0x7f0b10d8);
        this.A04 = (LinearLayout) this.A07.findViewById(R.id._name_removed__res_0x7f0b0417);
        this.A0M = (PaymentFormEditTextView) AbstractC07540Bh.A01(this.mView, R.id._name_removed__res_0x7f0b0403);
        FbFrameLayout fbFrameLayout = (FbFrameLayout) AbstractC07540Bh.A01(this.mView, R.id._name_removed__res_0x7f0b0402);
        this.A0Z = fbFrameLayout;
        int iA01 = AbstractC165627oS.A01(CardFormParams.A00(this).cardFormStyleParams.showCardholderNameField ? 1 : 0);
        if (fbFrameLayout != null) {
            fbFrameLayout.setVisibility(iA01);
        }
        LinearLayout linearLayout = this.A04;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        if (A06()) {
            this.A0a = (FbTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b03f7);
            this.A0c = (FbTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b07e0);
            this.A0b = (FbTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0630);
            this.A0d = (FbTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b18ed);
        }
        if (A06()) {
            ImageView imageView = this.A03;
            imageView.setPadding(imageView.getPaddingLeft(), this.A03.getPaddingTop() + 16, this.A03.getPaddingRight() + 16, this.A03.getPaddingBottom());
        }
        C48719NNc.A01(this.A00, this.A07, AbstractC44810L6p.A0H(this.A0o));
        AbstractC165617oR.A11(this.A0Y, 0);
        AbstractC165617oR.A11(this.A05, 0);
        AbstractC165617oR.A11(this.A0N, 0);
        AbstractC165617oR.A11(AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b02cb), 0);
        FbFrameLayout fbFrameLayout2 = this.A0Z;
        if (fbFrameLayout2 != null) {
            AbstractC165617oR.A11(fbFrameLayout2, 0);
        }
        if (CardFormParams.A02(this.A0F).fbPaymentCard == null) {
            AbstractC44813L6s.A16(this.A0L, 4);
            C48778Naq c48778Naq = new C48778Naq(this, 21);
            C48785Nax c48785Nax = this.A0H;
            c48785Nax.A00 = ' ';
            AbstractC44813L6s.A0s(c48785Nax, this.A0L);
            AbstractC44813L6s.A0s(c48778Naq, this.A0L);
            AbstractC44813L6s.A0s(this.A0p, this.A0L);
            this.A0L.setOnFocusChangeListener(new ViewOnFocusChangeListenerC48821NbY(this, 0));
            A1f(NMg.A00(CardFormParams.A02(this.A0F).newCreditCardOption, AbstractC22356AkH.A0p(this.A0L.A02)));
        }
        C48778Naq c48778Naq2 = new C48778Naq(this, 22);
        AbstractC44813L6s.A16(this.A0O, 4);
        AbstractC44813L6s.A0s(this.A0I, this.A0O);
        AbstractC44813L6s.A0s(c48778Naq2, this.A0O);
        AbstractC44813L6s.A0s(this.A0q, this.A0O);
        AbstractC44813L6s.A16(this.A0P, 18);
        C48778Naq c48778Naq3 = new C48778Naq(this, 23);
        AbstractC44813L6s.A0s(this.A0J, this.A0P);
        AbstractC44813L6s.A0s(c48778Naq3, this.A0P);
        C48778Naq c48778Naq4 = new C48778Naq(this, 24);
        AbstractC44813L6s.A0s(this.A0G, this.A0K);
        AbstractC44813L6s.A0s(c48778Naq4, this.A0K);
        if (A07(this)) {
            C48778Naq c48778Naq5 = new C48778Naq(this, 25);
            PaymentFormEditTextView paymentFormEditTextView2 = this.A0M;
            paymentFormEditTextView2.getClass();
            AbstractC44813L6s.A0s(c48778Naq5, paymentFormEditTextView2);
        }
        boolean z = this instanceof Ly5;
        C48849Nc3 c48849Nc3 = new C48849Nc3(this, z ? 8 : 7);
        this.A0L.A02.setOnEditorActionListener(c48849Nc3);
        this.A0O.A02.setOnEditorActionListener(c48849Nc3);
        this.A0P.A02.setOnEditorActionListener(c48849Nc3);
        this.A0K.A02.setOnEditorActionListener(c48849Nc3);
        if (A07(this)) {
            PaymentFormEditTextView paymentFormEditTextView3 = this.A0M;
            paymentFormEditTextView3.getClass();
            paymentFormEditTextView3.A02.setOnEditorActionListener(c48849Nc3);
        }
        NPb nPb = this.A0F;
        C46842MSk c46842MSk = (C46842MSk) nPb.A00.get();
        CardFormStyle cardFormStyle = CardFormParams.A01(nPb).cardFormStyle;
        if (cardFormStyle == CardFormStyle.TXN_HUB) {
            c0m4 = c46842MSk.A00;
        } else {
            ImmutableMap immutableMap = c46842MSk.A02;
            if (!immutableMap.containsKey(cardFormStyle)) {
                cardFormStyle = CardFormStyle.SIMPLE;
            }
            c0m4 = ((MVB) immutableMap.get(cardFormStyle)).A03;
        }
        InterfaceC50843OfD interfaceC50843OfD = (InterfaceC50843OfD) c0m4.get();
        this.A0E = interfaceC50843OfD;
        interfaceC50843OfD.D2e(this.A0r);
        OS4 os4ArL = interfaceC50843OfD.ArL(this.A06, this.A0F.A02);
        if (os4ArL != null) {
            this.A06.addView((View) os4ArL, 0);
        }
        InterfaceC50843OfD interfaceC50843OfD2 = this.A0E;
        AnonymousClass066.A00(this.A09);
        OS4 os4ApK = interfaceC50843OfD2.ApK(this.A06, this.A0F.A02);
        this.A0R = os4ApK;
        if (os4ApK != 0) {
            this.A06.addView((View) os4ApK);
        }
        A1Y();
        AbstractC44814L6t.A12(AbstractC93744aC.A05(this), this.A0N, 2132021075);
        TS1 ts1 = (TS1) this.A0n.get();
        FbUserSession fbUserSession = this.A09;
        AnonymousClass066.A00(fbUserSession);
        I00 i00A1W = this.A0B.A1W(getContext(), ts1.A01(fbUserSession, CardFormParams.A00(this).paymentItemType), false);
        this.A0e = i00A1W;
        i00A1W.A06 = z ? new C49841O0t(this, new C49840O0s(this, 2), 0) : new C49840O0s(this, 2);
        ViewOnClickListenerC48815NbS.A01(this.A0N, this, 35);
        boolean z2 = CardFormParams.A00(this).hideCountrySelector;
        PaymentFormEditTextView paymentFormEditTextView4 = this.A0N;
        if (z2) {
            paymentFormEditTextView4.setVisibility(8);
        } else {
            paymentFormEditTextView4.setVisibility(0);
            this.A0N.A0l(this.A0A.A00.getDisplayCountry());
        }
        A02(this.A0A, this);
        FbPaymentCard fbPaymentCard = CardFormParams.A02(this.A0F).fbPaymentCard;
        if (fbPaymentCard != null) {
            PaymentFormEditTextView paymentFormEditTextView5 = this.A0L;
            FbPaymentCardType fbPaymentCardTypeAo2 = fbPaymentCard.Ao2();
            C24750yX.A0C(fbPaymentCardTypeAo2);
            String strAvQ = fbPaymentCard.AvQ();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            FbPaymentCardType fbPaymentCardType = FbPaymentCardType.A01;
            sbA0k.append(NMg.A03(4));
            if (fbPaymentCardTypeAo2 == fbPaymentCardType) {
                sbA0k.append(" ");
                sbA0k.append(NMg.A03(6));
                sbA0k.append(" ");
                sbA0k.append(NMg.A03(1));
            } else {
                sbA0k.append(" ");
                sbA0k.append(NMg.A03(4));
                sbA0k.append(" ");
                sbA0k.append(NMg.A03(4));
                sbA0k.append(" ");
            }
            sbA0k.append(strAvQ);
            paymentFormEditTextView5.A0l(C24750yX.A03(sbA0k));
            PaymentFormEditTextView paymentFormEditTextView6 = this.A0O;
            try {
                String strAnM = fbPaymentCard.AnM();
                String strAnN = fbPaymentCard.AnN();
                int length = strAnN.length();
                strA0b = AbstractC10760Rg.A0b(strAnM, strAnN.substring(length - 2, length), '/');
            } catch (IndexOutOfBoundsException unused) {
                strA0b = "";
            }
            paymentFormEditTextView6.A0l(strA0b);
            this.A0K.A0l(fbPaymentCard.AbU());
            if (A07(this)) {
                PaymentFormEditTextView paymentFormEditTextView7 = this.A0M;
                paymentFormEditTextView7.getClass();
                paymentFormEditTextView7.A0l(fbPaymentCard.AeE());
            }
            PaymentFormEditTextView paymentFormEditTextView8 = this.A0L;
            paymentFormEditTextView8.A05 = true;
            paymentFormEditTextView8.A02.setEnabled(false);
            PaymentFormEditTextView paymentFormEditTextView9 = this.A0L;
            paymentFormEditTextView9.A0Y(null);
            paymentFormEditTextView9.A0e(false);
        }
        FbPaymentCard fbPaymentCard2 = CardFormParams.A02(this.A0F).fbPaymentCard;
        if (CardFormParams.A02(this.A0F).showOnlyErroredFields && fbPaymentCard2 != null && !fbPaymentCard2.BN0().isEmpty()) {
            PaymentFormEditTextView paymentFormEditTextView10 = this.A0L;
            if (paymentFormEditTextView10 != null) {
                paymentFormEditTextView10.setVisibility(8);
            }
            PaymentFormEditTextView paymentFormEditTextView11 = this.A0O;
            if (paymentFormEditTextView11 != null) {
                paymentFormEditTextView11.setVisibility(8);
            }
            PaymentFormEditTextView paymentFormEditTextView12 = this.A0P;
            if (paymentFormEditTextView12 != null) {
                paymentFormEditTextView12.setVisibility(8);
            }
            PaymentsErrorView paymentsErrorView = this.A0T;
            if (paymentsErrorView != null) {
                paymentsErrorView.setVisibility(8);
            }
            PaymentFormEditTextView paymentFormEditTextView13 = this.A0K;
            if (paymentFormEditTextView13 != null) {
                paymentFormEditTextView13.setVisibility(8);
            }
            PaymentsErrorView paymentsErrorView2 = this.A0U;
            if (paymentsErrorView2 != null) {
                paymentsErrorView2.setVisibility(8);
            }
            PaymentFormEditTextView paymentFormEditTextView14 = this.A0N;
            if (paymentFormEditTextView14 != null) {
                paymentFormEditTextView14.setVisibility(8);
            }
            PaymentsErrorView paymentsErrorView3 = this.A0S;
            if (paymentsErrorView3 != null) {
                paymentsErrorView3.setVisibility(8);
            }
            ImageView imageView2 = this.A03;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.A04;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            FbFrameLayout fbFrameLayout3 = this.A0Z;
            if (fbFrameLayout3 != null) {
                fbFrameLayout3.setVisibility(8);
            }
            ImmutableList immutableListBN0 = fbPaymentCard2.BN0();
            if (!immutableListBN0.isEmpty()) {
                this.A0P.setVisibility(0);
                C4GG it = immutableListBN0.iterator();
                while (it.hasNext()) {
                    int iOrdinal = ((VerifyField) it.next()).ordinal();
                    if (iOrdinal == 2) {
                        paymentFormEditTextView = this.A0O;
                    } else if (iOrdinal == 1) {
                        paymentFormEditTextView = this.A0K;
                    }
                    paymentFormEditTextView.setVisibility(0);
                }
            }
            this.A0L.A0i();
            this.A0P.A0i();
            this.A0K.A0i();
            this.A0O.A0i();
            A1d();
            A03(this);
        }
        AbstractC44814L6t.A12(AbstractC93744aC.A05(this), this.A0O, 2132033929);
        AbstractC44814L6t.A12(AbstractC93744aC.A05(this), this.A0P, 2132033930);
        if (A06()) {
            this.A0L.A0h();
            this.A0O.A0h();
            this.A0P.A0h();
            this.A0K.A0h();
            this.A0N.A0h();
            if (A07(this)) {
                PaymentFormEditTextView paymentFormEditTextView15 = this.A0M;
                paymentFormEditTextView15.getClass();
                paymentFormEditTextView15.A0h();
            }
        }
        A04(this);
        NPb nPb2 = this.A0F;
        if (CardFormParams.A01(nPb2).cardFormStyleParams.shouldStripPadding) {
            nPb2.A03.A1e();
        }
        nPb2.A03.A1Z();
        nPb2.A08();
        NewCreditCardOption newCreditCardOption = CardFormParams.A01(nPb2).newCreditCardOption;
        if (newCreditCardOption != null) {
            LTH lth = nPb2.A03;
            BubbleComponent bubbleComponent = newCreditCardOption.A00;
            if (bubbleComponent == null) {
                lth.A0Q.setVisibility(8);
            } else {
                try {
                    Lf3 lf3 = bubbleComponent.A00;
                    if (lf3 != null) {
                        lth.A0Q.setVisibility(0);
                        lth.A0Q.A04.A03(lf3, new C49845O0x(lth, 1));
                    } else {
                        C18N.A0I(lth.A0m).DBR(__redex_internal_original_name, "CheckoutInformation: BannerScreenComponent: DescriptionWithEntity is null");
                    }
                } catch (J08 e) {
                    C18N.A0I(lth.A0m).DBR(__redex_internal_original_name, AbstractC10760Rg.A1C("Unable to set FbPay Bubble Linkable Text: ", e));
                }
                String str = bubbleComponent.A01;
                if (TextUtils.isEmpty(str)) {
                    C18N.A0I(lth.A0m).DBR(__redex_internal_original_name, "CheckoutInformation: BannerScreenComponent: ImageUrl is null");
                } else {
                    PaymentMethodBubbleView paymentMethodBubbleView = lth.A0Q;
                    paymentMethodBubbleView.A02.setVisibility(0);
                    paymentMethodBubbleView.A01.setVisibility(8);
                    Guideline guideline = paymentMethodBubbleView.A00;
                    C125605vf c125605vf = (C125605vf) guideline.getLayoutParams();
                    if (!guideline.A00 || c125605vf.A01 != 0.0804f) {
                        c125605vf.A01 = 0.0804f;
                        guideline.setLayoutParams(c125605vf);
                    }
                    Context context = paymentMethodBubbleView.getContext();
                    paymentMethodBubbleView.setBackground(context.getDrawable(C01903.payment_method_bubble_background));
                    if (paymentMethodBubbleView.getBackground() instanceof GradientDrawable) {
                        GradientDrawable gradientDrawable = (GradientDrawable) paymentMethodBubbleView.getBackground();
                        C48719NNc c48719NNcA0O = AbstractC44815L6u.A0O(context, paymentMethodBubbleView.A03);
                        gradientDrawable.setColor(C48719NNc.A03(c48719NNcA0O) ? C48719NNc.A00(c48719NNcA0O).Ap2() : AbstractC22353AkE.A03(c48719NNcA0O.A00, EnumC41571rt.A0K));
                    }
                    PaymentMethodBubbleView paymentMethodBubbleView2 = lth.A0Q;
                    if (!TextUtils.isEmpty(str)) {
                        paymentMethodBubbleView2.A01.A08(C0C4.A04(str), CallerContext.A06(ImageDetailView.class));
                    }
                }
            }
        }
        C0M4 c0m42 = nPb2.A00;
        InterfaceC50564OYy interfaceC50564OYyA03 = CardFormParams.A03(nPb2.A02, (C46842MSk) c0m42.get());
        boolean z3 = false;
        if (interfaceC50564OYyA03.D9J(nPb2.A02)) {
            z3 = true;
            nPb2.A03.A1j(C0RG.A00, null, true);
        }
        if (interfaceC50564OYyA03.D9K(nPb2.A02)) {
            z3 = true;
            LTH lth2 = nPb2.A03;
            Integer num = C0RG.A0C;
            lth2.A1h(num);
            nPb2.A03.A1j(num, null, true);
        }
        if (!interfaceC50564OYyA03.D9I(nPb2.A02)) {
            if (z3) {
            }
            InterfaceC50564OYy interfaceC50564OYyA032 = CardFormParams.A03(nPb2.A02, (C46842MSk) c0m42.get());
            nPb2.A03.A1k(interfaceC50564OYyA032.BXH(nPb2.A02), C0RG.A01);
            nPb2.A03.A1k(interfaceC50564OYyA032.Bb4(nPb2.A02), C0RG.A0C);
            nPb2.A03.A1k(interfaceC50564OYyA032.BVc(nPb2.A02), C0RG.A0N);
            this.A0s.set(false);
        }
        LTH lth3 = nPb2.A03;
        Integer num2 = C0RG.A0N;
        lth3.A1h(num2);
        nPb2.A03.A1j(num2, null, true);
        nPb2.A03.A1Z();
        InterfaceC50564OYy interfaceC50564OYyA0322 = CardFormParams.A03(nPb2.A02, (C46842MSk) c0m42.get());
        nPb2.A03.A1k(interfaceC50564OYyA0322.BXH(nPb2.A02), C0RG.A01);
        nPb2.A03.A1k(interfaceC50564OYyA0322.Bb4(nPb2.A02), C0RG.A0C);
        nPb2.A03.A1k(interfaceC50564OYyA0322.BVc(nPb2.A02), C0RG.A0N);
        this.A0s.set(false);
    }
}
