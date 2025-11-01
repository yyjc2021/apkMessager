package com.facebook.payments.p2p;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import p000X.AbstractC08940Hq;
import p000X.AbstractC272018e;
import p000X.AbstractC36437HSs;
import p000X.AbstractC41187Jdb;
import p000X.AbstractC42013Jtn;
import p000X.AbstractC48107Mtr;
import p000X.AbstractC48732NOf;
import p000X.C0M4;
import p000X.C0NN;
import p000X.C18N;
import p000X.C18P;
import p000X.C271818c;
import p000X.C37354Hoc;
import p000X.C37355Hod;
import p000X.C42690KHi;
import p000X.C45074LNr;
import p000X.C62082rd;
import p000X.C6UO;
import p000X.ECF;
import p000X.HZ0;
import p000X.InterfaceC44318Kud;
import p000X.InterfaceC44595KzF;
import p000X.InterfaceC83863v3;
import p000X.InterfaceC876245z;
import p000X.JB6;
import p000X.MGg;
import p000X.MLA;
import p000X.MZp;
import p000X.N0I;
import p000X.NOF;
import p000X.NOr;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class P2pPaymentActivity extends FbFragmentActivity implements InterfaceC83863v3, C0NN {
    public InterfaceC44318Kud A00;
    public P2pPaymentConfig A01;
    public C42690KHi A02;
    public C0M4 A03;
    public C0M4 A04;
    public NOr A05;
    public final C0M4 A06 = C271818c.A00(49324);

    public static Intent A1A(Context context, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) {
        return C18N.A0E(context, P2pPaymentActivity.class).putExtra("payment_is_reminder", false).putExtra("extra_payment_config", p2pPaymentConfig).putExtra("extra_payment_data", p2pPaymentData);
    }

    private P2pPaymentConfig A1B() {
        P2pPaymentConfig p2pPaymentConfig = this.A01;
        if (p2pPaymentConfig != null) {
            return p2pPaymentConfig;
        }
        P2pPaymentConfig p2pPaymentConfig2 = (P2pPaymentConfig) getIntent().getParcelableExtra("extra_payment_config");
        this.A01 = p2pPaymentConfig2;
        return p2pPaymentConfig2;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        BH4().A0A.remove(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        int i;
        InterfaceC44595KzF interfaceC44595KzF;
        super.A31(bundle);
        AbstractC42013Jtn hz0 = this.appCompatDelegateInternal;
        if (hz0 == null) {
            boolean z = AbstractC42013Jtn.A04;
            hz0 = new HZ0(this, null, null, this);
            this.appCompatDelegateInternal = hz0;
        }
        hz0.A0R(C01932._name_removed__res_0x7f1e05e0);
        if (this.appCompatDelegateInternal == null) {
            this.appCompatDelegateInternal = new HZ0(this, null, null, this);
        }
        setRequestedOrientation(1);
        BH4().A1J(this);
        if (A1B() != null) {
            C18P.A11(ECF.A0B(this), ECF.A0v(this.A03));
            P2pPaymentData p2pPaymentData = (P2pPaymentData) getIntent().getParcelableExtra("extra_payment_data");
            P2pPaymentConfig p2pPaymentConfigA1B = A1B();
            try {
                AbstractC42013Jtn hz02 = this.appCompatDelegateInternal;
                if (hz02 == null) {
                    hz02 = new HZ0(this, null, null, this);
                    this.appCompatDelegateInternal = hz02;
                }
                HZ0 hz03 = (HZ0) hz02;
                HZ0.A0A(hz03);
                JB6 jb6 = hz03.A0E;
                if (jb6 != null) {
                    InterfaceC44318Kud interfaceC44318Kud = this.A00;
                    A2g();
                    interfaceC44318Kud.BTy(jb6, p2pPaymentConfigA1B, p2pPaymentData);
                    Present present = new Present(this);
                    C42690KHi c42690KHi = new C42690KHi();
                    c42690KHi.A01 = present;
                    c42690KHi.A00 = jb6;
                    ImmutableList immutableList = AbstractC41187Jdb.A00;
                    c42690KHi.A02 = ImmutableList.m410of();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A02 = c42690KHi;
                    if (jb6 instanceof C37355Hod) {
                        i = 2132029987;
                        interfaceC44595KzF = ((C37355Hod) jb6).A0B;
                    } else {
                        i = 2132029987;
                        interfaceC44595KzF = ((C37354Hoc) jb6).A02;
                    }
                    interfaceC44595KzF.D1g(i);
                }
            } catch (IllegalStateException unused) {
            }
            if (A1B().A05 != null) {
                NOF.A02(this, A1B().A05);
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        this.A04 = ECF.A0U(this, 115295);
        this.A05 = (NOr) AbstractC272018e.A05(132039);
        this.A03 = AbstractC36437HSs.A0i(this);
        if (A1B() == null) {
            AbstractC48732NOf.A03(A2g(), this);
            return;
        }
        N0I n0i = (N0I) this.A04.get();
        MGg mGg = A1B().A06;
        ImmutableMap immutableMap = n0i.A02;
        if (!immutableMap.containsKey(mGg)) {
            mGg = MGg.A02;
        }
        this.A00 = (InterfaceC44318Kud) ((AbstractC48107Mtr) immutableMap.get(mGg)).A01.get();
        A2g();
        A1B();
        getIntent().getParcelableExtra("extra_payment_data");
        AbstractC42013Jtn hz0 = this.appCompatDelegateInternal;
        if (hz0 == null) {
            boolean z = AbstractC42013Jtn.A04;
            hz0 = new HZ0(this, null, null, this);
            this.appCompatDelegateInternal = hz0;
        }
        hz0.A0L();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "payment_tray_popup";
    }

    @Override // p000X.C0NN
    public /* synthetic */ void Bqx(Fragment fragment, boolean z) {
    }

    @Override // p000X.C0NN
    public /* synthetic */ void Bqy(Fragment fragment, boolean z) {
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        if (A1B() == null || A1B().A05 == null) {
            return;
        }
        NOF.A01(this, A1B().A05);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        Iterator it = BH4().A0U.A0B().iterator();
        while (it.hasNext()) {
            C62082rd c62082rd = (C62082rd) ((Fragment) it.next());
            if (c62082rd.isVisible() && (c62082rd instanceof InterfaceC876245z) && ((InterfaceC876245z) c62082rd).Bqr()) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // p000X.C0NN
    public void onBackStackChanged() {
        if (BH4().A0U.A0B().isEmpty()) {
            return;
        }
        invalidateOptionsMenu();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (A1B() == null) {
            return false;
        }
        boolean zOnCreateOptionsMenu = super.onCreateOptionsMenu(menu);
        menu.clear();
        this.A02.A00(menu);
        return zOnCreateOptionsMenu;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        if (menuItem.getItemId() != R.id._name_removed__res_0x7f0b06f1) {
            return super.onOptionsItemSelected(menuItem);
        }
        C6UO c6uo = (C6UO) this.A06.get();
        A2g();
        MZp mZpA04 = C45074LNr.A04("custom");
        mZpA04.A05("select_theme");
        mZpA04.A01(MLA.A0e);
        c6uo.A06(mZpA04);
        super.onBackPressed();
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.clear();
        this.A02.A00(menu);
        BH4();
        return super.onPrepareOptionsMenu(menu);
    }
}
