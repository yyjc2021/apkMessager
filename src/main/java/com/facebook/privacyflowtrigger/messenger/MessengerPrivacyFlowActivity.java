package com.facebook.privacyflowtrigger.messenger;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.secure.securewebview.SecureWebView;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import p000X.AbstractC08940Hq;
import p000X.AbstractC18500mL;
import p000X.AbstractC22356AkH;
import p000X.AbstractC36434HSp;
import p000X.AbstractC44813L6s;
import p000X.AbstractC93734aB;
import p000X.AbstractC97294h0;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C21180rE;
import p000X.C21210rH;
import p000X.C21370rX;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C43Z;
import p000X.C48282MyZ;
import p000X.C48593NBj;
import p000X.FJ0;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC15950gF;
import p000X.InterfaceC78293kN;
import p000X.M13;
import p000X.M1B;
import p000X.M1F;
import p000X.Nzw;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MessengerPrivacyFlowActivity extends FbFragmentActivity implements InterfaceC78293kN {
    public ProgressBar A00;
    public FJ0 A01;
    public SecureWebView A02;
    public C21180rE A03;
    public String A04;
    public String A05;
    public boolean A06;
    public final C273418w A08 = C273318u.A00(131503);
    public final C273418w A09 = AbstractC93734aB.A0X();
    public final C273418w A0A = C273318u.A01(this, 66203);
    public final C273418w A07 = C273518x.A00(66262);
    public final C273418w A0B = C273318u.A00(32928);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        if (this.A06) {
            C273418w.A0G(this.A08);
            String str = this.A05;
            if (str != null) {
                Lock lockWriteLock = C48593NBj.A01.writeLock();
                lockWriteLock.lock();
                try {
                    C48593NBj.A00.remove(str);
                } finally {
                    lockWriteLock.unlock();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x020f  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        InterfaceC12540aG interfaceC12540aGA03;
        String str;
        String str2;
        ArrayList arrayListA1R;
        InterfaceC12540aG interfaceC12540aGA032;
        String str3;
        String str4;
        ProgressBar progressBar;
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0675);
        View viewRequireViewById = requireViewById(R.id._name_removed__res_0x7f0b1892);
        C24750yX.A0K(viewRequireViewById, "null cannot be cast to non-null type com.facebook.secure.securewebview.SecureWebView");
        this.A02 = (SecureWebView) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id._name_removed__res_0x7f0b0cc8);
        C24750yX.A0K(viewRequireViewById2, AbstractC36434HSp.A00(52));
        this.A00 = (ProgressBar) viewRequireViewById2;
        Nzw nzw = new Nzw(this, 0);
        Nzw nzw2 = new Nzw(this, 1);
        C21210rH c21210rH = new C21210rH();
        c21210rH.A00.add(new M1F());
        InterfaceC15950gF interfaceC15950gF = new InterfaceC15950gF[]{nzw}[0];
        List list = c21210rH.A01;
        list.add(interfaceC15950gF);
        list.add(new InterfaceC15950gF[]{nzw2}[0]);
        this.A03 = c21210rH.A01();
        M1B m1b = new M1B(this);
        ((C21370rX) m1b).A00 = true;
        SecureWebView secureWebView = this.A02;
        String str5 = "secureWebView";
        if (secureWebView != null) {
            secureWebView.getSettings().setJavaScriptEnabled(true);
            SecureWebView secureWebView2 = this.A02;
            if (secureWebView2 != null) {
                secureWebView2.getSettings().setDomStorageEnabled(true);
                SecureWebView secureWebView3 = this.A02;
                if (secureWebView3 != null) {
                    C21180rE c21180rE = this.A03;
                    if (c21180rE != null) {
                        secureWebView3.A01 = c21180rE;
                        secureWebView3.A06(m1b);
                        SecureWebView secureWebView4 = this.A02;
                        if (secureWebView4 != null) {
                            M13 m13 = new M13();
                            m13.A00 = this;
                            m13.A01 = C273318u.A00(68401);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            secureWebView4.A05(m13);
                            SecureWebView secureWebView5 = this.A02;
                            if (secureWebView5 != null) {
                                secureWebView5.addJavascriptInterface(new C48282MyZ(this), "privacyFlowJSInterface");
                                if (bundle == null) {
                                    Bundle bundleA0B = AbstractC22356AkH.A0B(this);
                                    if (bundleA0B == null) {
                                        AbstractC97294h0.A02(C273418w.A03(this.A09), "[null]", null, "intent extras was null for Messenger Android Classic");
                                    } else {
                                        String string = bundleA0B.getString("privacy_flow_mobile_web_uri");
                                        this.A05 = bundleA0B.getString("flow_name");
                                        String string2 = bundleA0B.getString("client_state_json");
                                        this.A04 = (string2 == null || string2.length() == 0) ? null : bundleA0B.getString("client_state_json");
                                        if (string == null || string.length() == 0) {
                                            interfaceC12540aGA03 = C273418w.A03(this.A09);
                                            str = this.A04;
                                            str2 = "web uri was null";
                                        } else {
                                            C0M4 c0m4 = this.A08.A00;
                                            c0m4.get();
                                            String str6 = this.A05;
                                            ReadWriteLock readWriteLock = C48593NBj.A01;
                                            Lock lock = readWriteLock.readLock();
                                            lock.lock();
                                            try {
                                                Set set = C48593NBj.A00;
                                                if (!set.contains(str6)) {
                                                    Uri uriA0F = AbstractC93734aB.A0F(string);
                                                    String queryParameter = uriA0F.getQueryParameter("consent_surface");
                                                    if (queryParameter == null || queryParameter.length() == 0) {
                                                        string = AbstractC22356AkH.A0A(uriA0F.buildUpon(), "consent_surface", "messenger_android").toString();
                                                    }
                                                    ViewerContext viewerContextA0C = AbstractC44813L6s.A0C(this.A07);
                                                    if (C24750yX.areEqual(viewerContextA0C, ViewerContext.A01)) {
                                                        interfaceC12540aGA032 = C273418w.A03(this.A09);
                                                        str3 = this.A04;
                                                        str4 = "Viewer Context was not found in app session";
                                                    } else {
                                                        String str7 = viewerContextA0C.mSessionCookiesString;
                                                        if (str7 == null) {
                                                            interfaceC12540aGA032 = C273418w.A03(this.A09);
                                                            str3 = this.A04;
                                                            str4 = "No session cookies were found in the current app session";
                                                        } else {
                                                            ImmutableList immutableListA00 = ((C43Z) C273418w.A0D(this.A0B)).A00(str7);
                                                            if (immutableListA00 == null) {
                                                                interfaceC12540aGA032 = C273418w.A03(this.A09);
                                                                str3 = this.A04;
                                                                str4 = "Could not deserialize session cookies";
                                                            } else {
                                                                arrayListA1R = AnonymousClass177.A1R(immutableListA00);
                                                                Iterator<E> it = immutableListA00.iterator();
                                                                while (it.hasNext()) {
                                                                    C18N.A1L(it.next(), arrayListA1R);
                                                                }
                                                                if (!arrayListA1R.isEmpty()) {
                                                                    C21180rE c21180rE2 = this.A03;
                                                                    if (c21180rE2 == null) {
                                                                        str5 = "handler";
                                                                    } else if (c21180rE2.A01(string) != C0RG.A0C) {
                                                                        c0m4.get();
                                                                        String str8 = this.A05;
                                                                        if (str8 != null) {
                                                                            lock = readWriteLock.writeLock();
                                                                            lock.lock();
                                                                            set.add(str8);
                                                                        }
                                                                        SecureWebView secureWebView6 = this.A02;
                                                                        if (secureWebView6 != null) {
                                                                            SecureWebView.A04(secureWebView6, new AbstractC18500mL() { // from class: X.16o
                                                                                @Override // p000X.AbstractC18500mL
                                                                                public boolean A01(Uri uri) {
                                                                                    if (uri == null) {
                                                                                        return false;
                                                                                    }
                                                                                    return C53A.A02(uri);
                                                                                }
                                                                            }, string, arrayListA1R, null);
                                                                            this.A06 = true;
                                                                            progressBar = this.A00;
                                                                            if (progressBar == null) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        interfaceC12540aGA03 = C273418w.A03(this.A09);
                                                                        str = this.A04;
                                                                        str2 = "web uri was blocked";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    AbstractC97294h0.A02(interfaceC12540aGA032, null, str3, str4);
                                                    arrayListA1R = AnonymousClass001.A0t();
                                                    if (!arrayListA1R.isEmpty()) {
                                                    }
                                                }
                                            } finally {
                                                lock.unlock();
                                            }
                                        }
                                        AbstractC97294h0.A02(interfaceC12540aGA03, string, str, str2);
                                    }
                                    finish();
                                    return;
                                }
                                SecureWebView secureWebView7 = this.A02;
                                if (secureWebView7 != null) {
                                    secureWebView7.restoreState(bundle);
                                    AbstractC97294h0.A02(C273418w.A03(this.A09), null, this.A04, "A WebView saved state was found");
                                    this.A06 = true;
                                    progressBar = this.A00;
                                    if (progressBar == null) {
                                        progressBar.setVisibility(8);
                                        return;
                                    }
                                    str5 = "loadingIndicator";
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str5);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        SecureWebView secureWebView = this.A02;
        if (secureWebView != null) {
            if (!secureWebView.canGoBack()) {
                return;
            }
            SecureWebView secureWebView2 = this.A02;
            if (secureWebView2 != null) {
                secureWebView2.goBack();
                return;
            }
        }
        C24750yX.A0O("secureWebView");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(90920871);
        super.onPause();
        SecureWebView secureWebView = this.A02;
        if (secureWebView == null) {
            C24750yX.A0O("secureWebView");
            throw C0RU.createAndThrow();
        }
        secureWebView.onPause();
        C0DX.A07(-1607284445, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1756231883);
        super.onResume();
        SecureWebView secureWebView = this.A02;
        if (secureWebView == null) {
            C24750yX.A0O("secureWebView");
            throw C0RU.createAndThrow();
        }
        secureWebView.onResume();
        C0DX.A07(1766386528, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        SecureWebView secureWebView = this.A02;
        if (secureWebView == null) {
            C24750yX.A0O("secureWebView");
            throw C0RU.createAndThrow();
        }
        secureWebView.saveState(bundle);
    }
}
