package com.facebook.privacy.consent.bloks.messenger;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R$layout.C01932;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36680HbT;
import p000X.AbstractC43401vU;
import p000X.AbstractC47594Mky;
import p000X.AbstractC55342df;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C44871L9k;
import p000X.C47829Mow;
import p000X.C47830Mox;
import p000X.C47895Mq5;
import p000X.C47896Mq6;
import p000X.C48345Mzi;
import p000X.C50380OPq;
import p000X.D2U;
import p000X.DAe;
import p000X.DialogC37021HhG;
import p000X.GTB;
import p000X.InterfaceC33671cR;
import p000X.InterfaceC44543KyP;
import p000X.JF2;
import p000X.NEW;
import p000X.NL5;
import p000X.OMZ;
import p000X.RunnableC50007O8b;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MessengerPrivacyFlowBloksActivity extends FbFragmentActivity implements InterfaceC33671cR {
    public DialogC37021HhG A00;
    public String A01;
    public String A02;
    public String A03;
    public FbUserSession A04;
    public String A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public final C273418w A0A = AbstractC165607oQ.A0O();
    public final C273418w A0B = AbstractC22354AkF.A0C();
    public final C273418w A09 = C273318u.A00(131712);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        C47895Mq5 c47895Mq5;
        InterfaceC44543KyP interfaceC44543KyP;
        ((C48345Mzi) AbstractC29061Hl.A06(C273418w.A05(this.A0B), 131657)).A00();
        String str = this.A05;
        if (str != null) {
            synchronized (NEW.A00) {
                NEW.A01.remove(str);
            }
            if (isFinishing()) {
                String str2 = this.A05;
                if (str2 != null) {
                    ReentrantReadWriteLock.WriteLock writeLock = DAe.A02.writeLock();
                    C24750yX.A0C(writeLock);
                    writeLock.lock();
                    try {
                        DAe.A00.remove(str2);
                        C47830Mox c47830Mox = (C47830Mox) DAe.A01.remove(str2);
                        if (c47830Mox != null && (c47895Mq5 = c47830Mox.A00) != null && (interfaceC44543KyP = c47895Mq5.A01) != null) {
                            AbstractC36680HbT.A00(c47895Mq5.A00, C44871L9k.A01, interfaceC44543KyP);
                        }
                        String str3 = this.A05;
                        if (str3 != null) {
                            AbstractCollection abstractCollection = (AbstractCollection) D2U.A00.remove(str3);
                            if (abstractCollection != null) {
                                Iterator itA0z = C18N.A0z(abstractCollection);
                                while (itA0z.hasNext()) {
                                    D2U.A01.remove(C18N.A0o(itA0z));
                                }
                            }
                        }
                    } finally {
                        writeLock.unlock();
                    }
                }
                C24750yX.A0O("flowInstanceId");
                throw C0RU.createAndThrow();
            }
        }
        super.A2n();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) {
        C24750yX.A0G(intent, 0);
        super.A30(intent);
        String stringExtra = intent.getStringExtra("redirect_url");
        if (stringExtra != null) {
            int i = DialogC37021HhG.A02;
            int iArgb = Color.argb(192, 255, 255, 255);
            C50380OPq c50380OPq = C50380OPq.A00;
            DialogC37021HhG dialogC37021HhG = new DialogC37021HhG(this);
            dialogC37021HhG.A00 = iArgb;
            dialogC37021HhG.A01 = c50380OPq;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A00 = dialogC37021HhG;
            dialogC37021HhG.show();
            this.A08 = true;
            this.A06 = intent.getStringExtra("callback_key");
            GTB gtbA0W = AbstractC22359AkK.A0W();
            FbUserSession fbUserSession = this.A04;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            gtbA0W.A0B(this, C0C4.A04(stringExtra), fbUserSession);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String str;
        super.A31(bundle);
        this.A04 = AbstractC22361AkM.A0B(this);
        AbstractC55342df.A00(this, 1);
        setContentView(C01932._name_removed__res_0x7f1e014c);
        Window window = getWindow();
        if (window != null) {
            AbstractC43401vU.A03(window, JF2.A00(this, null));
        }
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        if (bundleA0B != null) {
            String string = bundleA0B.getString("flow_name");
            if (string == null) {
                str = "No flow name provided";
            } else {
                this.A03 = string;
                String string2 = bundleA0B.getString("experience_id");
                if (string2 == null) {
                    str = "No experience ID provided";
                } else {
                    this.A02 = string2;
                    String string3 = bundleA0B.getString("app_id");
                    if (string3 != null) {
                        this.A01 = string3;
                        String strA0b = AbstractC10760Rg.A0b(string2, string, '$');
                        this.A05 = strA0b;
                        NEW r1 = NEW.A00;
                        if (strA0b == null) {
                            C24750yX.A0O("flowInstanceId");
                            throw C0RU.createAndThrow();
                        }
                        synchronized (r1) {
                            NEW.A01.put(strA0b, this);
                        }
                        if (bundle != null) {
                            this.A08 = bundle.getBoolean("in_app_browser_opening");
                            this.A07 = bundle.getBoolean("in_app_browser_opened");
                            this.A06 = bundle.getString("in_app_browser_callback");
                            return;
                        } else {
                            NL5.A00.A01((C47829Mow) C273418w.A0D(this.A09), C0RG.A01, C18O.A0x("event", "MessengerPrivacyFlowBloksActivity::launchConsentPromptInBloks"), new OMZ(this, AbstractC29061Hl.A02(C273418w.A05(this.A0B), 131711), this, getIntent().getStringExtra(Property.SYMBOL_Z_ORDER_SOURCE), getIntent().getStringExtra("device_id"), getIntent().getStringExtra("extra_params_json")));
                            return;
                        }
                    }
                    str = "No app ID provided";
                }
            }
            C18960nH.A0E("MessengerPrivacyFlowBloksActivity", str);
        }
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        if (AbstractC22353AkE.A11(BH4()).size() < 1) {
            super.finish();
            return;
        }
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        List listA11 = AbstractC22353AkE.A11(BH4());
        C24750yX.A0C(listA11);
        Iterator it = listA11.iterator();
        while (it.hasNext()) {
            c0a7A0F.A0L((Fragment) it.next());
        }
        RunnableC50007O8b runnableC50007O8b = new RunnableC50007O8b(this);
        c0a7A0F.A0A();
        ArrayList arrayListA0t = c0a7A0F.A0B;
        if (arrayListA0t == null) {
            arrayListA0t = AnonymousClass001.A0t();
            c0a7A0F.A0B = arrayListA0t;
        }
        arrayListA0t.add(runnableC50007O8b);
        c0a7A0F.A07();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
        String str = this.A05;
        if (str == null) {
            C24750yX.A0O("flowInstanceId");
            throw C0RU.createAndThrow();
        }
        DAe.A04(str);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-1378663103);
        super.onPause();
        if (this.A08) {
            this.A08 = false;
            this.A07 = true;
        }
        C0DX.A07(1261700540, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1929048687);
        super.onResume();
        if (this.A07) {
            DialogC37021HhG dialogC37021HhG = this.A00;
            if (dialogC37021HhG != null && dialogC37021HhG.isShowing()) {
                DialogC37021HhG dialogC37021HhG2 = this.A00;
                if (dialogC37021HhG2 == null) {
                    C24750yX.A0O("loadingDialog");
                    throw C0RU.createAndThrow();
                }
                dialogC37021HhG2.dismiss();
            }
            this.A07 = false;
            String str = this.A06;
            if (str != null) {
                ReentrantLock reentrantLock = AbstractC47594Mky.A01;
                reentrantLock.lock();
                try {
                    C47896Mq6 c47896Mq6 = (C47896Mq6) AbstractC47594Mky.A00.remove(str);
                    if (c47896Mq6 != null) {
                        InterfaceC44543KyP interfaceC44543KyP = c47896Mq6.A01;
                        AbstractC36680HbT.A00(c47896Mq6.A00, C44871L9k.A01, interfaceC44543KyP);
                    }
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
        C0DX.A07(-1832955070, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        boolean z = this.A08;
        if (z || this.A07) {
            bundle.putBoolean("in_app_browser_opening", z);
            bundle.putBoolean("in_app_browser_opened", this.A07);
            bundle.putString("in_app_browser_callback", this.A06);
        }
    }
}
