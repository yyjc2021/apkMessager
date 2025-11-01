package com.facebook.payments.p2p.awareness;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AnonymousClass066;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C121635o5;
import p000X.C18M;
import p000X.C18N;
import p000X.C23325B3u;
import p000X.C23875BPc;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C37762Hx2;
import p000X.C44827L7j;
import p000X.C45074LNr;
import p000X.C47806MoZ;
import p000X.C49717Nvb;
import p000X.C58342jQ;
import p000X.C6UO;
import p000X.C93774aF;
import p000X.ECF;
import p000X.EnumC46592MHa;
import p000X.InterfaceC58382jU;
import p000X.MFP;
import p000X.MLA;
import p000X.MZp;
import p000X.N3I;

/* loaded from: classes9.dex */
public class PaymentAwarenessActivity extends FbFragmentActivity {
    public Intent A00;
    public FbUserSession A01;
    public EnumC46592MHa A02;
    public boolean A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public final C0M4 A0A = AbstractC36439HSu.A0Q();
    public final C0M4 A09 = C271818c.A00(49324);
    public final C0M4 A07 = C271818c.A00(131670);
    public final C0M4 A08 = C271818c.A00(131835);

    private void A1A() {
        AbstractC44815L6u.A1D(this, MFP.MAIN);
        if (this.A00 != null) {
            AbstractC44812L6r.A0o(this.A0A).A0B(this, this.A00);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof C37762Hx2) {
            ((C37762Hx2) fragment).A02 = new C49717Nvb(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0177  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        Fragment c37762Hx2;
        super.A31(bundle);
        this.A01 = AbstractC36438HSt.A0Z(this);
        if (getWindow() != null) {
            ((C93774aF) this.A05.get()).A02(getWindow(), ECF.A0v(this.A04));
        }
        setContentView(C01932._name_removed__res_0x7f1e0233);
        this.A02 = (EnumC46592MHa) getIntent().getSerializableExtra("payment_awareness_mode");
        this.A00 = (Intent) getIntent().getParcelableExtra("payment_awareness_post_nux_intent");
        this.A03 = C18N.A1X(AbstractC36439HSu.A0X(this.A06), 36312651409659253L);
        if (C18N.A1X(AbstractC36439HSu.A0X(this.A06), 36312651412608387L)) {
            this.A02 = EnumC46592MHa.SERVER_DRIVEN;
            C0M4 c0m4 = this.A08;
            if (!((C47806MoZ) c0m4.get()).A00) {
                C121635o5 c121635o5 = (C121635o5) this.A07.get();
                FbUserSession fbUserSession = this.A01;
                AnonymousClass066.A00(fbUserSession);
                Context baseContext = getBaseContext();
                InterstitialTrigger interstitialTrigger = new InterstitialTrigger(681, (String) null);
                boolean zA0V = C24750yX.A0V(fbUserSession, baseContext);
                InterfaceC58382jU interfaceC58382jUA0U = ((C58342jQ) C273418w.A0D(c121635o5.A01)).A0U(fbUserSession, interstitialTrigger, C23875BPc.class);
                if (interfaceC58382jUA0U != null && C121635o5.A00(baseContext, fbUserSession, c121635o5, interfaceC58382jUA0U, interstitialTrigger, null)) {
                    N3I n3i = new N3I("com.bloks.www.p2p.payment.nux");
                    Integer num = 8214;
                    n3i.A02("nuxId", num.toString());
                    n3i.A02("nextAction", "p2p_messenger_callback_to_composer");
                    C0M4 c0m42 = this.A09;
                    if (AbstractC44814L6t.A0a(c0m42) != null && AbstractC44814L6t.A0a(c0m42).A02 != null) {
                        n3i.A02("entry_point", AbstractC44814L6t.A0a(c0m42).A02);
                    }
                    if (AbstractC44814L6t.A0a(c0m42) != null && AbstractC44814L6t.A0a(c0m42).A04 != null) {
                        n3i.A02("session_id", AbstractC44814L6t.A0a(c0m42).A04);
                    }
                    C44827L7j c44827L7j = (C44827L7j) AbstractC272018e.A05(131714);
                    ((C47806MoZ) c0m4.get()).A00 = zA0V;
                    c44827L7j.A0B(this, n3i.A00());
                    return;
                }
            }
            A1A();
            return;
        }
        if (BH4().A0X(R.id._name_removed__res_0x7f0b08f5) == null) {
            if (this.A03) {
                C121635o5 c121635o52 = (C121635o5) this.A07.get();
                FbUserSession fbUserSession2 = this.A01;
                AnonymousClass066.A00(fbUserSession2);
                Context baseContext2 = getBaseContext();
                InterstitialTrigger interstitialTrigger2 = new InterstitialTrigger(681, (String) null);
                C24750yX.A0I(fbUserSession2, baseContext2);
                if (C121635o5.A01(baseContext2, fbUserSession2, c121635o52, interstitialTrigger2, C23875BPc.class, null)) {
                    c37762Hx2 = new C23325B3u();
                } else {
                    Intent intent = getIntent();
                    String strA00 = C18M.A00(36);
                    Parcelable parcelableExtra = intent.getParcelableExtra(strA00);
                    EnumC46592MHa enumC46592MHa = this.A02;
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putSerializable("payment_awareness_mode", enumC46592MHa);
                    bundleA0G.putParcelable(strA00, parcelableExtra);
                    c37762Hx2 = new C37762Hx2();
                    c37762Hx2.setArguments(bundleA0G);
                }
            }
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0O(c37762Hx2, R.id._name_removed__res_0x7f0b08f5);
            c0a7A0F.A06();
            C6UO c6uo = (C6UO) this.A09.get();
            MZp mZpA04 = C45074LNr.A04("init");
            mZpA04.A07(this.A02.mModeString);
            mZpA04.A01(MLA.A0H);
            c6uo.A06(mZpA04);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        this.A06 = C271918d.A00(68409);
        this.A04 = AbstractC36437HSs.A0i(this);
        this.A05 = C271918d.A00(49152);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        if (((C47806MoZ) this.A08.get()).A00) {
            A1A();
        }
        C6UO c6uo = (C6UO) this.A09.get();
        AnonymousClass066.A00(this.A01);
        MZp mZpA04 = C45074LNr.A04("back_click");
        mZpA04.A07(this.A02.mModeString);
        mZpA04.A01(MLA.A0H);
        c6uo.A06(mZpA04);
        super.onBackPressed();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void onRestart() {
        int iA00 = C0DX.A00(462438366);
        AbstractC08940Hq.A02(this);
        super.onRestart();
        if (((C47806MoZ) this.A08.get()).A00) {
            A1A();
        }
        C0DX.A07(462008039, iA00);
    }
}
