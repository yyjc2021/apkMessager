package com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.viewstate.ViewState;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinCodeRestoreFragment;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC069908w;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C06T;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18P;
import p000X.C1E6;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C26835CkK;
import p000X.C26836CkL;
import p000X.C272118f;
import p000X.C273518x;
import p000X.C27376Ctp;
import p000X.C27562Cxb;
import p000X.C27665Cza;
import p000X.C28023DIu;
import p000X.C28533DcN;
import p000X.C29302DqR;
import p000X.C29688Dwh;
import p000X.C29966E3h;
import p000X.C29970E3l;
import p000X.C3w;
import p000X.C4aJ;
import p000X.C57162hE;
import p000X.C93814aK;
import p000X.C93834aM;
import p000X.CL3;
import p000X.Cr3;
import p000X.Cw6;
import p000X.DDF;
import p000X.DGL;
import p000X.DJE;
import p000X.DMR;
import p000X.EnumC25896CIu;
import p000X.EnumC26000CMu;
import p000X.InterfaceC50462OTv;
import p000X.InterfaceC89604Fx;
import p000X.RunnableC28719Dfg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class HsmPinCodeRestoreFragment extends BaseFragment implements InterfaceC50462OTv {
    public C93814aK A00;
    public C26835CkK A01;
    public C27562Cxb A02;
    public DMR A03;
    public C27376Ctp A04;
    public Cw6 A05;
    public C93834aM A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public InputMethodManager A0B;
    public final C57162hE A0C = AbstractC22352AkD.A0Q();

    public static final void A07(HsmPinCodeRestoreFragment hsmPinCodeRestoreFragment) {
        View viewFindViewWithTag = hsmPinCodeRestoreFragment.A1c().findViewWithTag("HsmPinSetupComponent-pinInput");
        if (viewFindViewWithTag != null) {
            if (hsmPinCodeRestoreFragment.A1e().A08() && !viewFindViewWithTag.hasFocus()) {
                viewFindViewWithTag.post(new RunnableC28719Dfg(viewFindViewWithTag, hsmPinCodeRestoreFragment));
                return;
            }
            InputMethodManager inputMethodManager = hsmPinCodeRestoreFragment.A0B;
            if (inputMethodManager == null) {
                C24750yX.A0O("inputMethodManager");
                throw C0RU.createAndThrow();
            }
            inputMethodManager.showSoftInput(viewFindViewWithTag, 1);
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1A() {
        super.A1A();
        A07(this);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1J() {
        C93814aK c93814aK = this.A00;
        if (c93814aK == null) {
            C24750yX.A0O("viewOrientationLockHelper");
            throw C0RU.createAndThrow();
        }
        c93814aK.A05(-1);
        super.A1J();
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        Context contextA02 = AbstractC22354AkF.A02(this, 82214);
        FbUserSession fbUserSessionA1b = A1b();
        boolean zA1n = A1n();
        C27562Cxb c27562Cxb = new C27562Cxb();
        c27562Cxb.A00 = contextA02;
        c27562Cxb.A03 = fbUserSessionA1b;
        c27562Cxb.A0O = zA1n;
        c27562Cxb.A02 = CL3.A05;
        c27562Cxb.A0D = AbstractC22354AkF.A0M();
        c27562Cxb.A0C = C273518x.A00(32777);
        c27562Cxb.A0F = AbstractC29061Hl.A00(contextA02, fbUserSessionA1b, 163995);
        c27562Cxb.A0A = C273518x.A00(67682);
        AbstractC29061Hl.A02(fbUserSessionA1b, 82320);
        c27562Cxb.A07 = AbstractC93734aB.A0d();
        c27562Cxb.A08 = C273518x.A00(82196);
        c27562Cxb.A09 = C273518x.A00(67219);
        c27562Cxb.A0E = AbstractC29061Hl.A02(fbUserSessionA1b, 82162);
        c27562Cxb.A06 = AbstractC29061Hl.A02(fbUserSessionA1b, 82163);
        Integer num = C0RG.A0C;
        c27562Cxb.A0K = C29688Dwh.A00(num, c27562Cxb, 18);
        c27562Cxb.A0M = C29688Dwh.A00(num, c27562Cxb, 20);
        ViewState.NoError noError = ViewState.NoError.A00;
        c27562Cxb.A05 = AbstractC22352AkD.A0D(noError);
        c27562Cxb.A01 = AbstractC22352AkD.A0A();
        c27562Cxb.A04 = AbstractC22352AkD.A0D(0);
        c27562Cxb.A0L = AnonymousClass016.A01(C29688Dwh.A01(c27562Cxb, 19));
        c27562Cxb.A0B = C273518x.A00(82196);
        c27562Cxb.A0J = AnonymousClass016.A01(C29302DqR.A00);
        Cr3 cr3 = (Cr3) c27562Cxb.A0M.getValue();
        SettableFuture settableFutureA0f = C18N.A0f();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, "", "request_uuid");
        C06T.A00(c06tA0Q, "", "caller_family_device_id");
        try {
            Object objA0n = AbstractC93754aD.A0n(C27665Cza.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.graphql.EotrFetchPinResetEBEligibleDevicesQuery.BuilderForData");
            C28023DIu c28023DIu = (C28023DIu) objA0n;
            GraphQlQueryParamSet.A00(c06tA0Q, c28023DIu.A01, "data");
            InterfaceC89604Fx interfaceC89604FxACR = c28023DIu.ACR();
            FbUserSession fbUserSession = cr3.A00;
            FbInjector.A00();
            C1E6.A0E(new C28533DcN(settableFutureA0f, cr3, 8), AbstractC22360AkL.A0k(fbUserSession, interfaceC89604FxACR), C4aJ.A00);
            c27562Cxb.A0I = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = c27562Cxb;
            FbUserSession fbUserSessionA02 = BaseFragment.A02(this, 164179);
            Context contextRequireContext = requireContext();
            C27376Ctp c27376Ctp = new C27376Ctp();
            c27376Ctp.A02 = fbUserSessionA02;
            c27376Ctp.A01 = contextRequireContext;
            c27376Ctp.A08 = C273518x.A00(67219);
            c27376Ctp.A09 = C273518x.A00(67682);
            c27376Ctp.A0B = C273518x.A00(82196);
            c27376Ctp.A0A = AbstractC29061Hl.A00(contextRequireContext, fbUserSessionA02, 131277);
            c27376Ctp.A00 = 30L;
            c27376Ctp.A04 = AbstractC22352AkD.A0D(C17700kr.A00);
            c27376Ctp.A06 = AbstractC22352AkD.A0D(EnumC25896CIu.A02);
            c27376Ctp.A03 = AbstractC22352AkD.A0D(C3w.A00);
            c27376Ctp.A05 = AbstractC22352AkD.A0D(false);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A04 = c27376Ctp;
            this.A09 = AbstractC22361AkM.A1W(this);
            this.A05 = (Cw6) AbstractC272018e.A05(82213);
            C27562Cxb c27562CxbA1o = A1o();
            AbstractC22357AkI.A0G(c27562CxbA1o.A0A).A01(c27562CxbA1o.A05, noError);
            AbstractC22357AkI.A0G(c27562CxbA1o.A0A).A01(c27562CxbA1o.A04, 0);
            c27562CxbA1o.A0I = "";
            if (bundle != null) {
                String string = bundle.getString("currentScreenPin");
                if (string == null) {
                    throw AnonymousClass001.A0O();
                }
                c27562CxbA1o.A0I = string;
                c27562CxbA1o.A04.setValue(AbstractC22356AkH.A0h(bundle, "attemptsCount"));
                Object objA01 = AbstractC069908w.A01(bundle, ViewState.class, "viewState");
                if (objA01 != null) {
                    c27562CxbA1o.A05.setValue(objA01);
                }
            }
            DMR dmr = (DMR) C272118f.A01(82196);
            C24750yX.A0G(dmr, 0);
            this.A03 = dmr;
            A1o().A0G = new C26836CkL(this);
            this.A01 = new C26835CkK(this);
            this.A00 = AbstractC22359AkK.A0K().A00(requireContext());
            this.A0B = (InputMethodManager) AbstractC22356AkH.A0l(this, 131209);
            this.A06 = AbstractC22361AkM.A0X(this);
            this.A08 = A1a().getBoolean("is_from_evergreen_nux", false);
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }

    public final C27562Cxb A1o() {
        C27562Cxb c27562Cxb = this.A02;
        if (c27562Cxb != null) {
            return c27562Cxb;
        }
        AbstractC22352AkD.A11();
        throw C0RU.createAndThrow();
    }

    public void A1p() {
        A1i();
        A1Y(AnonymousClass001.A08("hsm_restore_success"));
    }

    public void A1q() {
        A1i();
        A1Y(AnonymousClass001.A08(EnumC26000CMu.A0Q.key));
    }

    public void A1r() {
        if (this instanceof EncryptedBackupsHsmPinCodeRestoreFragment) {
            DMR dmr = this.A03;
            if (dmr != null) {
                A1b();
                dmr.A08("RESTORE_BACKUP_SETTINGS_PIN_FLOW_CLICK_SKIP");
                DMR dmr2 = this.A03;
                if (dmr2 != null) {
                    A1b();
                    dmr2.A08("RESTORE_SKIP_CONFIRMATION_ALERT_SHOW");
                    A1h();
                    C23061AwO c23061AwOA0U = AbstractC22363AkO.A0U(this);
                    DDF.A04(c23061AwOA0U, this, 87, 2132022134);
                    DDF.A02(c23061AwOA0U, this, 88, 2132031742);
                    return;
                }
            }
            C24750yX.A0O("restoreFlowLogger");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        if (this instanceof EncryptedBackupsHsmPinCodeRestoreFragment) {
            if (this.mFragmentManager.A0T() > 0 || !A1n()) {
                return false;
            }
            A1r();
            return true;
        }
        if (this.A0A) {
            return false;
        }
        DMR dmr = this.A03;
        if (dmr == null) {
            C24750yX.A0O("restoreFlowLogger");
            throw C0RU.createAndThrow();
        }
        A1b();
        dmr.A08("PIN_CODE_RESTORE_BACK_CLICK");
        return false;
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -76623843);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        A1c().setImportantForAutofill(8);
        A1c().setAutofillHints("notApplicable");
        LithoView lithoViewA1c = A1c();
        C0DX.A08(-1189304635, iA05);
        return lithoViewA1c;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        C27562Cxb c27562CxbA1o = A1o();
        bundle.putString("currentScreenPin", c27562CxbA1o.A0I);
        bundle.putInt("attemptsCount", AnonymousClass001.A01(c27562CxbA1o.A04.getValue()));
        bundle.putParcelable("viewState", (Parcelable) c27562CxbA1o.A05.getValue());
        super.onSaveInstanceState(bundle);
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (A1n()) {
            C27562Cxb c27562CxbA1o = A1o();
            AbstractC22357AkI.A0V(c27562CxbA1o.A09).A0N(c27562CxbA1o.A03);
        }
        DGL.A00(this, A1o().A05, C29966E3h.A00(this, 7), 57);
        DGL.A00(this, A1o().A01, new C29970E3l(30, C18P.A0L(this), this), 57);
        DGL.A00(this, A1o().A04, C29966E3h.A00(this, 8), 57);
        DGL.A00(this, AbstractC22353AkE.A0I(A1o().A0L), C29966E3h.A00(this, 9), 57);
        DMR dmr = this.A03;
        if (dmr == null) {
            C24750yX.A0O("restoreFlowLogger");
            throw C0RU.createAndThrow();
        }
        dmr.A08("PIN_CODE_RESTORE_SCREEN");
        A1c().A03 = new DJE(this, A1e().A08() ? 0 : 1);
    }
}
