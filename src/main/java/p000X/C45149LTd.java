package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerRunTimeData;
import com.facebook.payments.picker.model.PickerRunTimeData;
import com.facebook.payments.picker.model.PickerScreenAnalyticsParams;
import com.facebook.payments.picker.model.PickerScreenCommonConfig;
import com.facebook.payments.picker.model.PickerScreenConfig;
import com.facebook.payments.picker.model.PickerScreenStyle;
import com.facebook.payments.picker.model.SimplePickerRunTimeData;
import com.facebook.payments.shipping.addresspicker.ShippingAddressPickerRunTimeData;
import com.facebook.payments.shipping.optionpicker.ShippingOptionPickerRunTimeData;
import com.facebook.widget.loadingindicator.LoadingIndicatorView;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.LTd */
/* loaded from: classes9.dex */
public final class C45149LTd extends C4ON implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "PickerScreenFragment";
    public Context A00;
    public FbUserSession A01;
    public NMB A02;
    public LJH A03;
    public InterfaceC50536OXk A04;
    public InterfaceC50519OWn A05;
    public OUS A06;
    public OUT A07;
    public AbstractC46957MYb A08;
    public MPH A09;
    public PickerRunTimeData A0A;
    public PickerScreenConfig A0B;
    public ListView A0D;
    public NOF A0E;
    public NOr A0F;
    public MZG A0G;
    public C48111Mtv A0H;
    public final C0M4 A0I = C271918d.A00(68409);
    public final C0M4 A0N = AbstractC44814L6t.A0H();
    public boolean A0C = false;
    public final C47818Mol A0K = new C47818Mol(this);
    public final OUQ A0J = new C49744Nwg(this);
    public final AbsListView.OnScrollListener A0M = new C48843Nbu(this, 2);
    public final AbstractC48678NGv A0L = new Lz9(this, 5);

    public static StringBuilder A02(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append("Style ");
        sb.append(obj);
        return sb;
    }

    public static void A03(C45149LTd c45149LTd) {
        OUS ous = c45149LTd.A06;
        AnonymousClass066.A00(c45149LTd.A01);
        PickerRunTimeData pickerRunTimeData = c45149LTd.A0A;
        OUT out = c45149LTd.A07;
        AnonymousClass066.A00(c45149LTd.A01);
        ImmutableList immutableListBBM = ous.BBM(pickerRunTimeData, out.B3Z(c45149LTd.A0A));
        c45149LTd.A03.setNotifyOnChange(false);
        c45149LTd.A03.clear();
        c45149LTd.A03.addAll(immutableListBBM);
        AbstractC17590kg.A00(c45149LTd.A03, 1182271177);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C0XY
    public void A06(View view, int i) {
        if (view instanceof InterfaceC50844OfG) {
            ((InterfaceC50844OfG) view).Buc();
        }
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        Intent intentBAy = this.A0A.BAy();
        Activity activityA07 = AbstractC44812L6r.A07(getContext());
        if (activityA07 != null) {
            if (intentBAy != null) {
                AbstractC21730s9.A00(activityA07, intentBAy, -1);
            } else {
                activityA07.setResult(0);
            }
        }
        PickerScreenConfig pickerScreenConfig = ((SimplePickerRunTimeData) this.A0A).A01;
        NMB nmb = this.A02;
        PickerScreenAnalyticsParams pickerScreenAnalyticsParams = pickerScreenConfig.B5Y().analyticsParams;
        nmb.A04(pickerScreenAnalyticsParams.paymentsFlowStep, pickerScreenAnalyticsParams.paymentsLoggingSessionData, "payflows_back_click");
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i != 1 && i != 2 && i != 3 && i != 4 && i != 101 && i != 102 && i != 201 && i != 501 && i != 502) {
            switch (i) {
            }
            return;
        }
        InterfaceC50519OWn interfaceC50519OWn = this.A05;
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        interfaceC50519OWn.Bo0(intent, fbUserSession, this.A0A, i, i2);
    }

    @Override // p000X.C4ON, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        PickerRunTimeData paymentMethodsPickerRunTimeData;
        int iA02 = C0DX.A02(-1673766538);
        super.onCreate(bundle);
        this.A01 = AbstractC44815L6u.A0B(this);
        this.A00 = AbstractC44815L6u.A09(this);
        this.A02 = AbstractC44814L6t.A0X();
        this.A03 = (LJH) AbstractC272018e.A07(this.A00, 132229);
        this.A09 = (MPH) C28231Dh.A01(this.A00, 132207);
        this.A0E = AbstractC44814L6t.A0V();
        this.A0H = (C48111Mtv) AbstractC272018e.A05(132201);
        this.A0F = AbstractC44814L6t.A0W();
        PickerScreenConfig pickerScreenConfig = (PickerScreenConfig) requireArguments().getParcelable("extra_picker_screen_config");
        this.A0B = pickerScreenConfig;
        PickerScreenStyle pickerScreenStyle = pickerScreenConfig.B5Y().pickerScreenStyle;
        ImmutableMap immutableMap = this.A09.A00;
        if (!immutableMap.containsKey(pickerScreenStyle)) {
            throw AnonymousClass001.A0M(" have not defined association", A02(pickerScreenStyle));
        }
        AbstractC46957MYb abstractC46957MYb = (AbstractC46957MYb) ((AbstractC48176MvM) immutableMap.get(pickerScreenStyle)).A00.get();
        this.A08 = abstractC46957MYb;
        abstractC46957MYb.A00 = this.A0K;
        ImmutableMap immutableMap2 = this.A09.A00;
        if (!immutableMap2.containsKey(pickerScreenStyle)) {
            throw AnonymousClass001.A0M(" have not defined association", A02(pickerScreenStyle));
        }
        this.A04 = (InterfaceC50536OXk) ((AbstractC48176MvM) immutableMap2.get(pickerScreenStyle)).A01.get();
        ImmutableMap immutableMap3 = this.A09.A00;
        if (!immutableMap3.containsKey(pickerScreenStyle)) {
            throw AnonymousClass001.A0M(" have not defined association", A02(pickerScreenStyle));
        }
        this.A06 = (OUS) ((AbstractC48176MvM) immutableMap3.get(pickerScreenStyle)).A04.get();
        ImmutableMap immutableMap4 = this.A09.A00;
        if (!immutableMap4.containsKey(pickerScreenStyle)) {
            throw AnonymousClass001.A0M(" have not defined association", A02(pickerScreenStyle));
        }
        this.A07 = (OUT) ((AbstractC48176MvM) immutableMap4.get(pickerScreenStyle)).A05.get();
        LJH ljh = this.A03;
        ImmutableMap immutableMap5 = this.A09.A00;
        if (!immutableMap5.containsKey(pickerScreenStyle)) {
            throw AnonymousClass001.A0M(" have not defined association", A02(pickerScreenStyle));
        }
        OUR our = (OUR) ((AbstractC48176MvM) immutableMap5.get(pickerScreenStyle)).A03.get();
        ljh.A02 = this.A0L;
        ljh.A01 = our;
        ImmutableMap immutableMap6 = this.A09.A00;
        if (!immutableMap6.containsKey(pickerScreenStyle)) {
            throw AnonymousClass001.A0M(" have not defined association", A02(pickerScreenStyle));
        }
        this.A05 = (InterfaceC50519OWn) ((AbstractC48176MvM) immutableMap6.get(pickerScreenStyle)).A02.get();
        PickerScreenConfig pickerScreenConfig2 = this.A0B;
        AnonymousClass066.A00(pickerScreenConfig2.B5Y().analyticsParams);
        NMB nmb = this.A02;
        PickerScreenCommonConfig pickerScreenCommonConfigB5Y = pickerScreenConfig2.B5Y();
        PickerScreenAnalyticsParams pickerScreenAnalyticsParams = pickerScreenCommonConfigB5Y.analyticsParams;
        nmb.A03(bundle, pickerScreenAnalyticsParams.paymentsFlowStep, pickerScreenAnalyticsParams.paymentsLoggingSessionData, pickerScreenCommonConfigB5Y.paymentItemType);
        LinkedHashMap linkedHashMapA04 = AbstractC104534v3.A04(AbstractC47315Mg3.A00(pickerScreenConfig2.B5Y().analyticsParams.paymentsLoggingSessionData));
        if (pickerScreenConfig2.B5Y().analyticsParams.paymentsFlowStep == PaymentsFlowStep.A2B && bundle == null) {
            C95914eP.A07().A00().Beu("client_load_recurringpayments_init", linkedHashMapA04);
        }
        PickerRunTimeData pickerRunTimeData = this.A0A;
        if (pickerRunTimeData == null && bundle != null) {
            pickerRunTimeData = (PickerRunTimeData) bundle.getParcelable("picker_run_time_data");
            this.A0A = pickerRunTimeData;
        }
        if (pickerRunTimeData == null) {
            AbstractC46957MYb abstractC46957MYb2 = this.A08;
            PickerScreenConfig pickerScreenConfig3 = this.A0B;
            if (abstractC46957MYb2 instanceof LyL) {
                paymentMethodsPickerRunTimeData = new ShippingOptionPickerRunTimeData(pickerScreenConfig3);
            } else if (abstractC46957MYb2 instanceof LyK) {
                paymentMethodsPickerRunTimeData = new ShippingAddressPickerRunTimeData(pickerScreenConfig3);
            } else {
                if (abstractC46957MYb2 instanceof LyJ) {
                    throw AnonymousClass001.A0p();
                }
                paymentMethodsPickerRunTimeData = new PaymentMethodsPickerRunTimeData(pickerScreenConfig3);
            }
            this.A0A = paymentMethodsPickerRunTimeData;
        }
        C0DX.A08(526856722, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-86966162);
        boolean zA01 = NOr.A01();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(this.A00);
        int i = C01932._name_removed__res_0x7f1e0241;
        if (zA01) {
            i = C01932._name_removed__res_0x7f1e028f;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        PaymentsDecoratorParams paymentsDecoratorParams = ((SimplePickerRunTimeData) this.A0A).A01.B5Y().styleParams.paymentsDecoratorParams;
        Optional optional = paymentsDecoratorParams.A00;
        if (!paymentsDecoratorParams.isFullScreenModal && optional.isPresent()) {
            viewInflate.setMinimumHeight(AnonymousClass001.A01(optional.get()));
        }
        C0DX.A08(1269127761, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-861348054);
        C48111Mtv c48111Mtv = this.A0H;
        if (c48111Mtv != null) {
            c48111Mtv.A00.clear();
        }
        super.onDestroy();
        InterfaceC50536OXk interfaceC50536OXk = this.A04;
        if (interfaceC50536OXk != null) {
            interfaceC50536OXk.AE5();
        }
        C0DX.A08(-1016908613, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelable("picker_run_time_data", this.A0A);
    }

    @Override // p000X.C0XY, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        View viewFindViewById;
        C0XY.A01(this);
        Context contextA00 = AnonymousClass039.A00(getContext(), Activity.class);
        if (this.A0B.B5Y().A02) {
            View view2 = this.mView;
            LegacyNavigationBar legacyNavigationBar = (LegacyNavigationBar) (view2 == null ? null : view2.findViewById(R.id._name_removed__res_0x7f0b171c));
            if (legacyNavigationBar != null) {
                legacyNavigationBar.setVisibility(0);
                legacyNavigationBar.D5Z(((SimplePickerRunTimeData) this.A0A).A01.B5Y().title);
                legacyNavigationBar.A0G();
                Typeface typeface = Typeface.DEFAULT_BOLD;
                TextView textView = legacyNavigationBar.A0G;
                textView.setTypeface(typeface);
                legacyNavigationBar.A0H();
                AbstractC44814L6t.A0z(getContext(), textView);
                legacyNavigationBar.CwY(new ViewOnClickListenerC48816NbT(this, this, 33));
            }
        } else {
            PaymentsTitleBarViewStub paymentsTitleBarViewStubA0R = AbstractC44815L6u.A0R(this);
            paymentsTitleBarViewStubA0R.setVisibility(0);
            PaymentsDecoratorParams paymentsDecoratorParams = ((SimplePickerRunTimeData) this.A0A).A01.B5Y().styleParams.paymentsDecoratorParams;
            AnonymousClass066.A00(this.A01);
            AbstractC44814L6t.A18((ViewGroup) this.mView, paymentsDecoratorParams, paymentsTitleBarViewStubA0R, new O12(contextA00, this, 5));
            AnonymousClass066.A00(this.A01);
            paymentsTitleBarViewStubA0R.A03.A00(paymentsDecoratorParams.paymentsTitleBarTitleStyle, ((SimplePickerRunTimeData) this.A0A).A01.B5Y().title, 0);
        }
        View view3 = this.mView;
        TextView textView2 = (TextView) (view3 == null ? null : view3.findViewById(R.id._name_removed__res_0x7f0b068a));
        if (textView2 != null) {
            C0M4 c0m4 = this.A0I;
            if (C18N.A1X(AbstractC36439HSu.A0X(c0m4), 36312651413067142L)) {
                String strBGV = ((MobileConfigUnsafeContext) AbstractC36439HSu.A0X(c0m4)).BGV(C1DO.A0A, "", 1189797105973789261L);
                if (AbstractC44810L6p.A01(strBGV) == 0) {
                    strBGV = AbstractC93744aC.A05(this).getString(2132029994);
                }
                textView2.setText(strBGV);
                textView2.setVisibility(0);
            }
        }
        View view4 = this.mView;
        if (view4 != null && (viewFindViewById = view4.findViewById(R.id._name_removed__res_0x7f0b10d0)) != null) {
            if (C18N.A1X(AbstractC36439HSu.A0X(this.A0I), 36312651413067142L)) {
                viewFindViewById.setVisibility(0);
                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this.A00);
                C25279Btg c25279Btg = new C25279Btg();
                LrC lrC = new LrC(c25279Btg, c41681s6A0L, 0, 0);
                lrC.A01 = c25279Btg;
                lrC.A00 = c41681s6A0L;
                lrC.A0D();
                ((LithoView) viewFindViewById).A10(lrC.A01);
            } else {
                viewFindViewById.setVisibility(8);
            }
        }
        ListView listView = (ListView) AbstractC22352AkD.A07(this, android.R.id.list);
        this.A0D = listView;
        listView.setAdapter((ListAdapter) this.A03);
        this.A0D.setOnScrollListener(this.A0M);
        LoadingIndicatorView loadingIndicatorView = (LoadingIndicatorView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0cc9);
        ListView listView2 = this.A0D;
        MZG mzg = new MZG();
        mzg.A01 = loadingIndicatorView;
        mzg.A00 = listView2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0G = mzg;
        InterfaceC50536OXk interfaceC50536OXk = this.A04;
        interfaceC50536OXk.D2f(mzg);
        this.A05.ABg(mzg, this.A0L);
        PickerRunTimeData pickerRunTimeData = this.A0A;
        if (pickerRunTimeData.BWN()) {
            this.A0C = AnonymousClass001.A1T(bundle);
            interfaceC50536OXk.DC6(this.A0J, pickerRunTimeData);
        } else {
            A03(this);
        }
        AbstractC165617oR.A11(requireView(), AbstractC44815L6u.A0Q(this, this.A0N).A0A());
        View view5 = this.mView;
        LegacyNavigationBar legacyNavigationBar2 = (LegacyNavigationBar) (view5 == null ? null : view5.findViewById(R.id._name_removed__res_0x7f0b171c));
        if (legacyNavigationBar2 != null) {
            legacyNavigationBar2.A06 = true;
        }
    }
}
