package com.facebook.payments.p2p.messenger.core.prefs;

import android.content.Intent;
import android.os.Bundle;
import android.preference.PreferenceScreen;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbPreferenceActivity;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebookpay.logging.FBPayLoggerData;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p000X.AbstractC07540Bh;
import p000X.AbstractC08940Hq;
import p000X.AbstractC104534v3;
import p000X.AbstractC22353AkE;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC85763z2;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1A9;
import p000X.C1Dq;
import p000X.C1E6;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C28251Dj;
import p000X.C2XC;
import p000X.C40371pX;
import p000X.C45069LNm;
import p000X.C45074LNr;
import p000X.C45075LNs;
import p000X.C45225La9;
import p000X.C46452M2b;
import p000X.C47811Moe;
import p000X.C48277MyU;
import p000X.C4EB;
import p000X.C4F2;
import p000X.C6UO;
import p000X.C7BY;
import p000X.C95914eP;
import p000X.ECF;
import p000X.InterfaceC50557OYl;
import p000X.LAW;
import p000X.M2S;
import p000X.M2T;
import p000X.M2U;
import p000X.M2V;
import p000X.M2W;
import p000X.M2X;
import p000X.M2Y;
import p000X.M2Z;
import p000X.MFS;
import p000X.MLA;
import p000X.MWZ;
import p000X.MZp;
import p000X.NOr;
import p000X.ViewOnClickListenerC48815NbS;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class PaymentsPreferenceActivity extends FbPreferenceActivity {
    public LinearLayout A00;
    public LinearLayout A01;
    public ProgressBar A02;
    public FbUserSession A03;
    public C4EB A04;
    public C28251Dj A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public LithoView A0B;
    public C4F2 A0C;
    public MWZ A0D;
    public FBPayLoggerData A0E;
    public List A0F;
    public Executor A0G;
    public boolean A0H;
    public PreferenceScreen A0I;
    public ListenableFuture A0J;
    public final C40371pX A0K = (C40371pX) C272118f.A01(131187);
    public final C0M4 A0L = C271818c.A00(132011);
    public final C0M4 A0M = C271818c.A00(49324);
    public final C0M4 A0O = AbstractC93734aB.A0b();
    public final C48277MyU A0N = new C48277MyU(this);

    public PaymentsPreferenceActivity() {
        C47811Moe c47811Moe = new C47811Moe(this);
        MWZ mwz = new MWZ();
        mwz.A00 = c47811Moe;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0D = mwz;
    }

    public static void A05(PaymentsPreferenceActivity paymentsPreferenceActivity) {
        if (AbstractC85763z2.A02(paymentsPreferenceActivity.A0J)) {
            return;
        }
        paymentsPreferenceActivity.A00.setVisibility(8);
        paymentsPreferenceActivity.A01.setVisibility(8);
        paymentsPreferenceActivity.A02.setVisibility(0);
        paymentsPreferenceActivity.A0B.setVisibility(8);
        long jA0D = C18P.A0D(paymentsPreferenceActivity.A06);
        AbstractC44815L6u.A17(C45069LNm.A00(paymentsPreferenceActivity), C45075LNs.A05(C18M.A00(1961), "p2p_settings"), jA0D);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = paymentsPreferenceActivity.A0F.iterator();
        while (it.hasNext()) {
            builderA0x.add((Object) ((InterfaceC50557OYl) it.next()).Bdq());
        }
        C2XC c2xcA01 = C1E6.A01(builderA0x.build());
        paymentsPreferenceActivity.A0J = c2xcA01;
        C1E6.A0E(new C45225La9(paymentsPreferenceActivity, jA0D), c2xcA01, paymentsPreferenceActivity.A0G);
    }

    public static void A06(PaymentsPreferenceActivity paymentsPreferenceActivity, boolean z) {
        for (InterfaceC50557OYl interfaceC50557OYl : paymentsPreferenceActivity.A0F) {
            if (interfaceC50557OYl.BaB() || !z) {
                paymentsPreferenceActivity.A0I.addPreference(interfaceC50557OYl.B6q());
            } else {
                paymentsPreferenceActivity.A0I.removePreference(interfaceC50557OYl.B6q());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011e  */
    @Override // com.facebook.base.activity.FbPreferenceActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0F(Bundle bundle) {
        super.A0F(bundle);
        if (C18N.A1X(C18N.A0N(this.A0O), 36320846205174668L)) {
            setRequestedOrientation(1);
        }
        setContentView(C01932._name_removed__res_0x7f1e0625);
        Toolbar toolbar = (Toolbar) AbstractC07540Bh.A00(this, R.id._name_removed__res_0x7f0b1731);
        toolbar.A0L(NOr.A04(this.A09) ? 2132022697 : 2132030868);
        toolbar.A0P(ViewOnClickListenerC48815NbS.A00(this, 30));
        C45075LNs.A06(C45069LNm.A00(this), C18M.A00(1959), "p2p_settings");
        this.A00 = (LinearLayout) AbstractC07540Bh.A00(this, R.id._name_removed__res_0x7f0b10ee);
        this.A01 = (LinearLayout) AbstractC07540Bh.A00(this, R.id._name_removed__res_0x7f0b0bd3);
        this.A02 = (ProgressBar) AbstractC07540Bh.A00(this, R.id._name_removed__res_0x7f0b0857);
        this.A0B = (LithoView) AbstractC07540Bh.A00(this, R.id._name_removed__res_0x7f0b10e5);
        this.A01.setVisibility(8);
        if (bundle == null) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            this.A0E = new FBPayLoggerData(null, null, AbstractC104534v3.A01(), null, AbstractC93764aE.A0e("sessionId", hashSetA0x, hashSetA0x));
            this.A0H = true;
            C95914eP.A07().A00().Beu("client_load_fbpayhubhome_init", AbstractC104534v3.A04(this.A0E));
        }
        super.onContentChanged();
        PreferenceScreen preferenceScreenA00 = FbPreferenceActivity.A00(this);
        this.A0I = preferenceScreenA00;
        setPreferenceScreen(preferenceScreenA00);
        this.A04 = AbstractC93734aB.A0N(new C1Dq(this.A05), new LAW(this, 12), C18M.A00(167));
        this.A0F = AnonymousClass001.A0t();
        if (AbstractC22353AkE.A11(A0E()) != null) {
            for (LifecycleOwner lifecycleOwner : AbstractC22353AkE.A11(A0E())) {
                if (lifecycleOwner instanceof InterfaceC50557OYl) {
                    InterfaceC50557OYl interfaceC50557OYl = (InterfaceC50557OYl) lifecycleOwner;
                    interfaceC50557OYl.D0q(this.A0N);
                    interfaceC50557OYl.D2h(this.A0D);
                    this.A0F.add(interfaceC50557OYl);
                }
            }
            if (this.A0F.isEmpty()) {
                this.A0F.add(new M2X());
                this.A0F.add(new M2V());
                if (((C1A9) this.A07.get()).A06(8, false)) {
                    this.A0F.add(new M2T());
                    C6UO c6uo = (C6UO) this.A0M.get();
                    AnonymousClass066.A00(this.A03);
                    MZp mZpA04 = C45074LNr.A04("init");
                    mZpA04.A01(MLA.A0c);
                    c6uo.A06(mZpA04);
                }
                this.A0F.add(new PaymentMethodsMessengerPayPreferences());
                this.A0F.add(new C46452M2b());
                this.A0F.add(new M2S());
                List list = this.A0F;
                AnonymousClass066.A00(this.A03);
                MFS mfs = MFS.INCOMING;
                M2Z m2z = new M2Z();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putSerializable("payment_request_query_type", mfs);
                m2z.setArguments(bundleA0G);
                list.add(m2z);
                List list2 = this.A0F;
                AnonymousClass066.A00(this.A03);
                MFS mfs2 = MFS.OUTGOING;
                M2Z m2z2 = new M2Z();
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putSerializable("payment_request_query_type", mfs2);
                m2z2.setArguments(bundleA0G2);
                list2.add(m2z2);
                this.A0F.add(new M2Y());
                this.A0F.add(new SecurityMessengerPayPreferences());
                this.A0F.add(new M2U());
                List list3 = this.A0F;
                C7BY c7byA0a = AbstractC44814L6t.A0a(this.A0M);
                AnonymousClass066.A00(c7byA0a);
                String str = c7byA0a.A04;
                AnonymousClass066.A00(str);
                M2W m2w = new M2W();
                Bundle bundleA0G3 = C18N.A0G();
                bundleA0G3.putString("session_id", str);
                m2w.setArguments(bundleA0G3);
                list3.add(m2w);
                for (InterfaceC50557OYl interfaceC50557OYl2 : this.A0F) {
                    interfaceC50557OYl2.D0q(this.A0N);
                    interfaceC50557OYl2.D2h(this.A0D);
                    C0A7 c0a7A0F = ECF.A0F(A0E());
                    c0a7A0F.A0R((Fragment) interfaceC50557OYl2, AnonymousClass001.A0X(interfaceC50557OYl2));
                    c0a7A0F.A06();
                }
                A0E().A0s();
            }
        }
        A06(this, false);
        A05(this);
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.preference.PreferenceActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = this.A0F.iterator();
        while (it.hasNext()) {
            ((InterfaceC50557OYl) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.preference.PreferenceActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C45075LNs.A06(C45069LNm.A00(this), "p2p_cancel_settings", "p2p_settings");
        super.onBackPressed();
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.preference.PreferenceActivity, android.app.ListActivity, android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        if (findViewById(android.R.id.list) != null) {
            super.onContentChanged();
        }
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.preference.PreferenceActivity, android.app.ListActivity, android.app.Activity
    public void onDestroy() {
        int iA00 = C0DX.A00(318118530);
        super.onDestroy();
        ListenableFuture listenableFuture = this.A0J;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
            this.A0J = null;
        }
        this.A04.DGl();
        C0DX.A07(-1823568005, iA00);
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(654787389);
        super.onResume();
        this.A04.Cm1();
        this.A08.get();
        C0DX.A07(529248120, iA00);
    }
}
