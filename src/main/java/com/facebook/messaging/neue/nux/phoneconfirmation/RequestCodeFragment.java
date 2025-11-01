package com.facebook.messaging.neue.nux.phoneconfirmation;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.navigation.NavigationLogs;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.annotations.INeueNuxMilestoneFragment;
import com.facebook.messaging.phoneconfirmation.protocol.RequestConfirmationCodeParams;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C106444zJ;
import p000X.C18O;
import p000X.C1DM;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28231Dh;
import p000X.C40461pg;
import p000X.C47742MnR;
import p000X.C47743MnS;
import p000X.C47771Mnv;
import p000X.C48100Mth;
import p000X.C48395N2m;
import p000X.C48c;
import p000X.C49609NrO;
import p000X.C49611NrQ;
import p000X.C49627Nrn;
import p000X.C4MP;
import p000X.ECF;
import p000X.ECI;
import p000X.ECJ;
import p000X.GD0;
import p000X.MW0;
import p000X.MXK;
import p000X.N2y;
import p000X.NFA;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class RequestCodeFragment extends NuxFragment implements INeueNuxMilestoneFragment {
    public FbUserSession A00;
    public LithoView A01;
    public MW0 A02;
    public C48100Mth A03;
    public RequestConfirmationCodeParams A04;
    public String A05;
    public String A06;
    public InputMethodManager A07;
    public final C0M4 A08 = ECF.A0V(this, 132388);
    public final C0M4 A09 = C271818c.A00(98808);
    public final C0M4 A0C = C271918d.A00(132464);
    public final C47743MnS A0B = new C47743MnS();
    public final C47742MnR A0A = new C47742MnR();

    public static void A01(RequestCodeFragment requestCodeFragment, RequestConfirmationCodeParams requestConfirmationCodeParams) {
        C48395N2m c48395N2m = (C48395N2m) requestCodeFragment.A09.get();
        AnonymousClass066.A00(requestCodeFragment.A00);
        String str = requestConfirmationCodeParams.A03;
        String str2 = requestConfirmationCodeParams.A04;
        C48c c48cEdit = C273418w.A0B(c48395N2m.A00).edit();
        c48cEdit.CkF(C1DM.A7m, str);
        c48cEdit.CkF(C1DM.A7l, str2);
        c48cEdit.commit();
    }

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public NavigationLogs A1a() {
        this.A08.get();
        NavigationLogs navigationLogsA1a = super.A1a();
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.putAll(navigationLogsA1a.A00);
        NavigationLogs navigationLogs = new NavigationLogs();
        navigationLogs.A00 = builderA0O.build();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return navigationLogs;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        this.A00 = ECJ.A09(this);
        super.onAttach(context);
        this.A07 = (InputMethodManager) C28231Dh.A01(context, 131209);
        this.A03 = (C48100Mth) AbstractC272018e.A07(context, 115519);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(674);
        FbUserSession fbUserSession = this.A00;
        C47771Mnv c47771Mnv = new C47771Mnv(this);
        AbstractC272018e.A0F(c4mp);
        try {
            MW0 mw0 = new MW0();
            mw0.A0B = (NFA) C272118f.A01(132356);
            mw0.A06 = C271818c.A00(98449);
            mw0.A0A = (C106444zJ) AbstractC272018e.A05(49228);
            mw0.A04 = AbstractC93744aC.A0F();
            mw0.A03 = AbstractC93744aC.A0H();
            mw0.A02 = fbUserSession;
            mw0.A00 = context;
            mw0.A07 = (MXK) AbstractC272018e.A07(context, 132388);
            mw0.A05 = C271918d.A00(101283);
            mw0.A09 = (GD0) AbstractC272018e.A07(context, 100969);
            mw0.A01 = this;
            mw0.A08 = c47771Mnv;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A02 = mw0;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(595233479);
        this.A01 = ECI.A0J(this);
        Activity activityA1Q = A1Q();
        this.A06 = activityA1Q == null ? null : activityA1Q.getIntent().getStringExtra("source_param");
        this.A05 = activityA1Q != null ? activityA1Q.getIntent().getStringExtra("qp_id_param") : null;
        LithoView lithoView = this.A01;
        C0DX.A08(1916061046, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1766374803);
        super.onPause();
        View view = this.mView;
        if (view != null && view.getWindowToken() != null) {
            InputMethodManager inputMethodManager = this.A07;
            AnonymousClass066.A00(inputMethodManager);
            AbstractC22359AkK.A1A(this.mView, inputMethodManager);
        }
        C0DX.A08(-1616674408, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("phone_number_field_arg", this.A0B.A00);
        bundle.putString("iso_country_code", this.A0A.A00);
        bundle.putParcelable("request_code_params", this.A04);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            C47743MnS c47743MnS = this.A0B;
            String string = bundle.getString("phone_number_field_arg");
            if (string != null) {
                c47743MnS.A00 = string;
            }
            C47742MnR c47742MnR = this.A0A;
            String string2 = bundle.getString("iso_country_code");
            if (string2 != null) {
                c47742MnR.A00 = string2;
            }
            this.A04 = (RequestConfirmationCodeParams) bundle.getParcelable("request_code_params");
        }
        C47743MnS c47743MnS2 = this.A0B;
        if (AbstractC29281Ij.A0A(c47743MnS2.A00) && "messenger_android_pna_device_prefill".equals(this.A06)) {
            String strA02 = ((N2y) this.A0C.get()).A02();
            if (strA02 == null) {
                strA02 = "";
            }
            c47743MnS2.A00 = strA02;
        }
        MW0 mw0 = this.A02;
        GD0 gd0 = mw0.A09;
        Fragment fragment = mw0.A01;
        gd0.A01(fragment.getContext(), fragment, mw0.A02, new C49611NrQ(mw0, 1), 2132029719);
        C48100Mth c48100Mth = this.A03;
        AnonymousClass066.A00(c48100Mth);
        c48100Mth.A03 = new C49609NrO(this);
        ((C40461pg) C272118f.A01(16690)).A01(this, new C49627Nrn(this, 2));
    }
}
