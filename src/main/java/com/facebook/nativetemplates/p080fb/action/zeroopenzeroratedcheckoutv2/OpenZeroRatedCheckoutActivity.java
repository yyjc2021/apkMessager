package com.facebook.nativetemplates.p080fb.action.zeroopenzeroratedcheckoutv2;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.location.platform.api.Location;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.secure.securewebview.SecureWebView;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18130li;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC76793hO;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C41601rw;
import p000X.C41611rx;
import p000X.C45860LlP;
import p000X.C46692MLw;
import p000X.C47785MoD;
import p000X.C48640NDu;
import p000X.C57412hj;
import p000X.C62112rg;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.ECF;
import p000X.EnumC41571rt;
import p000X.EnumC46667MKt;
import p000X.L6v;
import p000X.LFk;
import p000X.LJ8;
import p000X.LJE;
import p000X.NLP;
import p000X.NN5;
import p000X.O9F;
import p000X.ViewOnClickListenerC48815NbS;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OpenZeroRatedCheckoutActivity extends FbFragmentActivity {
    public long A02;
    public LinearLayout A03;
    public ProgressBar A04;
    public TextView A05;
    public TextView A06;
    public FbUserSession A07;
    public GlyphView A08;
    public GlyphView A09;
    public SecureWebView A0A;
    public NLP A0B;
    public C48640NDu A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public JSONArray A0G;
    public boolean A0H;
    public TextView A0J;
    public TextView A0K;
    public GlyphView A0L;
    public NN5 A0M;
    public JSONObject A0N;
    public final C273418w A0P = ECF.A0a();
    public int A01 = Integer.MAX_VALUE;
    public final C273418w A0O = AbstractC22354AkF.A0C();
    public final UserFlowLogger A0Q = (UserFlowLogger) C272118f.A01(65687);
    public final LinkedList A0R = C18N.A11();
    public int A00 = 1;
    public int A0I = 1;

    public static final void A1A(EnumC46667MKt enumC46667MKt, OpenZeroRatedCheckoutActivity openZeroRatedCheckoutActivity, String str, Map map) throws JSONException {
        String strA0w;
        String str2;
        List listA0M;
        if (openZeroRatedCheckoutActivity.A07 != null) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "zero_rated_checkout_session_logging");
            JSONObject jSONObject = openZeroRatedCheckoutActivity.A0N;
            String str3 = Location.EXTRAS;
            if (jSONObject != null) {
                String string = jSONObject.getString("carrier_id");
                if (string == null) {
                    string = "";
                }
                JSONObject jSONObject2 = openZeroRatedCheckoutActivity.A0N;
                if (jSONObject2 != null) {
                    String string2 = jSONObject2.getString("upsell_session_id");
                    String str4 = string2 != null ? string2 : "";
                    if (str == null || (listA0M = AbstractC18130li.A0M(str, new char[]{'?'}, 0)) == null || (strA0w = C18N.A0w(listA0M, 0)) == null) {
                        strA0w = "";
                    }
                    if (!c62112rgA0A.isSampled()) {
                        return;
                    }
                    c62112rgA0A.A5q(enumC46667MKt, "client_event");
                    String str5 = openZeroRatedCheckoutActivity.A0F;
                    if (str5 == null) {
                        str2 = "sessionId";
                    } else {
                        c62112rgA0A.A7f("checkout_session_id", str5);
                        c62112rgA0A.A7f("target_host", strA0w);
                        c62112rgA0A.A6X("carrier_id", C18O.A0c(string));
                        c62112rgA0A.A7f("upsell_session_id", str4);
                        c62112rgA0A.A6Z(Location.EXTRAS, map);
                        String str6 = openZeroRatedCheckoutActivity.A0E;
                        if (str6 != null) {
                            c62112rgA0A.A5N("is_proxy", Boolean.valueOf(C18O.A1T(str6.length())));
                            c62112rgA0A.A6X("timestamp", AnonymousClass002.A06());
                            c62112rgA0A.Beo();
                            return;
                        }
                        str3 = "proxyHost";
                    }
                }
            }
            C24750yX.A0O(str3);
            throw C0RU.createAndThrow();
        }
        str2 = "fbUserSession";
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    public static final void A1B(OpenZeroRatedCheckoutActivity openZeroRatedCheckoutActivity, String str, String str2) {
        long j = openZeroRatedCheckoutActivity.A02;
        if (j != 0) {
            openZeroRatedCheckoutActivity.A0Q.flowMarkPoint(j, str, str2);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() throws JSONException {
        NLP nlp;
        EnumC46667MKt enumC46667MKt = EnumC46667MKt.A0I;
        SecureWebView secureWebView = this.A0A;
        String str = "webView";
        if (secureWebView != null) {
            A1A(enumC46667MKt, this, secureWebView.getUrl(), null);
            long j = this.A02;
            if (j != 0) {
                this.A0Q.flowEndSuccess(j);
            }
            NN5 nn5 = this.A0M;
            if (nn5 != null) {
                if (!nn5.A0E.get()) {
                    nn5.A06.flowEndCancel(nn5.A03, "");
                }
                AbstractC93764aE.A0i();
                if (C18N.A1X(C1CO.A03(), 2378183074661142696L)) {
                    nn5.A0G = true;
                } else {
                    ScheduledExecutorService scheduledExecutorService = nn5.A0D;
                    if (scheduledExecutorService != null) {
                        scheduledExecutorService.shutdown();
                        nn5.A0D = null;
                    }
                }
            }
            if (this.A0A != null) {
                try {
                    nlp = this.A0B;
                } catch (C46692MLw e) {
                    A1A(EnumC46667MKt.A0H, this, null, C18O.A0x("ERROR_DESCRIPTION", AbstractC10760Rg.A1C("Failed to unset proxy with error message: ", e)));
                }
                if (nlp == null) {
                    C24750yX.A0O("webViewProxyUtil");
                    throw C0RU.createAndThrow();
                }
                nlp.A03("", 0);
                String str2 = this.A0E;
                if (str2 != null) {
                    if (str2.length() > 0) {
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        String str3 = this.A0F;
                        if (str3 == null) {
                            str = "sessionId";
                        } else {
                            graphQlQueryParamSetA0U.A06("session_id", str3);
                            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45860LlP.class, "TerminateZeroRatedCheckoutSession", null, null, "fbandroid", 625947252, 0, 3486038393L, 3486038393L, false, true));
                            FbUserSession fbUserSession = this.A07;
                            if (fbUserSession == null) {
                                str = "fbUserSession";
                            } else {
                                getApplicationContext();
                                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c99824lLA02);
                                C273418w.A0J(this.A0P, LFk.A00(this, 24), settableFutureA0T);
                            }
                        }
                    }
                    C48640NDu c48640NDu = this.A0C;
                    if (c48640NDu != null) {
                        c48640NDu.A07 = true;
                    }
                    super.A2n();
                    return;
                }
                str = "proxyHost";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x023a  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) throws JSONException {
        LinearLayout linearLayout;
        String str;
        String str2;
        NLP nlp;
        super.A31(bundle);
        this.A07 = AbstractC22360AkL.A0J(this, this.A0O);
        String stringExtra = getIntent().getStringExtra("CHECKOUT_URL");
        this.A02 = getIntent().getLongExtra("flow_id", 0L);
        A1B(this, "on_create_start", null);
        if (getIntent() == null || stringExtra == null) {
            long j = this.A02;
            if (j != 0) {
                this.A0Q.flowEndFail(j, "on_create_early_return", null);
            }
            finish();
            return;
        }
        if (this.A07 != null) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
            if (mobileConfigUnsafeContext.Ac4(72339975253331635L)) {
                long jAxI = mobileConfigUnsafeContext.AxI(72621450230104678L);
                long jAxI2 = mobileConfigUnsafeContext.AxI(72621450229908068L);
                long jAxI3 = mobileConfigUnsafeContext.AxI(72621450229973605L);
                C47785MoD c47785MoD = new C47785MoD(this);
                C48640NDu c48640NDu = new C48640NDu();
                c48640NDu.A01 = jAxI2;
                c48640NDu.A02 = jAxI3;
                c48640NDu.A05 = c47785MoD;
                c48640NDu.A04 = C273518x.A00(132696);
                C273418w c273418wA00 = C273518x.A00(16431);
                c48640NDu.A03 = c273418wA00;
                c48640NDu.A06 = C0RG.A00;
                c48640NDu.A00 = System.currentTimeMillis() + (jAxI * 1000);
                AbstractC93754aD.A0z(c273418wA00).schedule(new O9F(c48640NDu), 0L, TimeUnit.SECONDS);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0C = c48640NDu;
            }
            this.A0F = AbstractC44814L6t.A0i(getIntent(), "SESSION_ID");
            try {
                JSONObject jSONObjectA18 = C18N.A18(getIntent().getStringExtra("EXTRAS"));
                this.A0N = jSONObjectA18;
                this.A0G = AbstractC44814L6t.A0x("iab_blocked_url_patterns", jSONObjectA18);
            } catch (JSONException e) {
                C18960nH.A0H("OpenZeroRatedCheckoutActivity", AbstractC76793hO.A00(293), e);
            }
            if (this.A07 != null) {
                if (C18N.A1X(C1CO.A03(), 72340065447121062L)) {
                    String str3 = this.A0F;
                    if (str3 == null) {
                        str2 = "sessionId";
                    } else {
                        final NN5 nn5 = new NN5();
                        nn5.A05 = AbstractC36436HSr.A0Y();
                        nn5.A07 = (C57412hj) C272118f.A01(132696);
                        nn5.A0C = (ExecutorService) C272118f.A01(16414);
                        nn5.A04 = C271818c.A00(65725);
                        nn5.A06 = (UserFlowLogger) C272118f.A01(65687);
                        nn5.A09 = AnonymousClass001.A0S();
                        AtomicInteger atomicInteger = new AtomicInteger(0);
                        nn5.A0F = atomicInteger;
                        nn5.A0E = AbstractC36435HSq.A1K(false);
                        nn5.A0G = false;
                        nn5.A0B = str3;
                        AbstractC44810L6p.A1I(AbstractC93744aC.A0b(65552));
                        MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A03();
                        nn5.A0D = mobileConfigUnsafeContext2.Ac4(2378183074661142696L) ? (ScheduledExecutorService) C272118f.A01(16427) : Executors.newScheduledThreadPool(C18N.A03(mobileConfigUnsafeContext2, 72621540424221447L));
                        nn5.A08 = Integer.valueOf(atomicInteger.incrementAndGet());
                        nn5.A0A = mobileConfigUnsafeContext2.BGD(72903015400800461L);
                        nn5.A02 = C18N.A03(mobileConfigUnsafeContext2, 72621540423762692L);
                        nn5.A00 = C18N.A03(mobileConfigUnsafeContext2, 72621540423959301L);
                        nn5.A01 = C18N.A03(mobileConfigUnsafeContext2, 72621540424024838L);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0M = nn5;
                        if (nn5.A0D == null) {
                            C18960nH.A0E("BalanceDetectionController", "Schedule executor service is null on attempting to start detection");
                        } else {
                            UserFlowLogger userFlowLogger = nn5.A06;
                            long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(342886180);
                            nn5.A03 = jGenerateNewFlowId;
                            C18O.A1I(userFlowLogger, "external_balance_detection", jGenerateNewFlowId, true);
                            NN5.A02(nn5, nn5.A03, 0L);
                            AbstractC44810L6p.A1I(AbstractC93744aC.A0b(65552));
                            if (C18N.A1X(C1CO.A03(), 2378183074661142696L)) {
                                for (int i = 0; i < nn5.A00; i++) {
                                    nn5.A0D.schedule(new Runnable() { // from class: X.O9D
                                        public static final String __redex_internal_original_name = "BalanceDetectionController$$ExternalSyntheticLambda1";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            NN5 nn52 = nn5;
                                            if (!((C1GO) nn52.A04.get()).A0J() || nn52.A0G) {
                                                return;
                                            }
                                            NN5.A01(nn52);
                                        }
                                    }, nn5.A01 * i, TimeUnit.SECONDS);
                                }
                            } else {
                                nn5.A0D.scheduleAtFixedRate(new Runnable() { // from class: X.O9E
                                    public static final String __redex_internal_original_name = "BalanceDetectionController$$ExternalSyntheticLambda2";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        NN5 nn52 = nn5;
                                        if (((C1GO) nn52.A04.get()).A0J()) {
                                            NN5.A01(nn52);
                                        }
                                    }
                                }, 0L, nn5.A01, TimeUnit.SECONDS);
                            }
                        }
                        setContentView(C01932._name_removed__res_0x7f1e0114);
                        this.A0A = (SecureWebView) findViewById(R.id._name_removed__res_0x7f0b044a);
                        linearLayout = (LinearLayout) findViewById(R.id._name_removed__res_0x7f0b07cf);
                        this.A03 = linearLayout;
                        if (linearLayout != null) {
                        }
                    }
                } else {
                    setContentView(C01932._name_removed__res_0x7f1e0114);
                    this.A0A = (SecureWebView) findViewById(R.id._name_removed__res_0x7f0b044a);
                    linearLayout = (LinearLayout) findViewById(R.id._name_removed__res_0x7f0b07cf);
                    this.A03 = linearLayout;
                    if (linearLayout != null) {
                        str2 = "errorComponent";
                    } else {
                        linearLayout.setVisibility(8);
                        GlyphView glyphView = (GlyphView) findViewById(R.id._name_removed__res_0x7f0b07d1);
                        this.A0L = glyphView;
                        if (glyphView == null) {
                            str2 = "errorIcon";
                        } else {
                            Context applicationContext = getApplicationContext();
                            EnumC41571rt enumC41571rt = EnumC41571rt.A0z;
                            C41611rx c41611rx = C41601rw.A02;
                            glyphView.A00(c41611rx.A03(applicationContext, enumC41571rt));
                            this.A0K = (TextView) findViewById(R.id._name_removed__res_0x7f0b07d5);
                            this.A0J = (TextView) findViewById(R.id._name_removed__res_0x7f0b07d4);
                            TextView textView = this.A0K;
                            if (textView == null) {
                                str2 = "errorComponentTitle";
                            } else {
                                AbstractC36436HSr.A14(getResources(), textView, 2132035701);
                                TextView textView2 = this.A0J;
                                if (textView2 == null) {
                                    str2 = "errorComponentDescription";
                                } else {
                                    AbstractC36436HSr.A14(getResources(), textView2, 2132035700);
                                    this.A04 = (ProgressBar) findViewById(R.id._name_removed__res_0x7f0b1226);
                                    SecureWebView secureWebView = this.A0A;
                                    if (secureWebView == null) {
                                        str = "webView";
                                    } else {
                                        secureWebView.setWebChromeClient(new LJ8(this, 0));
                                        this.A06 = (TextView) findViewById(R.id._name_removed__res_0x7f0b17f5);
                                        Uri uriA0F = AbstractC93734aB.A0F(stringExtra);
                                        TextView textView3 = this.A06;
                                        if (textView3 == null) {
                                            str = "urlTextView";
                                        } else {
                                            textView3.setText(uriA0F.getHost());
                                            GlyphView glyphView2 = (GlyphView) findViewById(R.id._name_removed__res_0x7f0b0483);
                                            this.A08 = glyphView2;
                                            str = "closeIcon";
                                            if (glyphView2 != null) {
                                                glyphView2.A00(c41611rx.A03(getApplicationContext(), EnumC41571rt.A1U));
                                                GlyphView glyphView3 = this.A08;
                                                if (glyphView3 != null) {
                                                    ViewOnClickListenerC48815NbS.A01(glyphView3, this, 2);
                                                    GlyphView glyphView4 = (GlyphView) findViewById(R.id._name_removed__res_0x7f0b1518);
                                                    this.A09 = glyphView4;
                                                    if (glyphView4 == null) {
                                                        str = "lockIcon";
                                                    } else {
                                                        glyphView4.A00(c41611rx.A03(getApplicationContext(), EnumC41571rt.A1x));
                                                        TextView textView4 = (TextView) findViewById(R.id._name_removed__res_0x7f0b012b);
                                                        this.A05 = textView4;
                                                        if (textView4 == null) {
                                                            str = "appNameTextView";
                                                        } else {
                                                            textView4.setText(getApplication().getPackageManager().getApplicationLabel(getApplication().getApplicationInfo()).toString());
                                                            SecureWebView secureWebView2 = this.A0A;
                                                            str2 = "webView";
                                                            if (secureWebView2 != null) {
                                                                L6v.A06(secureWebView2);
                                                                secureWebView2.setWebViewClient(new LJE(this, 4));
                                                                SecureWebView secureWebView3 = this.A0A;
                                                                if (secureWebView3 != null) {
                                                                    secureWebView3.getSettings().setJavaScriptEnabled(true);
                                                                    if (this.A0A != null) {
                                                                        Context applicationContext2 = getApplicationContext();
                                                                        Class<?> cls = getApplication().getClass();
                                                                        HashSet hashSetA0x = AnonymousClass001.A0x();
                                                                        NLP nlp2 = new NLP();
                                                                        nlp2.A00 = applicationContext2;
                                                                        nlp2.A01 = cls;
                                                                        HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                                                        nlp2.A02 = hashSetA0x2;
                                                                        hashSetA0x2.add("com.android.org.chromium.net.ProxyChangeListener$ProxyReceiver");
                                                                        hashSetA0x2.add("org.chromium.net.ProxyChangeListener$ProxyReceiver");
                                                                        hashSetA0x2.addAll(hashSetA0x);
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        this.A0B = nlp2;
                                                                        String strA0i = AbstractC44814L6t.A0i(getIntent(), "PROXY_HOST");
                                                                        this.A0E = strA0i;
                                                                        boolean zA1T = C18O.A1T(strA0i.length());
                                                                        long j2 = this.A02;
                                                                        if (j2 != 0) {
                                                                            this.A0Q.flowAnnotate(j2, "is_proxy_host", zA1T);
                                                                        }
                                                                        int intExtra = getIntent().getIntExtra("PROXY_PORT", 0);
                                                                        try {
                                                                            nlp = this.A0B;
                                                                        } catch (C46692MLw e2) {
                                                                            A1A(EnumC46667MKt.A0H, this, null, C18O.A0x("ERROR_DESCRIPTION", AbstractC10760Rg.A1C("Failed to set proxy with error message: ", e2)));
                                                                        }
                                                                        if (nlp == null) {
                                                                            C24750yX.A0O("webViewProxyUtil");
                                                                            throw C0RU.createAndThrow();
                                                                        }
                                                                        String str4 = this.A0E;
                                                                        if (str4 == null) {
                                                                            C24750yX.A0O("proxyHost");
                                                                            throw C0RU.createAndThrow();
                                                                        }
                                                                        Integer numA03 = nlp.A03(str4, intExtra);
                                                                        C24750yX.A0C(numA03);
                                                                        if (numA03 == C0RG.A0C) {
                                                                            A1A(EnumC46667MKt.A0H, this, null, C18O.A0x("ERROR_DESCRIPTION", "Failed to set proxy"));
                                                                        }
                                                                        C24750yX.A0C(String.format("Opening URL: %s", AbstractC44811L6q.A1a(stringExtra, 1)));
                                                                        A1A(EnumC46667MKt.A0B, this, stringExtra, null);
                                                                        A1B(this, "on_create_end", null);
                                                                        SecureWebView secureWebView4 = this.A0A;
                                                                        if (secureWebView4 != null) {
                                                                            secureWebView4.loadUrl(stringExtra);
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw C0RU.createAndThrow();
            }
            str2 = "fbUserSession";
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
        str = "fbUserSession";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws JSONException {
        AbstractC08940Hq.A00(this);
        EnumC46667MKt enumC46667MKt = EnumC46667MKt.A05;
        SecureWebView secureWebView = this.A0A;
        String str = "webView";
        if (secureWebView != null) {
            A1A(enumC46667MKt, this, secureWebView.getUrl(), null);
            A1B(this, AbstractC10760Rg.A0V("on_back_press_", this.A0I), null);
            this.A0I++;
            String strA00 = AbstractC93724aA.A00(432);
            long j = this.A02;
            if (j != 0) {
                this.A0Q.flowAnnotate(j, "action", strA00);
            }
            LinearLayout linearLayout = this.A03;
            if (linearLayout == null) {
                str = "errorComponent";
            } else {
                if (linearLayout.getVisibility() == 0) {
                    finish();
                    return;
                }
                SecureWebView secureWebView2 = this.A0A;
                if (secureWebView2 != null) {
                    if (!secureWebView2.canGoBack()) {
                        super.onBackPressed();
                        return;
                    }
                    SecureWebView secureWebView3 = this.A0A;
                    if (secureWebView3 != null) {
                        secureWebView3.goBack();
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
