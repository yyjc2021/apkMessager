package p000X;

import com.facebook.auth.credentials.UserTokenCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.DGWClientConfig;
import com.facebook.distribgw.client.msys.DgwNetworkSessionPluginImpl;
import com.facebook.distribgw.client.msys.DgwNotificationCallback;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messagingconnectivitylogger.mclbase.MessagingConnectivityLogger;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.realtime.common.appstate.AppStateGetter;

/* renamed from: X.1jU */
/* loaded from: classes2.dex */
public final class C37421jU implements C47M {
    public boolean A00;
    public final C273418w A04 = C273518x.A00(65867);
    public final C273418w A05 = C273518x.A00(16635);
    public final C273418w A02 = C273518x.A00(65939);
    public final C273418w A01 = C273518x.A00(66098);
    public final C273418w A03 = C273518x.A00(65868);

    @Override // p000X.C47M
    public void BpO() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C33351bn c33351bn = (C33351bn) this.A03.A00.get();
        C24750yX.A0G(fbUserSessionA06, 0);
        C0M4 c0m4 = c33351bn.A02.A00;
        if (((C1VZ) c0m4.get()).A00().enableFetchRegionHintFromWww) {
            if ((((InterfaceC17960lN) c33351bn.A01.A00.get()).now() - ((FbSharedPreferences) c33351bn.A04.A00.get()).AxM(C33351bn.A06, 0L)) / 3600000 >= ((C1VZ) c0m4.get()).A00().regionHintCacheTtlHours) {
                GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                C84783ws c84783ws = new C84783ws(C104024tk.class, null, "MessagingRegionQuery", null, "fbandroid", null, -1688089711, 0, 3537275709L, 3537275709L, false, true);
                c84783ws.A00 = graphQlQueryParamSet;
                C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
                C24750yX.A0F(c84793wtA00);
                C272118f.A01(16535);
                C1O9.A02(C28681Ft.A00()).ASc(new InterfaceC50456OTm() { // from class: X.4tp
                    @Override // p000X.InterfaceC50456OTm
                    public final void BUl(Throwable th) {
                        C18960nH.A0H("MessagingRegionHintHelper", "refreshRegionHint: GraphQL query in messaging-region-query.graphql failed", th);
                    }
                }, new EG3(fbUserSessionA06, c33351bn, 0), c84793wtA00, ((C1VQ) c33351bn.A03.A00.get()).A00());
            }
        }
    }

    @Override // p000X.C47M
    public void C9D(String str) {
        C24750yX.A0G(str, 0);
        DGWClientConfig dGWClientConfigA00 = ((C1VZ) this.A01.A00.get()).A00();
        if (dGWClientConfigA00.eagerStreamGroupEnabled) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            ((C1VQ) this.A02.A00.get()).A00().execute(new Runnable() { // from class: X.1jV
                public static final String __redex_internal_original_name = "DgwNetworkSessionInitListener$onInit$1";
                public final /* synthetic */ FbUserSession A00;
                public final /* synthetic */ DGWClientConfig A01;
                public final /* synthetic */ C37421jU A02;
                public final /* synthetic */ String A03;

                public RunnableC37431jV(FbUserSession fbUserSession2, DGWClientConfig dGWClientConfigA002, C37421jU this, String str2) {
                    str = str2;
                    c37421jU = this;
                    dGWClientConfig = dGWClientConfigA002;
                    fbUserSession = fbUserSession2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    UserTokenCredentials userTokenCredentials;
                    try {
                        String str2 = str;
                        C02M.A05(AbstractC10760Rg.A0Z("DGWInitListener", str2), -153918061);
                        C37421jU c37421jU = c37421jU;
                        AppStateGetter appStateGetter = ((C1XB) c37421jU.A05.A00.get()).A04;
                        C24750yX.A0C(appStateGetter);
                        if (!c37421jU.A00 || AbstractC18130li.A0V(str2, "onAppActive", false) || AbstractC18130li.A0V(str2, "onAppForegrounded", false) || appStateGetter.mAppForegroundStateGetter.isAppForegrounded() || ((dGWClientConfig.matchMqttWakeup && AbstractC18130li.A0V(str2, "dgwInitHelper", false)) || AbstractC18130li.A0V(str2, "push_notification:", false))) {
                            c37421jU.A00 = true;
                            if (appStateGetter.mAppNetworkStateGetter.isNetworkConnected() && (userTokenCredentials = (UserTokenCredentials) AbstractC272018e.A05(66273)) != null) {
                                FbUserSession fbUserSession2 = fbUserSession;
                                DGWClientConfig dGWClientConfig = dGWClientConfig;
                                C33161bP c33161bP = (C33161bP) c37421jU.A04.A00.get();
                                boolean z = dGWClientConfig.keepStreamGroupAliveAfterLastStream;
                                synchronized (c33161bP) {
                                    C24750yX.A0G(fbUserSession2, 0);
                                    try {
                                        C02M.A05("DGWNSPStartConnection", -942055619);
                                        AbstractC33361bp.A00();
                                        MessagingConnectivityLogger.Companion.A00();
                                        C1SO c1so = (C1SO) c33161bP.A02.A00.get();
                                        C24750yX.A0G(c1so, 0);
                                        DgwNotificationCallback.gListener = c1so;
                                        DgwNetworkSessionPluginImpl dgwNetworkSessionPluginImpl = c33161bP.A00;
                                        String str3 = userTokenCredentials.A00;
                                        C24750yX.A0C(str3);
                                        String str4 = userTokenCredentials.A01;
                                        C24750yX.A0C(str4);
                                        String strA00 = C33161bP.A00(fbUserSession2, c33161bP);
                                        if (strA00 == null) {
                                            strA00 = "";
                                        }
                                        dgwNetworkSessionPluginImpl.startConnectionForFbUser(str3, str4, z, false, strA00, str2);
                                        C02M.A00(-2028601649);
                                    } catch (Throwable th) {
                                        C02M.A00(857422251);
                                        throw th;
                                    }
                                }
                            }
                        }
                        C02M.A00(1115896536);
                    } catch (Throwable th2) {
                        C02M.A00(1851015366);
                        throw th2;
                    }
                }
            });
        }
    }
}
