package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import com.facebook.account.twofac.protocol.LoginApprovalNotificationData;
import com.facebook.account.twofac.protocol.LoginApprovalNotificationService;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.businessintegrity.cloakingdetection.service.CloakingDetectionService;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.push.fbpushdata.common.FbPushDataHandlerService;
import com.facebook.push.nna.NNAService;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class L9B extends AbstractIntentServiceC21130r9 implements InterfaceC058803j, C1Ee {
    public QuickPerformanceLogger A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final AnonymousClass071 A04;
    public final C0M4 A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L9B(String str) {
        super(str);
        C24750yX.A0G(str, 1);
        super.A00 = C03m.A00;
        this.A04 = new AnonymousClass071();
        this.A01 = C273318u.A00(101356);
        this.A03 = AbstractC36436HSr.A0f(this);
        this.A02 = AbstractC165607oQ.A0O();
        C18U c18u = FbInjector.A00;
        C24750yX.A0C(c18u);
        this.A05 = c18u;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f A[Catch: Exception -> 0x0042, all -> 0x0064, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0042, blocks: (B:8:0x0026, B:11:0x003f), top: B:29:0x0026, outer: #0 }] */
    @Override // p000X.AbstractIntentServiceC21130r9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(Intent intent) {
        InterfaceC90984Mo interfaceC90984MoCjs;
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(43712515, "handle-intent");
        }
        C02M.A07("FbIntentService[%s].onSecuredHandleIntent", AnonymousClass001.A0X(this), 2046552371);
        try {
            AbstractC13400bm.A00(EnumC275419y.A06.androidThreadPriority, 124662241);
            if (intent != null) {
                try {
                    if (intent.hasExtra("overridden_viewer_context")) {
                        interfaceC90984MoCjs = ((InterfaceC90234Iy) C273418w.A0D(this.A03)).Cjs((ViewerContext) intent.getParcelableExtra("overridden_viewer_context"));
                    } else {
                        interfaceC90984MoCjs = InterfaceC90984Mo.A01;
                    }
                } catch (Exception e) {
                    C273418w.A06(this.A02).softReport("cant_get_overriden_viewer_context", e);
                    interfaceC90984MoCjs = InterfaceC90984Mo.A01;
                }
            }
            try {
                A03(intent);
                interfaceC90984MoCjs.close();
                C02M.A00(-728494356);
            } finally {
            }
        } catch (Throwable th) {
            C02M.A00(-822116443);
            throw th;
        }
    }

    public void A02() {
        if (this instanceof CloakingDetectionService) {
            ((CloakingDetectionService) this).A00 = (C48694NKw) AbstractC272018e.A05(115147);
            return;
        }
        if (this instanceof NNAService) {
            NNAService nNAService = (NNAService) this;
            nNAService.A01 = AbstractC93744aC.A0F();
            nNAService.A00 = AbstractC93744aC.A0H();
            return;
        }
        if (!(this instanceof FbPushDataHandlerService)) {
            if (this instanceof LoginApprovalNotificationService) {
                ((LoginApprovalNotificationService) this).A00 = (ExecutorService) C272118f.A01(16421);
                return;
            }
            return;
        }
        FbPushDataHandlerService fbPushDataHandlerService = (FbPushDataHandlerService) this;
        C02M.A07("%s.onCreate", "FbPushDataHandlerService", 1262197820);
        try {
            AbstractC33001b8.A00(fbPushDataHandlerService);
            C117525fi c117525fi = (C117525fi) C272118f.A01(66320);
            C02M.A00(1398594403);
            fbPushDataHandlerService.A00 = c117525fi;
        } catch (Throwable th) {
            C02M.A00(624850327);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x00a5 A[EXC_TOP_SPLITTER, PHI: r13
      0x00a5: PHI (r13v6 java.lang.String) = (r13v2 java.lang.String), (r13v9 java.lang.String) binds: [B:26:0x0094, B:30:0x00a3] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x028d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(Intent intent) throws JSONException {
        int iA04;
        int i;
        int i2;
        Bundle extras;
        boolean zA1V;
        if (this instanceof CloakingDetectionService) {
            CloakingDetectionService cloakingDetectionService = (CloakingDetectionService) this;
            iA04 = C0DX.A04(-110835770);
            if (intent == null || intent.getAction() == null) {
                i = -908510557;
            } else if (C24750yX.areEqual(intent.getAction(), "CloakingDetectionService.ACTION_MAYBE_PARSE_HTML")) {
                O6D o6d = (O6D) intent.getSerializableExtra("data");
                if (o6d == null || o6d.originalUrl == null) {
                    i = -1128473949;
                } else {
                    FbUserSession fbUserSessionA0K = C18P.A0K();
                    C48694NKw c48694NKw = cloakingDetectionService.A00;
                    if (c48694NKw == null) {
                        th = AnonymousClass001.A0O();
                        i2 = 1063440896;
                        C0DX.A0A(i2, iA04);
                        throw th;
                    }
                    if (o6d.originalUrl != null) {
                        C48687NKk c48687NKk = (C48687NKk) c48694NKw.A07.get();
                        String str = o6d.originalUrl;
                        String str2 = o6d.simHash;
                        String str3 = o6d.simHashText;
                        String str4 = o6d.simHashDOM;
                        String string = o6d.trackingCodes;
                        NDG ndg = (NDG) c48694NKw.A06.get();
                        if (ndg.A01) {
                            zA1V = ndg.A00;
                        } else {
                            zA1V = C18N.A1V(C1DO.A09, ndg.A02, 36310314947510510L);
                            ndg.A00 = zA1V;
                            ndg.A01 = true;
                        }
                        boolean zA0Q = C24750yX.A0Q(0, fbUserSessionA0K, str);
                        SettableFuture settableFutureA0f = C18N.A0f();
                        if (zA1V) {
                            String string2 = null;
                            if (string != null) {
                                if (AbstractC18140lj.A0d(AbstractC93744aC.A0r(string), "[", false)) {
                                    try {
                                        string = new JSONArray(string).getString(0);
                                    } catch (JSONException unused) {
                                    }
                                    if (string != null) {
                                        try {
                                            JSONObject jSONObjectA18 = C18N.A18(string);
                                            if (jSONObjectA18.has("ad_id")) {
                                                string2 = jSONObjectA18.getString("ad_id");
                                            } else if (jSONObjectA18.has("adid")) {
                                                string2 = jSONObjectA18.getString("adid");
                                            }
                                        } catch (JSONException unused2) {
                                        }
                                    }
                                }
                            }
                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                            graphQlQueryParamSetA0U.A06("src_url", str);
                            graphQlQueryParamSetA0U.A06("ad_id", string2);
                            graphQlQueryParamSetA0U.A06("sim_hash", str2);
                            graphQlQueryParamSetA0U.A06("sim_hash_text", str3);
                            graphQlQueryParamSetA0U.A06("sim_hash_dom", str4);
                            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45866LlV.class, null, "CloakingSamplingQuery", null, "fbandroid", null, 650863815, 0, 3912533094L, 3912533094L, false, zA0Q));
                            c84793wtA0F.A0E = false;
                            c84793wtA0F.A0A(30);
                            c84793wtA0F.A0L = zA0Q;
                            C273418w.A0C(c48687NKk.A01).markerStart(48899108);
                            C273418w.A0J(c48687NKk.A00, new LGU(zA0Q ? 1 : 0, fbUserSessionA0K, c48687NKk, settableFutureA0f), AbstractC93744aC.A0T(fbUserSessionA0K, c84793wtA0F));
                        } else {
                            settableFutureA0f.set(C48687NKk.A00(1.0d, false));
                        }
                        C1E6.A0C(c48694NKw.A0A, new O54(2, cloakingDetectionService, fbUserSessionA0K, o6d, c48694NKw), settableFutureA0f);
                    }
                    i = -1195378823;
                }
            } else {
                i = -1195378823;
            }
            C0DX.A0A(i, iA04);
        }
        if (this instanceof NNAService) {
            NNAService nNAService = (NNAService) this;
            iA04 = C0DX.A04(460991960);
            AbstractC33001b8.A00(nNAService);
            if (intent != null) {
                try {
                    if (intent.getAction() != null) {
                        FbUserSession fbUserSessionA02 = C18O.A0C().A02();
                        if (AnonymousClass001.A1W("com.nokia.pushnotifications.intent.REGISTRATION", intent)) {
                            String stringExtra = intent.getStringExtra("error");
                            String stringExtra2 = intent.getStringExtra("registration_id");
                            String stringExtra3 = intent.getStringExtra("unregistered");
                            NyK nyK = nNAService.A05;
                            boolean zA1S = AnonymousClass001.A1S(stringExtra3);
                            C61612qq c61612qq = nyK.A01;
                            Context contextA00 = FbInjector.A00();
                            EnumC32161Yh enumC32161Yh = EnumC32161Yh.NNA;
                            C4G1 c4g1 = nyK.A02;
                            C32171Yi c32171Yi = nyK.A04;
                            C5JF c5jfA05 = c61612qq.A05(contextA00, c4g1, enumC32161Yh, c32171Yi);
                            if (zA1S) {
                                c32171Yi.A07();
                                c5jfA05.A02.A04();
                            } else {
                                c5jfA05.A04();
                                if (stringExtra != null) {
                                    c32171Yi.A07();
                                    C18960nH.A0B(NyK.class, "Registration error %s", stringExtra);
                                    if ("SERVICE_NOT_AVAILABLE".equals(stringExtra)) {
                                        Object systemService = nyK.A00.getSystemService("connectivity");
                                        Preconditions.checkNotNull(systemService);
                                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
                                        if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
                                            PendingIntent pendingIntent = (PendingIntent) NyK.A00(nyK, C0RG.A0C).getParcelableExtra("app");
                                            C5JF c5jfA052 = c61612qq.A05(FbInjector.A00(), c4g1, enumC32161Yh, c32171Yi);
                                            c5jfA052.A00.A01(pendingIntent, c5jfA052.A01.A00);
                                        }
                                    }
                                    c5jfA05.A08(stringExtra.toLowerCase(Locale.US), null);
                                } else {
                                    c32171Yi.A0A(fbUserSessionA02, stringExtra2, c32171Yi.A00());
                                    c5jfA05.A08("SUCCESS", null);
                                    c5jfA05.A05();
                                    nyK.A05.A09(fbUserSessionA02, nyK.A03, enumC32161Yh);
                                }
                            }
                        } else if (AnonymousClass001.A1W("com.nokia.pushnotifications.intent.RECEIVE", intent) && (extras = intent.getExtras()) != null) {
                            C0M4 c0m4 = nNAService.A01;
                            Preconditions.checkNotNull(c0m4);
                            AbstractC93754aD.A1A((InterfaceC17960lN) ECG.A0t(nNAService.A00), C18P.A0V(c0m4), nNAService.A03.A06);
                            String string3 = extras.getString("notification");
                            if (string3 != null) {
                                C0M4 c0m42 = nNAService.A01;
                                Preconditions.checkNotNull(c0m42);
                                AbstractC93754aD.A1A((InterfaceC17960lN) ECG.A0t(nNAService.A00), C18P.A0V(c0m42), nNAService.A03.A06);
                                PushInfraMetaData pushInfraMetaDataA01 = PushInfraMetaData.Companion.A01(intent);
                                C5G2 c5g2 = nNAService.A02;
                                EnumC110885Ia enumC110885Ia = EnumC110885Ia.A0F;
                                AbstractC93754aD.A1K(fbUserSessionA02, pushInfraMetaDataA01);
                                c5g2.A00(nNAService, AbstractC156357Uv.A00((C0Js) C273418w.A0D(c5g2.A01), enumC110885Ia, pushInfraMetaDataA01, null, string3, null, null, null), fbUserSessionA02);
                            } else {
                                C18960nH.A02(NNAService.class, "NNA payload missing or null");
                            }
                        }
                        nNAService.A04.A00.A00();
                        i = 1004683295;
                    } else {
                        nNAService.A04.A00.A00();
                        i = 1077456408;
                    }
                } catch (Throwable th) {
                    nNAService.A04.A00.A00();
                    C0DX.A0A(-1586814791, iA04);
                    throw th;
                }
            }
        } else if (this instanceof FbPushDataHandlerService) {
            FbPushDataHandlerService fbPushDataHandlerService = (FbPushDataHandlerService) this;
            iA04 = C0DX.A04(-1767474156);
            try {
                FbUserSession fbUserSessionA022 = ((C19p) C272118f.A01(66011)).A02();
                C117525fi c117525fi = fbPushDataHandlerService.A00;
                if (c117525fi == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A0A(1912095603, iA04);
                    throw illegalStateExceptionA0O;
                }
                c117525fi.A03(fbPushDataHandlerService, intent, fbUserSessionA022);
                if (intent != null) {
                    FirebaseInstanceIdReceiver.A02(intent);
                }
                i = 1261904444;
            } catch (Throwable th2) {
                th = th2;
                if (intent != null) {
                    FirebaseInstanceIdReceiver.A02(intent);
                }
                i2 = 1227182672;
            }
        } else {
            LoginApprovalNotificationService loginApprovalNotificationService = (LoginApprovalNotificationService) this;
            iA04 = C0DX.A04(-409265719);
            if (intent == null || intent.getExtras() == null) {
                i = -707735275;
            } else {
                Bundle extras2 = intent.getExtras();
                String string4 = extras2.getString("arg_action");
                boolean z = extras2.getBoolean("extra_show_toast", false);
                LoginApprovalNotificationData loginApprovalNotificationData = (LoginApprovalNotificationData) extras2.getParcelable("extra_login_approval_notification_data");
                if (AbstractC29281Ij.A0A(string4) || loginApprovalNotificationData == null) {
                    i = -1406716707;
                } else {
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, string4.equals("action_approve") ? "LOGIN_APPROVE" : "LOGIN_DENY", C18M.A00(238));
                    C06T.A00(c06tA0Q, loginApprovalNotificationData.A01, "datr");
                    C06T.A00(c06tA0Q, loginApprovalNotificationData.A03, "ip");
                    GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, loginApprovalNotificationData.A02, "device");
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                    C99824lL c99824lLA0C = ECJ.A0C(graphQlQueryParamSetA0E, new C84803wu(C45510Lf7.class, "LoginApprovalMutation", null, "input", "fbandroid", -611979940, 384, 1447381951L, 1447381951L, false, true));
                    C1OB c1obA02 = C1O9.A02(AbstractC93754aD.A0N(loginApprovalNotificationService));
                    AbstractC93734aB.A1N(c99824lLA0C, 1175389886361440L);
                    ListenableFuture listenableFutureA04 = c1obA02.A04(c99824lLA0C);
                    if (z) {
                        LFk lFkA00 = LFk.A00(loginApprovalNotificationService, 0);
                        ExecutorService executorService = loginApprovalNotificationService.A00;
                        Preconditions.checkNotNull(executorService);
                        C1E6.A0E(lFkA00, listenableFutureA04, executorService);
                    }
                    i = -1246871763;
                }
            }
        }
        C0DX.A0A(i, iA04);
    }

    @Override // p000X.InterfaceC058803j
    public Object B80(Object obj) {
        C24750yX.A0G(obj, 0);
        return this.A04.A00(obj);
    }

    @Override // p000X.C1Ee
    public void CmF(C4J4 c4j4) {
        C24750yX.A0G(c4j4, 0);
        ((C84163ve) C273418w.A0D(this.A01)).A01(c4j4);
    }

    @Override // p000X.InterfaceC058803j
    public void D3i(Object obj, Object obj2) {
        C24750yX.A0I(obj, obj2);
        this.A04.A01(obj, obj2);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources;
        Context contextA05 = AbstractC44810L6p.A05(this.A05);
        if (contextA05 != null && (resources = contextA05.getResources()) != null) {
            return resources;
        }
        Resources resources2 = super.getResources();
        C24750yX.A0C(resources2);
        return resources2;
    }

    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 2005901722);
        int iA04 = C0DX.A04(596406765);
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        this.A00 = qPLInstance;
        if (qPLInstance != null) {
            qPLInstance.markerStart(43712515, "class-name", AnonymousClass001.A0X(this));
            QuickPerformanceLogger quickPerformanceLogger = this.A00;
            if (quickPerformanceLogger == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            quickPerformanceLogger.markerPoint(43712515, "on-create");
        }
        C02M.A07("FbIntentService[%s].onCreate", AnonymousClass001.A0X(this), 240782936);
        try {
            super.onCreate();
            A02();
            C02M.A00(-1619491944);
            C0DX.A0A(-1182552075, iA04);
            AbstractC07770Ce.A02(-1897600546, iA00);
        } catch (Throwable th) {
            C02M.A00(162753536);
            C0DX.A0A(877227864, iA04);
            AbstractC07770Ce.A02(1189134329, iA00);
            throw th;
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(-1470632086);
        super.onDestroy();
        ((C84163ve) C273418w.A0D(this.A01)).A00();
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(43712515, (short) 2);
        }
        C0DX.A0A(1736288014, iA04);
        AbstractC058102y.A00(this);
    }
}
