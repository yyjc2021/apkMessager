package com.facebook.quicksilver.webviewprocess;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.webkit.WebView;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import com.facebook.quicksilver.webviewcommon.api.QuicksilverWebViewParams;
import com.facebook.quicksilver.webviewcommon.api.WebViewToServiceMessageEnum;
import com.facebook.secure.securewebview.SecureWebView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.List;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10200Or;
import p000X.AbstractC12100Xa;
import p000X.AbstractC18500mL;
import p000X.AbstractC19630oQ;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22361AkM;
import p000X.AbstractC41631rz;
import p000X.AbstractC76803hP;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C14000cq;
import p000X.C18N;
import p000X.C18O;
import p000X.C19510oB;
import p000X.C21180rE;
import p000X.C21210rH;
import p000X.C24750yX;
import p000X.C25505Bxh;
import p000X.C41681s6;
import p000X.C43961wV;
import p000X.C46127Lrh;
import p000X.C46937MXb;
import p000X.C47647Mlq;
import p000X.C49339NmP;
import p000X.C49780Nyj;
import p000X.EB9;
import p000X.ECF;
import p000X.EnumC46668MKu;
import p000X.InterfaceC50525OWv;
import p000X.InterfaceC50552OYe;
import p000X.M16;
import p000X.MJD;
import p000X.Nc5;
import p000X.NzB;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class QuicksilverWebViewActivity extends Activity implements InterfaceC50552OYe {
    public View A01;
    public FbUserSession A02;
    public InterfaceC50525OWv A03;
    public C46937MXb A04;
    public QuicksilverSeparateProcessWebView A05;
    public NzB A06;
    public C43961wV A07;
    public String A08;
    public String A09;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public long A0F;
    public long A0G;
    public ViewStub A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public int A00 = 1;
    public final C47647Mlq A0P = new C47647Mlq();
    public String A0A = "";
    public final EB9 A0Q = new C49780Nyj(this);

    public static final void A00(QuicksilverWebViewActivity quicksilverWebViewActivity, String str) {
        View viewInflate;
        TextView textViewA0D;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - quicksilverWebViewActivity.A0F <= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
            quicksilverWebViewActivity.finish();
            return;
        }
        quicksilverWebViewActivity.A0F = jElapsedRealtime;
        if (str.length() == 0 || (textViewA0D = ECF.A0D((viewInflate = View.inflate(quicksilverWebViewActivity, C01932._name_removed__res_0x7f1e0262, null)), R.id._name_removed__res_0x7f0b0933)) == null) {
            return;
        }
        textViewA0D.setText(str);
        Toast toast = new Toast(quicksilverWebViewActivity);
        toast.setView(viewInflate);
        toast.setDuration(0);
        toast.show();
    }

    public final void A01(Boolean bool, Boolean bool2) {
        LithoView lithoView;
        if (bool != null) {
            this.A0O = bool.booleanValue();
        }
        if (bool2 != null) {
            this.A0N = bool2.booleanValue();
        }
        C43961wV c43961wV = this.A07;
        if (c43961wV != null) {
            c43961wV.A01();
            if (this.A0J == null) {
                this.A0J = "";
            }
            if (this.A0I == null) {
                this.A0I = "";
            }
            if (this.A0K == null) {
                this.A0K = "";
            }
            C43961wV c43961wV2 = this.A07;
            if (c43961wV2 == null || (lithoView = (LithoView) c43961wV2.A01()) == null) {
                return;
            }
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
            EB9 eb9 = this.A0Q;
            boolean zA1P = AnonymousClass001.A1P(this.A00, 11);
            boolean z = this.A0O;
            String str = this.A0J;
            if (str == null) {
                str = "";
            }
            String str2 = this.A0K;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = this.A0I;
            if (str3 == null) {
                str3 = "";
            }
            boolean z2 = this.A0L;
            boolean z3 = this.A0M;
            boolean z4 = this.A0N;
            C25505Bxh c25505Bxh = new C25505Bxh();
            C46127Lrh c46127Lrh = new C46127Lrh(c25505Bxh, c41681s6A0L, 0, 0);
            String[] strArr = {"callback", "canShowShareIcon", "communityHudContentDescription", "fbUserSession", "gameExitString", "gameShareString", "isLandscapeOrientation", "showScreenshotIcon"};
            c46127Lrh.A03 = strArr;
            BitSet bitSetA1D = AbstractC93734aB.A1D(8);
            c46127Lrh.A02 = bitSetA1D;
            c46127Lrh.A01 = c25505Bxh;
            c46127Lrh.A00 = c41681s6A0L;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25505Bxh.A00 = fbUserSession;
            bitSetA1D.set(3);
            c25505Bxh.A01 = eb9;
            bitSetA1D.set(0);
            c25505Bxh.A06 = zA1P;
            bitSetA1D.set(6);
            c25505Bxh.A09 = z;
            c25505Bxh.A03 = str;
            bitSetA1D.set(4);
            c25505Bxh.A04 = str2;
            bitSetA1D.set(5);
            c25505Bxh.A02 = str3;
            bitSetA1D.set(2);
            c25505Bxh.A05 = z2;
            bitSetA1D.set(1);
            c25505Bxh.A07 = z3;
            c25505Bxh.A08 = z4;
            bitSetA1D.set(7);
            AbstractC88894Cm.A05(bitSetA1D, strArr, 8);
            c46127Lrh.A0D();
            lithoView.A10(c46127Lrh.A01);
        }
    }

    @Override // p000X.InterfaceC50552OYe
    public void C7N() {
        QuicksilverSeparateProcessWebView quicksilverSeparateProcessWebView = this.A05;
        if (quicksilverSeparateProcessWebView != null) {
            ((M16) quicksilverSeparateProcessWebView).A05 = true;
        }
    }

    @Override // p000X.InterfaceC50552OYe
    public void CMw(int i) {
    }

    @Override // p000X.InterfaceC50552OYe
    public void CTY() {
        synchronized (this) {
            C19510oB.A06(AbstractC19630oQ.A7T, "alive");
        }
    }

    @Override // p000X.InterfaceC50552OYe
    public void CTZ() {
        synchronized (this) {
            C47647Mlq c47647Mlq = this.A0P;
            C19510oB.A06(AbstractC19630oQ.A7T, "dead");
            int i = c47647Mlq.A00 + 1;
            c47647Mlq.A00 = i;
            C19510oB.A06(AbstractC19630oQ.A7S, String.valueOf(i));
        }
        finish();
    }

    @Override // p000X.InterfaceC50552OYe
    public void CTc() {
    }

    @Override // p000X.InterfaceC50552OYe
    public void CTd(String str) {
    }

    @Override // android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        NzB nzB = this.A06;
        if (nzB != null) {
            nzB.A09(null, WebViewToServiceMessageEnum.A0I);
        }
        super.finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        String str = this.A09;
        if (str == null) {
            C24750yX.A0O("confirmExitMessage");
            throw C0RU.createAndThrow();
        }
        A00(this, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ce  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        int i;
        QuicksilverSeparateProcessWebView quicksilverSeparateProcessWebView;
        View viewFindViewById;
        Window window;
        ViewGroup viewGroup;
        int iA00 = C0DX.A00(-43039880);
        super.onCreate(bundle);
        this.A02 = AbstractC22361AkM.A0B(this);
        Intent intent = getIntent();
        intent.setExtrasClassLoader(QuicksilverWebViewParams.class.getClassLoader());
        QuicksilverWebViewParams quicksilverWebViewParams = (QuicksilverWebViewParams) intent.getParcelableExtra("webview_params_intent");
        if (quicksilverWebViewParams == null) {
            finish();
            i = -1304611023;
        } else {
            String str = quicksilverWebViewParams.A03;
            if (str == null) {
                str = "";
            }
            this.A09 = str;
            String str2 = quicksilverWebViewParams.A02;
            if (str2 == null) {
                str2 = "";
            }
            this.A08 = str2;
            String str3 = quicksilverWebViewParams.A04;
            if (str3 == null) {
                str3 = "";
            }
            this.A0J = str3;
            String str4 = quicksilverWebViewParams.A01;
            if (str4 == null) {
                str4 = "";
            }
            this.A0I = str4;
            String str5 = quicksilverWebViewParams.A05;
            if (str5 == null) {
                str5 = "";
            }
            this.A0K = str5;
            this.A00 = quicksilverWebViewParams.A00;
            this.A0L = quicksilverWebViewParams.A0F;
            this.A0M = quicksilverWebViewParams.A0K;
            this.A0O = false;
            this.A0N = false;
            this.A0B = quicksilverWebViewParams.A0G;
            if ((bundle != null ? bundle.keySet() : null) == null || bundle.keySet().isEmpty()) {
                int i2 = this.A00;
                int i3 = C01932._name_removed__res_0x7f1e06a9;
                if (i2 == 11) {
                    i3 = C01932._name_removed__res_0x7f1e06aa;
                }
                setContentView(i3);
                QuicksilverSeparateProcessWebView quicksilverSeparateProcessWebView2 = (QuicksilverSeparateProcessWebView) findViewById(R.id._name_removed__res_0x7f0b1282);
                this.A05 = quicksilverSeparateProcessWebView2;
                if (quicksilverSeparateProcessWebView2 == null) {
                    finish();
                    i = 1868425812;
                } else {
                    this.A0H = (ViewStub) findViewById(R.id._name_removed__res_0x7f0b0f48);
                    QuicksilverSeparateProcessWebView quicksilverSeparateProcessWebView3 = this.A05;
                    C24750yX.A0F(quicksilverSeparateProcessWebView3);
                    NzB nzB = new NzB(quicksilverSeparateProcessWebView3);
                    this.A06 = nzB;
                    nzB.A02.A00 = this;
                    nzB.A01 = this;
                    nzB.A04.A01 = this;
                    Intent className = AbstractC76803hP.A03().setClassName(this, AbstractC22351AkC.A00(481));
                    NzB nzB2 = this.A06;
                    C24750yX.A0F(nzB2);
                    bindService(className, nzB2.A02, 520);
                    if (quicksilverWebViewParams.A0J) {
                        WebView.setWebContentsDebuggingEnabled(true);
                    }
                    setRequestedOrientation(this.A00);
                    if (getWindow() != null) {
                        View viewA0B = AbstractC22355AkG.A0B(this);
                        C24750yX.A0C(viewA0B);
                        viewA0B.setSystemUiVisibility(5894);
                    }
                    String str6 = quicksilverWebViewParams.A09;
                    if (str6 == null || str6.length() == 0) {
                        NzB nzB3 = this.A06;
                        if (nzB3 != null) {
                            EnumC46668MKu enumC46668MKu = EnumC46668MKu.A0R;
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putString("logTag", String.valueOf(enumC46668MKu));
                            nzB3.A09(bundleA0G, WebViewToServiceMessageEnum.A0Y);
                        }
                        if (str6 == null) {
                            finish();
                            i = 211844827;
                        } else {
                            Collection collectionA11 = quicksilverWebViewParams.A0D;
                            if (collectionA11 == null) {
                                collectionA11 = C18N.A11();
                            }
                            ArrayList arrayListA0f = AbstractC12100Xa.A0f("facebook.com", collectionA11);
                            C21210rH c21210rH = new C21210rH();
                            C14000cq c14000cq = new C14000cq();
                            String[] strArrA1b = C18O.A1b(arrayListA0f, 0);
                            c14000cq.A02((String[]) Arrays.copyOf(strArrA1b, strArrA1b.length));
                            AbstractC18500mL abstractC18500mLA00 = c14000cq.A00();
                            C24750yX.A0C(abstractC18500mLA00);
                            c21210rH.A00.add(abstractC18500mLA00);
                            C21180rE c21180rEA01 = c21210rH.A01();
                            QuicksilverSeparateProcessWebView quicksilverSeparateProcessWebView4 = this.A05;
                            if (quicksilverSeparateProcessWebView4 != null) {
                                ((SecureWebView) quicksilverSeparateProcessWebView4).A01 = c21180rEA01;
                            }
                            List listA0t = quicksilverWebViewParams.A0C;
                            if (listA0t == null) {
                                listA0t = AnonymousClass001.A0t();
                            }
                            if (quicksilverSeparateProcessWebView4 != null) {
                                ((M16) quicksilverSeparateProcessWebView4).A04 = listA0t;
                            }
                            List list = null;
                            Uri uriA0F = AbstractC93734aB.A0F(str6);
                            C14000cq c14000cq2 = new C14000cq();
                            c14000cq2.A02("facebook.com");
                            c14000cq2.A04("/games/instant/console/");
                            if (c14000cq2.A00().A01(uriA0F)) {
                                list = quicksilverWebViewParams.A0E;
                                quicksilverSeparateProcessWebView = this.A05;
                                if (quicksilverSeparateProcessWebView != null) {
                                    quicksilverSeparateProcessWebView.A0B(str6, list);
                                }
                                viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b0f48);
                                if (viewFindViewById != null) {
                                    this.A07 = C43961wV.A00((ViewStub) viewFindViewById);
                                    A01(false, false);
                                }
                                window = getWindow();
                                if (window != null) {
                                    window.addFlags(128);
                                }
                                if (Build.VERSION.SDK_INT > 35 && getApplicationInfo().targetSdkVersion > 35) {
                                    getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new Nc5(this));
                                }
                                if (Build.VERSION.SDK_INT >= 30 && this.A0B && (viewGroup = (ViewGroup) ECF.A0B(this)) != null) {
                                    AbstractC41631rz.A00(viewGroup, new C49339NmP(viewGroup, this));
                                }
                                i = 1019542393;
                            } else {
                                quicksilverSeparateProcessWebView = this.A05;
                                if (quicksilverSeparateProcessWebView != null) {
                                    ((M16) quicksilverSeparateProcessWebView).A03 = str6;
                                    quicksilverSeparateProcessWebView.A0B(str6, list);
                                }
                                viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b0f48);
                                if (viewFindViewById != null) {
                                }
                                window = getWindow();
                                if (window != null) {
                                }
                                if (Build.VERSION.SDK_INT > 35) {
                                    getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new Nc5(this));
                                }
                                if (Build.VERSION.SDK_INT >= 30) {
                                    AbstractC41631rz.A00(viewGroup, new C49339NmP(viewGroup, this));
                                }
                                i = 1019542393;
                            }
                        }
                    }
                }
            } else {
                this.A0D = true;
                this.A0A = bundle.getString("GAME_ID");
                finish();
                i = 1396132007;
            }
        }
        C0DX.A07(i, iA00);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        int iA00 = C0DX.A00(1044536557);
        QuicksilverSeparateProcessWebView quicksilverSeparateProcessWebView = this.A05;
        if (quicksilverSeparateProcessWebView != null) {
            quicksilverSeparateProcessWebView.loadData("", null, null);
        }
        NzB nzB = this.A06;
        if (nzB != null) {
            if (nzB.A02 != null) {
                synchronized (this) {
                    C19510oB.A05(AbstractC19630oQ.A7T);
                    C19510oB.A05(AbstractC19630oQ.A7S);
                }
                NzB nzB2 = this.A06;
                C24750yX.A0F(nzB2);
                unbindService(nzB2.A02);
            }
            NzB nzB3 = this.A06;
            if (nzB3 != null) {
                nzB3.A03.removeJavascriptInterface("QuicksilverAndroid");
            }
            NzB nzB4 = this.A06;
            if (nzB4 != null) {
                nzB4.A04.A01 = null;
            }
        }
        this.A05 = null;
        super.onDestroy();
        if (this.A0D) {
            try {
                String str = this.A0A;
                if (str != null && str.length() != 0) {
                    Intent intentA03 = AbstractC76803hP.A03();
                    intentA03.setComponent(new ComponentName(this, "com.facebook.quicksilver.shortcut.QuicksilverShortcutExternalActivity"));
                    intentA03.putExtra("app_id", this.A0A);
                    AbstractC10200Or.A09(this, intentA03);
                }
            } catch (Exception unused) {
            }
        }
        C0DX.A07(859224795, iA00);
    }

    @Override // android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1561600879);
        super.onResume();
        QuicksilverSeparateProcessWebView quicksilverSeparateProcessWebView = this.A05;
        if (quicksilverSeparateProcessWebView != null && this.A0E) {
            quicksilverSeparateProcessWebView.onResume();
            NzB nzB = this.A06;
            if (nzB != null) {
                nzB.A09(null, WebViewToServiceMessageEnum.A10);
            }
            this.A0E = false;
        }
        C0DX.A07(-2123147422, iA00);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        QuicksilverIntentExtras quicksilverIntentExtras = (QuicksilverIntentExtras) getIntent().getParcelableExtra("quicksilver_intent");
        if (quicksilverIntentExtras != null) {
            bundle.putString("GAME_ID", quicksilverIntentExtras.A0F);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        NzB nzB;
        int iA00 = C0DX.A00(-617139885);
        super.onStart();
        if (this.A0C && (nzB = this.A06) != null) {
            nzB.A09(null, WebViewToServiceMessageEnum.A0y);
        }
        C0DX.A07(-1332425659, iA00);
    }

    @Override // android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(2145999699);
        super.onStop();
        if (!isFinishing() && this.A0C) {
            NzB nzB = this.A06;
            if (nzB != null) {
                nzB.A0A(MJD.A0C, "");
                NzB nzB2 = this.A06;
                if (nzB2 != null) {
                    nzB2.A09(null, WebViewToServiceMessageEnum.A0x);
                }
            }
            QuicksilverSeparateProcessWebView quicksilverSeparateProcessWebView = this.A05;
            if (quicksilverSeparateProcessWebView != null && !this.A0E) {
                quicksilverSeparateProcessWebView.onPause();
                NzB nzB3 = this.A06;
                if (nzB3 != null) {
                    nzB3.A09(null, WebViewToServiceMessageEnum.A0z);
                }
                this.A0E = true;
            }
        }
        C0DX.A07(-1999891857, iA00);
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        super.onUserInteraction();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.A0G > 1000) {
            this.A0G = jElapsedRealtime;
            NzB nzB = this.A06;
            if (nzB != null) {
                nzB.A09(null, WebViewToServiceMessageEnum.A0i);
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z || getWindow() == null) {
            return;
        }
        View viewA0B = AbstractC22355AkG.A0B(this);
        C24750yX.A0C(viewA0B);
        viewA0B.setSystemUiVisibility(5894);
    }
}
