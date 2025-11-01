package com.facebook.payments.p2p.phases;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.util.TriState;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC46870MTu;
import p000X.AbstractC48732NOf;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36868Hed;
import p000X.C37200HkI;
import p000X.C37759Hwz;
import p000X.C37893Hzj;
import p000X.C42691KHj;
import p000X.C45184LWe;
import p000X.C46344Lxa;
import p000X.C46841MSj;
import p000X.C47813Mog;
import p000X.C48053Msn;
import p000X.C48698NLi;
import p000X.C4LW;
import p000X.C58462jc;
import p000X.C62082rd;
import p000X.InterfaceC50571OZg;
import p000X.InterfaceC876245z;
import p000X.LAp;
import p000X.LBG;
import p000X.LTC;
import p000X.LWn;
import p000X.MG6;
import p000X.MGg;
import p000X.N6D;
import p000X.NCQ;
import p000X.NLC;
import p000X.NOF;
import p000X.NQ3;
import p000X.O11;
import p000X.OUK;
import p000X.OUL;
import p000X.OUM;
import p000X.OX6;
import p000X.OY8;
import p000X.ViewOnClickListenerC48815NbS;

/* loaded from: classes9.dex */
public class PaymentPhaseActivity extends FbFragmentActivity implements OUK {
    public int A00;
    public View A01;
    public View A02;
    public View A03;
    public ProgressBar A04;
    public FbUserSession A05;
    public C48698NLi A06;
    public NLC A07;
    public OUM A08;
    public PaymentsTitleBarViewStub A09;
    public NOF A0A;
    public NCQ A0B;
    public C47813Mog A0C;
    public OUL A0D;

