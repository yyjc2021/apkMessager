package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.confirmation.ConfirmationCommonParams;
import com.facebook.payments.confirmation.ConfirmationData;
import com.facebook.payments.confirmation.ConfirmationViewParams;
import com.facebook.payments.confirmation.SimpleConfirmationData;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.ctabutton.SingleTextCtaButtonView;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LTD extends C62082rd implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "ConfirmationFragment";
    public RecyclerView A00;
    public FbUserSession A01;
    public LM6 A02;
    public ConfirmationData A03;
    public OUC A04;
    public InterfaceC50533OXg A05;
    public MPA A06;
    public C47796MoP A07;
    public MPB A08;
    public ImmutableList A09;
    public Context A0A;
    public C49700Nuk A0B;
    public NOr A0C;
    public final C0M4 A0D = AbstractC36439HSu.A0Q();
    public final C47795MoO A0E = new C47795MoO(this);
    public final AbstractC48678NGv A0F = new Lz9(this, 2);

    public static void A01(LTD ltd) {
        Activity activityA1Q = ltd.A1Q();
        if (activityA1Q != null) {
            if (((SimpleConfirmationData) ltd.A03).A00.A00 != null) {
                ltd.requireContext().sendBroadcast(((SimpleConfirmationData) ltd.A03).A00.A00);
            }
            InterfaceC50533OXg interfaceC50533OXg = ltd.A05;
            FbUserSession fbUserSession = ltd.A01;
            AnonymousClass066.A00(fbUserSession);
            interfaceC50533OXg.BPw(fbUserSession, ltd.A03);
            activityA1Q.setResult(-1);
            activityA1Q.finish();
        }
    }

    public static void A02(LTD ltd) {
        OUC ouc = ltd.A04;
        AnonymousClass066.A00(ltd.A01);
        ltd.A09 = ouc.Aft(ltd.A03);
        ltd.A00.A10.A06().A01();
        LM6 lm6 = ltd.A02;
        lm6.A04 = ltd.A09;
        lm6.A07();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.facebook.payments.confirmation.ConfirmationData, com.facebook.payments.confirmation.SimpleConfirmationData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        ConfirmationViewParams confirmationViewParams;
        this.A01 = AbstractC44815L6u.A0B(this);
        ContextThemeWrapper contextThemeWrapperA09 = AbstractC44815L6u.A09(this);
        this.A0A = contextThemeWrapperA09;
        this.A07 = (C47796MoP) C28231Dh.A01(contextThemeWrapperA09, 115466);
        this.A02 = (LM6) AbstractC272018e.A07(this.A0A, 115464);
        this.A0C = AbstractC44814L6t.A0W();
        this.A0B = (C49700Nuk) AbstractC272018e.A05(132244);
        ConfirmationCommonParams confirmationCommonParams = (ConfirmationCommonParams) requireArguments().getParcelable("confirmation_params");
        EnumC46578MGf enumC46578MGf = confirmationCommonParams.A02.A01;
        EnumC46578MGf enumC46578MGf2 = enumC46578MGf;
        ImmutableMap immutableMap = this.A07.A00;
        if (!immutableMap.containsKey(enumC46578MGf)) {
            enumC46578MGf2 = EnumC46578MGf.SIMPLE;
        }
        Object obj = immutableMap.get(enumC46578MGf2);
        Preconditions.checkNotNull(obj);
        this.A08 = (MPB) ((MVA) obj).A01.get();
        AbstractC48678NGv abstractC48678NGv = this.A0F;
        EnumC46578MGf enumC46578MGf3 = enumC46578MGf;
        ImmutableMap immutableMap2 = this.A07.A00;
        if (!immutableMap2.containsKey(enumC46578MGf)) {
            enumC46578MGf3 = EnumC46578MGf.SIMPLE;
        }
        Object obj2 = immutableMap2.get(enumC46578MGf3);
        Preconditions.checkNotNull(obj2);
        InterfaceC50533OXg interfaceC50533OXg = (InterfaceC50533OXg) ((MVA) obj2).A04.get();
        this.A05 = interfaceC50533OXg;
        interfaceC50533OXg.D2e(abstractC48678NGv);
        EnumC46578MGf enumC46578MGf4 = enumC46578MGf;
        ImmutableMap immutableMap3 = this.A07.A00;
        if (!immutableMap3.containsKey(enumC46578MGf)) {
            enumC46578MGf4 = EnumC46578MGf.SIMPLE;
        }
        Object obj3 = immutableMap3.get(enumC46578MGf4);
        Preconditions.checkNotNull(obj3);
        this.A04 = (OUC) ((MVA) obj3).A03.get();
        ImmutableMap immutableMap4 = this.A07.A00;
        if (!immutableMap4.containsKey(enumC46578MGf)) {
            enumC46578MGf = EnumC46578MGf.SIMPLE;
        }
        Object obj4 = immutableMap4.get(enumC46578MGf);
        Preconditions.checkNotNull(obj4);
        MPA mpa = (MPA) ((MVA) obj4).A00.get();
        this.A06 = mpa;
        mpa.A00 = this.A0E;
        ConfirmationData confirmationData = this.A03;
        ?? simpleConfirmationData = confirmationData;
        simpleConfirmationData = confirmationData;
        if (confirmationData == null && bundle != null) {
            ConfirmationData confirmationData2 = (ConfirmationData) bundle.getParcelable("confirmation_data");
            this.A03 = confirmationData2;
            simpleConfirmationData = confirmationData2;
        }
        if (simpleConfirmationData == 0) {
            simpleConfirmationData = new SimpleConfirmationData();
            simpleConfirmationData.A00 = confirmationCommonParams;
            simpleConfirmationData.A01 = RegularImmutableSet.A05;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A03 = simpleConfirmationData;
        }
        ConfirmationCommonParams confirmationCommonParams2 = ((SimpleConfirmationData) simpleConfirmationData).A00;
        PaymentItemType paymentItemType = confirmationCommonParams2.A02.A06;
        C24750yX.A0G(paymentItemType, 0);
        if (paymentItemType != PaymentItemType.A0G || (confirmationViewParams = confirmationCommonParams2.A02.A02) == null || confirmationViewParams.A00 == null) {
            return;
        }
        this.A04 = this.A0B;
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        if (((SimpleConfirmationData) this.A03).A00.A00 != null) {
            requireContext().sendBroadcast(((SimpleConfirmationData) this.A03).A00.A00);
        }
        InterfaceC50533OXg interfaceC50533OXg = this.A05;
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        interfaceC50533OXg.BPw(fbUserSession, this.A03);
        return false;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        MPA mpa;
        MGl mGl;
        if (i != 1 && i != 2 && i != 3) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        MPB mpb = this.A08;
        SimpleConfirmationData simpleConfirmationData = (SimpleConfirmationData) this.A03;
        if (i != 1) {
            if (i != 2) {
                if (i2 != -1) {
                    return;
                }
                mpa = (MPA) mpb.A00.get();
                mGl = MGl.BACKLOADED_CREATE_PIN;
            } else {
                if (i2 != -1) {
                    return;
                }
                mpa = (MPA) mpb.A00.get();
                mGl = MGl.SHARE_ON_FB;
            }
        } else {
            if (i2 != -1) {
                return;
            }
            mpa = (MPA) mpb.A00.get();
            mGl = MGl.ACTIVATE_SECURITY_PIN;
        }
        C47795MoO c47795MoO = mpa.A00;
        ImmutableSet immutableSet = simpleConfirmationData.A01;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.addAll(immutableSet);
        hashSetA0x.add(mGl);
        ImmutableSet immutableSetA08 = ImmutableSet.A08(hashSetA0x);
        ConfirmationCommonParams confirmationCommonParams = simpleConfirmationData.A00;
        SimpleConfirmationData simpleConfirmationData2 = new SimpleConfirmationData();
        simpleConfirmationData2.A01 = immutableSetA08;
        simpleConfirmationData2.A00 = confirmationCommonParams;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LTD ltd = c47795MoO.A00;
        ltd.A03 = simpleConfirmationData2;
        A02(ltd);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-536348157);
        EnumC46578MGf enumC46578MGf = ((SimpleConfirmationData) this.A03).A00.A02.A01;
        EnumC46578MGf enumC46578MGf2 = EnumC46578MGf.TETRA_SIMPLE;
        int i = C01932._name_removed__res_0x7f1e0141;
        if (enumC46578MGf == enumC46578MGf2) {
            i = C01932._name_removed__res_0x7f1e079a;
        }
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A0A), viewGroup, i);
        C0DX.A08(-1354892210, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelable("confirmation_data", this.A03);
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        ConfirmationViewParams confirmationViewParams;
        super.onViewCreated(view, bundle);
        this.A00 = (RecyclerView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b12c7);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.A0j();
        this.A00.A1G(linearLayoutManager);
        this.A00.A19(this.A02);
        ConfirmationCommonParams confirmationCommonParams = ((SimpleConfirmationData) this.A03).A00;
        PaymentItemType paymentItemType = confirmationCommonParams.A02.A06;
        C24750yX.A0G(paymentItemType, 0);
        if (paymentItemType == PaymentItemType.A0G && (confirmationViewParams = confirmationCommonParams.A02.A02) != null && confirmationViewParams.A00 != null) {
            Context contextA00 = AnonymousClass039.A00(getContext(), Activity.class);
            PaymentsTitleBarViewStub paymentsTitleBarViewStubA0R = AbstractC44815L6u.A0R(this);
            AnonymousClass066.A00(this.A01);
            paymentsTitleBarViewStubA0R.A01((ViewGroup) this.mView, MG6.A03, PaymentsTitleBarStyle.A05, new O12(contextA00, this, 3));
            AnonymousClass066.A00(this.A01);
            paymentsTitleBarViewStubA0R.A03.A00(PaymentsTitleBarTitleStyle.A03, AbstractC93744aC.A05(this).getString(2132020703), C01892.fb_ic_checkmark_circle_outline_16);
            InterfaceC50571OZg.A02(paymentsTitleBarViewStubA0R.A06, this, 2);
            SingleTextCtaButtonView singleTextCtaButtonView = (SingleTextCtaButtonView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1864);
            SingleTextCtaButtonView singleTextCtaButtonView2 = (SingleTextCtaButtonView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05aa);
            C58462jc c58462jcA0K = C18N.A0K(((SimpleConfirmationData) this.A03).A00.A02.A02.A00, 1189201836, 149701293);
            AnonymousClass066.A00(c58462jcA0K);
            C58462jc c58462jcA0K2 = C18N.A0K((C58462jc) c58462jcA0K.A1K(-447446250, 96187451).get(0), -612557761, 1675946283);
            C4GG it = (c58462jcA0K2 != null ? c58462jcA0K2.A1E() : ImmutableList.m410of()).iterator();
            while (it.hasNext()) {
                I8B i8b = (I8B) it.next();
                String strAXD = i8b.AXD();
                if (strAXD != null) {
                    if (strAXD.equals("PAY_CONFIRMATION_CONFIGURATION_DONE")) {
                        singleTextCtaButtonView2.A05(i8b.A0q());
                        singleTextCtaButtonView2.CwH();
                        singleTextCtaButtonView2.setVisibility(0);
                        ViewOnClickListenerC48815NbS.A01(singleTextCtaButtonView2, this, 26);
                    } else {
                        if (!strAXD.equals("PAY_CONFIRMATION_CONFIGURATION_VIEW_DETAILS")) {
                            throw AbstractC44814L6t.A0s(AbstractC36434HSp.A00(253), strAXD);
                        }
                        ConfirmationCommonParams confirmationCommonParams2 = ((SimpleConfirmationData) this.A03).A00;
                        singleTextCtaButtonView.A05(i8b.A0q());
                        Drawable drawable = singleTextCtaButtonView.getContext().getDrawable(C01903.payments_button_enabled_gray_background);
                        if (drawable != null) {
                            singleTextCtaButtonView.setBackground(drawable);
                        }
                        singleTextCtaButtonView.setVisibility(0);
                        ViewOnClickListenerC48816NbT.A00(singleTextCtaButtonView, this, confirmationCommonParams2, 29);
                    }
                }
            }
        } else if (((SimpleConfirmationData) this.A03).A00.A02.A01 != EnumC46578MGf.TETRA_SIMPLE) {
            Activity activityA1Q = A1Q();
            ConfirmationCommonParams confirmationCommonParams3 = ((SimpleConfirmationData) this.A03).A00;
            PaymentsTitleBarViewStub paymentsTitleBarViewStubA0R2 = AbstractC44815L6u.A0R(this);
            PaymentsDecoratorParams paymentsDecoratorParams = ((SimpleConfirmationData) this.A03).A00.A02.A04;
            AnonymousClass066.A00(this.A01);
            paymentsTitleBarViewStubA0R2.A01((ViewGroup) this.mView, MG6.A04, paymentsDecoratorParams.paymentsTitleBarStyle, new O12(activityA1Q, this, 2));
            AnonymousClass066.A00(this.A01);
            PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle = paymentsDecoratorParams.paymentsTitleBarTitleStyle;
            String string = confirmationCommonParams3.A02.A09;
            if (string == null) {
                string = AbstractC93744aC.A05(this).getString(2132030267);
            }
            int i = confirmationCommonParams3.A02.A00;
            int i2 = C01892.confirm_checkmark;
            if (i != -1) {
                i2 = i;
            }
            paymentsTitleBarViewStubA0R2.A03.A00(paymentsTitleBarTitleStyle, string, i2);
            InterfaceC50571OZg interfaceC50571OZg = paymentsTitleBarViewStubA0R2.A06;
            InterfaceC50571OZg.A02(interfaceC50571OZg, this, 1);
            TitleBarButtonSpec titleBarButtonSpec = TitleBarButtonSpec.A0Q;
            JUQ juq = new JUQ();
            juq.A03 = C01932._name_removed__res_0x7f1e061e;
            juq.A02 = C41962JsX.A00(getContext());
            InterfaceC50571OZg.A01(interfaceC50571OZg, juq);
            TextView textViewA0D = ECF.A0D(paymentsTitleBarViewStubA0R2.A01, R.id._name_removed__res_0x7f0b0f50);
            String string2 = paymentsDecoratorParams.paymentsTitleBarButtonText;
            if (Platform.stringIsNullOrEmpty(string2)) {
                string2 = AbstractC93744aC.A05(this).getString(2132020706);
            }
            textViewA0D.setText(string2);
            C43911wQ.A02(textViewA0D.getTypeface(), textViewA0D, C0RG.A00, C0RG.A01);
            textViewA0D.setTextSize(16.0f);
            textViewA0D.setPadding(0, 0, 0, 0);
        }
        LM6 lm6 = this.A02;
        lm6.A03 = this.A0F;
        lm6.A02 = ((SimpleConfirmationData) this.A03).A00;
        A02(this);
    }
}