    /* JADX WARN: Removed duplicated region for block: B:100:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A1A(PaymentPhaseActivity paymentPhaseActivity) {
        String strA0t;
        int iOrdinal;
        PaymentPhaseWrapper paymentPhaseWrapper;
        boolean z;
        C58462jc c58462jc;
        int i;
        C58462jc c58462jc2;
        if (paymentPhaseActivity.A09 == null) {
            PaymentsTitleBarViewStub paymentsTitleBarViewStub = (PaymentsTitleBarViewStub) paymentPhaseActivity.A2e(R.id._name_removed__res_0x7f0b171f);
            paymentPhaseActivity.A09 = paymentsTitleBarViewStub;
            AnonymousClass066.A00(paymentPhaseActivity.A05);
            paymentsTitleBarViewStub.A01((ViewGroup) paymentPhaseActivity.A2e(R.id._name_removed__res_0x7f0b0d2c), MG6.A02, PaymentsTitleBarStyle.A03, new O11(paymentPhaseActivity, 4));
        }
        C58462jc c58462jcA02 = paymentPhaseActivity.A06.A02();
        if (c58462jcA02 != null) {
            strA0t = c58462jcA02.A0t(478775356);
            if (strA0t != null) {
                PaymentsTitleBarViewStub paymentsTitleBarViewStub2 = paymentPhaseActivity.A09;
                if (paymentsTitleBarViewStub2.A06 instanceof OX6) {
                    AnonymousClass066.A00(paymentPhaseActivity.A05);
                    paymentsTitleBarViewStub2.A02(PaymentsTitleBarStyle.A03, strA0t);
                    ((OX6) paymentPhaseActivity.A09.A06).DAi();
                }
            }
            PaymentsTitleBarViewStub paymentsTitleBarViewStub3 = paymentPhaseActivity.A09;
            AnonymousClass066.A00(paymentPhaseActivity.A05);
            iOrdinal = (paymentPhaseActivity.A06.A00 != 0 ? MG6.A03 : MG6.A02).ordinal();
            InterfaceC50571OZg interfaceC50571OZg = paymentsTitleBarViewStub3.A06;
            if (iOrdinal != 1) {
                interfaceC50571OZg.D5d(ViewOnClickListenerC48815NbS.A00(paymentsTitleBarViewStub3, 45));
            } else if (interfaceC50571OZg instanceof C42691KHj) {
                interfaceC50571OZg.Czd(true);
                paymentsTitleBarViewStub3.A06.D1u(paymentsTitleBarViewStub3.A05);
            } else {
                interfaceC50571OZg.CwY(ViewOnClickListenerC48815NbS.A00(paymentsTitleBarViewStub3, 46));
            }
            paymentPhaseWrapper = paymentPhaseActivity.A06.A02;
            if (paymentPhaseWrapper != null || (c58462jc2 = paymentPhaseWrapper.A00) == null) {
                z = false;
            } else {
                z = true;
                if (!c58462jc2.getBooleanValue(739124527)) {
                }
            }
            ProgressBar progressBar = paymentPhaseActivity.A04;
            if (z) {
                progressBar.setVisibility(8);
            } else {
                progressBar.setVisibility(0);
                C37200HkI c37200HkI = new C37200HkI();
                PaymentPhaseWrapper paymentPhaseWrapper2 = paymentPhaseActivity.A06.A02;
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(paymentPhaseActivity.A04, c37200HkI, (int) (((paymentPhaseActivity.A06.A00 + 1.0f) / ((paymentPhaseWrapper2 == null || (c58462jc = paymentPhaseWrapper2.A00) == null) ? 1 : AbstractC44812L6r.A0t(c58462jc).size())) * 100.0f));
                objectAnimatorOfInt.setDuration(paymentPhaseActivity.A00);
                C0ID.A00(objectAnimatorOfInt);
            }
            if ((paymentPhaseActivity.BH4().A0T() < 1 ? paymentPhaseActivity.BH4().A0X(R.id._name_removed__res_0x7f0b08f6) : null) instanceof LTC) {
                i = 1;
            } else {
                i = -1;
                if ((paymentPhaseActivity.BH4().A0T() >= 1 ? paymentPhaseActivity.BH4().A0X(R.id._name_removed__res_0x7f0b08f6) : null) instanceof C37759Hwz) {
                }
            }
            paymentPhaseActivity.setRequestedOrientation(i);
        }
        strA0t = null;
        PaymentsTitleBarViewStub paymentsTitleBarViewStub4 = paymentPhaseActivity.A09;
        InterfaceC50571OZg interfaceC50571OZg2 = paymentsTitleBarViewStub4.A06;
        if (interfaceC50571OZg2 instanceof OX6) {
            ((OX6) interfaceC50571OZg2).BSb();
        } else if (strA0t != null) {
            AnonymousClass066.A00(paymentPhaseActivity.A05);
            paymentsTitleBarViewStub4.A03.A00(PaymentsTitleBarTitleStyle.A04, strA0t, 0);
        }
        PaymentsTitleBarViewStub paymentsTitleBarViewStub32 = paymentPhaseActivity.A09;
        AnonymousClass066.A00(paymentPhaseActivity.A05);
        iOrdinal = (paymentPhaseActivity.A06.A00 != 0 ? MG6.A03 : MG6.A02).ordinal();
        InterfaceC50571OZg interfaceC50571OZg3 = paymentsTitleBarViewStub32.A06;
        if (iOrdinal != 1) {
        }
        paymentPhaseWrapper = paymentPhaseActivity.A06.A02;
        if (paymentPhaseWrapper != null) {
            z = false;
        }
        ProgressBar progressBar2 = paymentPhaseActivity.A04;
        if (z) {
        }
        if ((paymentPhaseActivity.BH4().A0T() < 1 ? paymentPhaseActivity.BH4().A0X(R.id._name_removed__res_0x7f0b08f6) : null) instanceof LTC) {
        }
        paymentPhaseActivity.setRequestedOrientation(i);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof C62082rd) {
            OUL oul = this.A0D;
            FbUserSession fbUserSession = this.A05;
            AnonymousClass066.A00(fbUserSession);
            oul.ABn(fbUserSession, (C62082rd) fragment, this.A06);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0133 A[LOOP:0: B:94:0x012d->B:96:0x0133, LOOP_END] */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        String string;
        Iterator<String> it;
        super.A31(bundle);
        FbUserSession fbUserSessionA0Z = AbstractC36438HSt.A0Z(this);
        this.A05 = fbUserSessionA0Z;
        NCQ ncq = this.A0B;
        Intent intent = getIntent();
        if (intent.hasExtra("participant_ids")) {
            String strA00 = AbstractC93724aA.A00(13);
            if (intent.hasExtra(strA00) && intent.hasExtra("payment_flow_type") && intent.hasExtra("p2p_flow_style") && intent.hasExtra("entry_point") && intent.hasExtra("item_title") && intent.hasExtra("thread_key") && intent.hasExtra("enabled_action") && intent.hasExtra("theme_id") && intent.hasExtra("open_theme_picker") && intent.hasExtra("payment_phase_style") && intent.hasExtra("is_first_phase_key") && intent.hasExtra("origin_key")) {
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("participant_ids");
                CurrencyAmount currencyAmount = (CurrencyAmount) intent.getParcelableExtra(strA00);
                String stringExtra = intent.getStringExtra("item_title");
                ImmutableList immutableListA00 = NCQ.A00(fbUserSessionA0Z, ncq, stringArrayListExtra);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                ImmutableList.m410of();
                C2N6.A07(currencyAmount, "amount");
                HashSet hashSetA0e = AbstractC93764aE.A0e("amount", hashSetA0x, hashSetA0x);
                C2N6.A07(immutableListA00, "targetUsers");
                P2pPaymentData p2pPaymentData = new P2pPaymentData(null, currencyAmount, null, null, null, null, immutableListA00, null, null, null, null, stringExtra, null, null, null, hashSetA0e);
                LBG lbg = (LBG) intent.getSerializableExtra("payment_flow_type");
                MGg mGg = (MGg) intent.getSerializableExtra("p2p_flow_style");
                String stringExtra2 = intent.getStringExtra("entry_point");
                ThreadKey threadKeyA0N = (ThreadKey) intent.getSerializableExtra("thread_key");
                ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("enabled_action");
                String stringExtra3 = intent.getStringExtra("theme_id");
                boolean booleanExtra = intent.getBooleanExtra("open_theme_picker", false);
                ImmutableList immutableListA002 = NCQ.A00(fbUserSessionA0Z, ncq, stringArrayListExtra);
                String str = ((User) AbstractC272018e.A07(ncq.A00, 69404)).A17;
                if (immutableListA002.size() != 1) {
                    if (threadKeyA0N != null) {
                        string = "";
                    } else {
                        string = Long.toString((!threadKeyA0N.A1L() || threadKeyA0N.A1P()) ? threadKeyA0N.A04 : threadKeyA0N.A02);
                    }
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    it = stringArrayListExtra2.iterator();
                    while (it.hasNext()) {
                        builderA0x.add((Object) GraphQLStringDefUtil.A00().AVe("GraphQLPeerToPeerPaymentAction", AnonymousClass001.A0h(it)));
                    }
                    ImmutableList immutableListBuild = builderA0x.build();
                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                    String str2 = currencyAmount.A00;
                    C2N6.A07(str2, "currencyCode");
                    C2N6.A07(lbg, "loggingModule");
                    C2N6.A07(mGg, "p2pFlowStyle");
                    C2N6.A07(string, "loggingObjectId");
                    C2N6.A07(immutableListBuild, "enabledActions");
                    HashSet hashSetA0e2 = AbstractC93764aE.A0e("enabledActions", hashSetA0x2, hashSetA0x2);
                    TriState triStateValueOf = TriState.valueOf(booleanExtra);
                    intent.putExtra("payment_config_key", new P2pPaymentConfig(null, triStateValueOf, threadKeyA0N, null, null, null, mGg, lbg, null, null, null, null, immutableListBuild, null, false, str2, stringExtra3, stringExtra2, string, null, null, null, null, "", AbstractC44815L6u.A0p(triStateValueOf, "shouldOpenThemePicker", hashSetA0e2), false, false));
                    intent.putExtra("payment_data_key", p2pPaymentData);
                } else {
                    if (threadKeyA0N == null) {
                        threadKeyA0N = ThreadKey.A0N(Long.parseLong(((User) immutableListA002.get(0)).A17), Long.parseLong(str));
                        if (threadKeyA0N != null) {
                        }
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        it = stringArrayListExtra2.iterator();
                        while (it.hasNext()) {
                        }
                        ImmutableList immutableListBuild2 = builderA0x2.build();
                        HashSet hashSetA0x22 = AnonymousClass001.A0x();
                        String str22 = currencyAmount.A00;
                        C2N6.A07(str22, "currencyCode");
                        C2N6.A07(lbg, "loggingModule");
                        C2N6.A07(mGg, "p2pFlowStyle");
                        C2N6.A07(string, "loggingObjectId");
                        C2N6.A07(immutableListBuild2, "enabledActions");
                        HashSet hashSetA0e22 = AbstractC93764aE.A0e("enabledActions", hashSetA0x22, hashSetA0x22);
                        TriState triStateValueOf2 = TriState.valueOf(booleanExtra);
                        intent.putExtra("payment_config_key", new P2pPaymentConfig(null, triStateValueOf2, threadKeyA0N, null, null, null, mGg, lbg, null, null, null, null, immutableListBuild2, null, false, str22, stringExtra3, stringExtra2, string, null, null, null, null, "", AbstractC44815L6u.A0p(triStateValueOf2, "shouldOpenThemePicker", hashSetA0e22), false, false));
                        intent.putExtra("payment_data_key", p2pPaymentData);
                    }
                    if (threadKeyA0N.A1L()) {
                        string = Long.toString((!threadKeyA0N.A1L() || threadKeyA0N.A1P()) ? threadKeyA0N.A04 : threadKeyA0N.A02);
                        ImmutableList.Builder builderA0x22 = AbstractC93734aB.A0x();
                        it = stringArrayListExtra2.iterator();
                        while (it.hasNext()) {
                        }
                        ImmutableList immutableListBuild22 = builderA0x22.build();
                        HashSet hashSetA0x222 = AnonymousClass001.A0x();
                        String str222 = currencyAmount.A00;
                        C2N6.A07(str222, "currencyCode");
                        C2N6.A07(lbg, "loggingModule");
                        C2N6.A07(mGg, "p2pFlowStyle");
                        C2N6.A07(string, "loggingObjectId");
                        C2N6.A07(immutableListBuild22, "enabledActions");
                        HashSet hashSetA0e222 = AbstractC93764aE.A0e("enabledActions", hashSetA0x222, hashSetA0x222);
                        TriState triStateValueOf22 = TriState.valueOf(booleanExtra);
                        intent.putExtra("payment_config_key", new P2pPaymentConfig(null, triStateValueOf22, threadKeyA0N, null, null, null, mGg, lbg, null, null, null, null, immutableListBuild22, null, false, str222, stringExtra3, stringExtra2, string, null, null, null, null, "", AbstractC44815L6u.A0p(triStateValueOf22, "shouldOpenThemePicker", hashSetA0e222), false, false));
                        intent.putExtra("payment_data_key", p2pPaymentData);
                    }
                }
            }
        }
        setContentView(C01932._name_removed__res_0x7f1e0602);
        getResources();
        this.A00 = MapboxConstants.ANIMATION_DURATION_SHORT;
        this.A02 = A2e(R.id._name_removed__res_0x7f0b1506);
        this.A03 = A2e(R.id._name_removed__res_0x7f0b1053);
        this.A01 = A2e(R.id._name_removed__res_0x7f0b08f6);
        this.A04 = (ProgressBar) A2e(R.id._name_removed__res_0x7f0b1226);
        Serializable serializableExtra = getIntent().getSerializableExtra("payment_phase_style");
        C48698NLi c48698NLi = this.A06;
        Object obj = this.A0C.A00.get(serializableExtra);
        Preconditions.checkNotNull(obj);
        OY8 oy8 = ((AbstractC46870MTu) obj).A01;
        c48698NLi.A01 = this;
        c48698NLi.A03 = oy8;
        C48698NLi c48698NLi2 = this.A06;
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        c48698NLi2.A03.Be3(bundleA0B, bundle);
        if (bundleA0B.get("phase_list_key") != null) {
            c48698NLi2.A04 = ImmutableList.copyOf((Collection) NQ3.A04(bundleA0B, "phase_list_key"));
        }
        if (bundle != null) {
            c48698NLi2.A00 = bundle.getInt("step_index_key");
            c48698NLi2.A02 = (PaymentPhaseWrapper) bundle.getParcelable("instance_state_phase_key");
            c48698NLi2.A04 = ImmutableList.copyOf((Collection) NQ3.A04(bundle, "instance_state_phase_queue_key"));
        } else {
            c48698NLi2.A00 = 0;
        }
        BH4().A1J(new C36868Hed(this, 3));
        A1A(this);
        FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) this.A06.A01;
        NOF.A02(fbFragmentActivity, AbstractC44811L6q.A1Z("is_first_phase_key", fbFragmentActivity.getIntent()) ? PaymentsDecoratorAnimation.A01 : PaymentsDecoratorAnimation.A03);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        this.A0A = AbstractC44814L6t.A0V();
        this.A06 = (C48698NLi) AbstractC272018e.A05(132117);
        this.A07 = (NLC) AbstractC272018e.A05(132114);
        this.A0C = (C47813Mog) AbstractC272018e.A07(this, 132118);
        this.A0B = (NCQ) AbstractC272018e.A07(this, 132116);
        Serializable serializableExtra = getIntent().getSerializableExtra("payment_phase_style");
        Object obj = this.A0C.A00.get(serializableExtra);
        Preconditions.checkNotNull(obj);
        this.A08 = ((AbstractC46870MTu) obj).A03;
        Object obj2 = this.A0C.A00.get(serializableExtra);
        Preconditions.checkNotNull(obj2);
        this.A0D = ((AbstractC46870MTu) obj2).A02;
        this.A0A.A05(this, PaymentsTitleBarStyle.A03);
    }

    @Override // p000X.OUK
    public void CD4(Throwable th) {
        FbUserSession fbUserSession = this.A05;
        AnonymousClass066.A00(fbUserSession);
        if (th != null) {
            AbstractC48732NOf.A01(this, fbUserSession, new C46344Lxa(this, 5), th);
            return;
        }
        C46344Lxa c46344Lxa = new C46344Lxa(this, 4);
        C24750yX.A0G(fbUserSession, 0);
        C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(this);
        c37893HzjA0T.A03(2132030274);
        c37893HzjA0T.A02(2132021634);
        c37893HzjA0T.A0C(false);
        N6D.A01(this, c37893HzjA0T, c46344Lxa);
        AbstractC44810L6p.A1E(c37893HzjA0T);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        NOF.A01(this, PaymentsDecoratorAnimation.A01);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        List listA11 = AbstractC22353AkE.A11(BH4());
        LifecycleOwner lifecycleOwner = (listA11 == null || listA11.isEmpty()) ? null : (Fragment) listA11.get(AnonymousClass001.A05(listA11));
        if ((lifecycleOwner instanceof InterfaceC876245z) && ((InterfaceC876245z) lifecycleOwner).Bqr()) {
            return;
        }
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(42063915);
        super.onPause();
        this.A06.A05.A01 = true;
        C0DX.A07(-1415676565, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(196829566);
        super.onResume();
        C48698NLi c48698NLi = this.A06;
        C48053Msn c48053Msn = c48698NLi.A05;
        c48053Msn.A01 = false;
        LinkedList linkedList = c48053Msn.A00;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            C46841MSj c46841MSj = (C46841MSj) it.next();
            Throwable th = c46841MSj.A02;
            C4LW c4lw = c46841MSj.A00;
            if (th != null) {
                c4lw.onFailure(th);
            } else {
                c4lw.onSuccess(c46841MSj.A01);
            }
        }
        linkedList.clear();
        if (c48698NLi.A02 == null) {
            LAp lAp = new LAp(c48698NLi, 18);
            c48053Msn.A02.A08(new C45184LWe(LWn.A00(c48698NLi, 16), c48053Msn, 11), "pre_process_task_key", lAp);
        }
        C0DX.A07(951861300, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        C48698NLi c48698NLi = this.A06;
        AnonymousClass066.A00(this.A05);
        bundle.putInt("step_index_key", c48698NLi.A00);
        bundle.putParcelable("instance_state_phase_key", c48698NLi.A02);
        NQ3.A08(bundle, "instance_state_phase_queue_key", c48698NLi.A04);
        c48698NLi.A03.Cth(bundle);
    }
}
