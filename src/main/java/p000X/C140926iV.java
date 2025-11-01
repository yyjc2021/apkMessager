package p000X;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.UriMatcher;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.intent.thirdparty.NativeThirdPartyUriHelper$FbrpcIntent;
import com.facebook.messaging.linkhandling.plugins.broadcastchannelinvitelinkhandler.implementation.BroadcastChannelInviteLinkHandlerImplementation;
import com.facebook.messaging.linkhandling.plugins.broadcastchannelsdirectorylinkhandler.implementation.BroadcastChannelsDirectoryLinkHandler;
import com.facebook.messaging.linkhandling.plugins.facebookvideolinkhandler.implementation.FacebookVideosLinkHandler;
import com.facebook.messaging.linkhandling.plugins.facebookvideolinkhandler.implementation.videolinkhandlerhelper.VideoLinkHandlerHelper$SaveDashManifestWorker;
import com.facebook.messaging.linkhandling.plugins.facebookvideolinkhandler.implementation.videolinkhandlerhelper.VideoLinkHandlerHelperNotificationService;
import com.facebook.messaging.linkhandling.plugins.familycenterlinkhandler.implementation.FamilyCenterLinkHandler;
import com.facebook.messaging.linkhandling.plugins.twilightlinkhandler.implementation.TwilightLinkHandler;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.systrace.Systrace;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.6iV */
/* loaded from: classes4.dex */
public final class C140926iV {
    public static final List A0S;
    public static final List A0T;
    public static final Set A0U;
    public static final C273418w A0Q = AbstractC93734aB.A0b();
    public static final C273418w A0P = C273518x.A00(131089);
    public static final C273418w A0R = C273518x.A00(131090);
    public final C273418w A0G = C273518x.A00(3);
    public final C273418w A07 = C273518x.A00(65727);
    public final C273418w A0B = C273318u.A00(101283);
    public final C273418w A0C = C273318u.A00(99785);
    public final C273418w A0F = C273518x.A00(132553);
    public final C273418w A0D = C273318u.A00(132519);
    public final C273418w A0I = C273318u.A00(100028);
    public final C273418w A0M = C273518x.A00(16618);
    public final C273418w A0L = C273318u.A00(101208);
    public final C273418w A01 = C273518x.A00(16709);
    public final C273418w A02 = C273518x.A00(16816);
    public final C273418w A05 = C273318u.A00(98361);
    public final C273418w A08 = C273518x.A00(99678);
    public final C273418w A04 = C273518x.A00(99676);
    public final C273418w A0H = C273518x.A00(99679);
    public final C273418w A0E = C273518x.A00(99680);
    public final C273418w A00 = C273518x.A00(82950);
    public final C273418w A0A = AbstractC93754aD.A0Q(147634);
    public final C273418w A03 = C273518x.A00(16422);
    public final C273418w A0O = C273518x.A00(66024);
    public final C273418w A0K = C273518x.A00(69414);
    public final C273418w A09 = AbstractC93734aB.A0X();
    public final C273418w A06 = C273518x.A00(101211);
    public final C273418w A0N = C273518x.A00(99887);
    public final C273418w A0J = C273518x.A00(67777);

    static {
        ImmutableSet immutableSetA07 = ImmutableSet.A07("facebook.com", "www.facebook.com", "m.alpha.facebook.com", "www.m.alpha.facebook.com", "m.facebook.com", "www.alpha.facebook.com", new String[0]);
        C24750yX.A0C(immutableSetA07);
        A0U = immutableSetA07;
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) "com.facebook.katana", (Object) "com.facebook.wakizashi", (Object) "com.facebook.lite");
        C24750yX.A0C(immutableListM413of);
        A0S = immutableListM413of;
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) "com.facebook.katana", (Object) "com.facebook.wakizashi");
        C24750yX.A0C(immutableListM412of);
        A0T = immutableListM412of;
    }

    public static final Pif A00(Uri uri) {
        if (AbstractC33113FkC.A00(uri)) {
            return Pif.A02;
        }
        String host = uri.getHost();
        if (C24750yX.A0W(C33651cP.A1C, 1, C24750yX.A03(uri)) || A0U.contains(host)) {
            return Pif.A01;
        }
        return null;
    }

    public static final C5w7 A01(C140926iV c140926iV) {
        return (C5w7) C273418w.A0D(c140926iV.A0O);
    }

    public static final C45651zZ A02(C140926iV c140926iV) {
        return (C45651zZ) C273418w.A0D(c140926iV.A0J);
    }

    public static final G9P A03(C140926iV c140926iV) {
        return (G9P) C273418w.A0D(c140926iV.A0N);
    }

    public static final GDK A04(C140926iV c140926iV) {
        return (GDK) C273418w.A0D(c140926iV.A0L);
    }

    public static final C34421GQn A05(C140926iV c140926iV) {
        return (C34421GQn) C273418w.A0D(c140926iV.A0K);
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ListenableFuture A06(Context context, Uri uri, FbUserSession fbUserSession, Message message, ThreadKey threadKey, EnumC93794aH enumC93794aH) {
        boolean z;
        ListenableFuture c1fj;
        C34421GQn c34421GQnA05;
        String str;
        Integer num;
        C34421GQn c34421GQnA052 = A05(this);
        String strA08 = A08(message);
        c34421GQnA052.A04(strA08, "try_handle_web_url");
        if (uri != null) {
            z = true;
            if (!A0O(context, uri)) {
                C34113G6c c34113G6c = EnumC32458FLa.A00;
                if (c34113G6c.A00(uri) == EnumC32458FLa.A04) {
                    List<String> pathSegments = uri.getPathSegments();
                    if (pathSegments.size() >= 4) {
                        if (((InterfaceC15950gF) C273418w.A0D(this.A0I)).Bd4(context, new Uri.Builder().scheme("fb-messenger").authority("community").appendQueryParameter("group_id", C18N.A0w(pathSegments, 1)).appendQueryParameter("threadkey", AbstractC10760Rg.A0Z("GROUP:", C18N.A0w(pathSegments, 3))).appendQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE, "link_sharing").build())) {
                            A03(this).A00("LinkHandlingHelper", "tryHandleWebUrl CMThreadPermalink");
                            c34421GQnA05 = A05(this);
                            str = null;
                            num = C0RG.A0C;
                        }
                    }
                }
                A05(this).A04(A08(message), "try_open_iab");
                if (c34113G6c.A00(uri) == EnumC32458FLa.A0F) {
                    C0M4 c0m4 = A0Q.A00;
                    String strBGE = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).BGE(36881751754212644L, "");
                    int iA00 = C1Vd.A00(C7W6.A00, (InterfaceC88924Cq) c0m4.get(), 0);
                    ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).Ac4(36318801800870491L);
                    if (!GLV.A02(strBGE, uri.toString()) || iA00 != 1) {
                        ((GQO) AbstractC272018e.A05(69385)).A03(uri, fbUserSession);
                        C0M4 c0m42 = this.A0B.A00;
                        if (((GTB) c0m42.get()).A0F(context, uri, fbUserSession)) {
                            C34421GQn c34421GQnA053 = A05(this);
                            String strA082 = A08(message);
                            c34421GQnA053.A04(strA082, "handle_browser_open");
                            boolean zA05 = NQ1.A05(uri);
                            String strA00 = ECE.A00(540);
                            if (zA05) {
                                GDK gdkA04 = A04(this);
                                C0M4 c0m43 = gdkA04.A01.A00;
                                long jGenerateNewFlowId = ((UserFlowLogger) c0m43.get()).generateNewFlowId(5506720);
                                gdkA04.A00 = jGenerateNewFlowId;
                                C18O.A1I((UserFlowLogger) c0m43.get(), "handleBrowserOpen", jGenerateNewFlowId, false);
                                C0M4 c0m44 = this.A01.A00;
                                String str2 = "com.facebook.wakizashi";
                                if (((AbstractC18840mw) c0m44.get()).A01("com.facebook.wakizashi", 0) == null) {
                                    str2 = "com.facebook.katana";
                                    if (((AbstractC18840mw) c0m44.get()).A01("com.facebook.katana", 0) == null) {
                                        str2 = null;
                                    }
                                }
                                boolean z2 = ((C34162G9z) C273418w.A0D(this.A06)).A00(((FbUserSessionImpl) fbUserSession).A00).A05;
                                boolean z3 = str2 == null;
                                A04(this).A02(C0RG.A0j, jGenerateNewFlowId, z2);
                                A04(this).A02(C0RG.A0Y, jGenerateNewFlowId, z3);
                                if (!z3) {
                                    C0M4 c0m45 = A0P.A00;
                                    if (C18N.A1X((C4A5) c0m45.get(), 72340434814505990L) && (z2 || !C18N.A1X((C4A5) c0m45.get(), 72340434814571527L))) {
                                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                        GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, uri.toString(), "url"), graphQlQueryParamSetA0U, "request");
                                        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C7HX.class, null, "WebTriggerRetrievalQuery", null, "fbandroid", null, -857875274, 0, 3688838009L, 3688838009L, false, true)));
                                        if (str2 == null) {
                                            throw C18N.A0j();
                                        }
                                        H8F h8f = new H8F(fbUserSession, this, jGenerateNewFlowId);
                                        C1E5 c1e5 = C1E5.A01;
                                        C1E6.A0E(h8f, settableFutureA0T, c1e5);
                                        c1fj = C2AA.A02(new H7I(context, uri, fbUserSession, this, message, threadKey, enumC93794aH, str2, jGenerateNewFlowId), settableFutureA0T, c1e5);
                                    }
                                }
                                A04(this).A01(C0RG.A00, jGenerateNewFlowId);
                                ((GTB) c0m42.get()).A0C(context, uri, fbUserSession, message, threadKey, enumC93794aH);
                                A05(this).A06(strA082, strA00, "no_attempt");
                            } else {
                                A05(this).A06(strA082, strA00, "not_fb_uri");
                                A02(this).A09(C0RG.A0C);
                                ((GTB) c0m42.get()).A0C(context, uri, fbUserSession, message, threadKey, enumC93794aH);
                            }
                            c1fj = new C1FJ(true);
                        } else {
                            A05(this).A04(A08(message), "try_open_in_app_browser_for_facebook_url");
                            GTB gtb = (GTB) c0m42.get();
                            if (!NPS.A06(uri) && gtb.A0G(uri, fbUserSession) && NQ1.A05(uri) && C18N.A1X((InterfaceC90164Io) c0m4.get(), 36312999299979630L)) {
                                A02(this).A09(C0RG.A0C);
                                c1fj = C2AA.A01(new H7H(context, uri, fbUserSession, this, message, threadKey, enumC93794aH), ((C45611zV) C273418w.A0D(this.A05)).A0D(context, fbUserSession));
                            } else {
                                c1fj = new C1FJ(false);
                            }
                        }
                    }
                }
                return C2AA.A01(new H7C(context, uri, fbUserSession, this, message, enumC93794aH), c1fj);
            }
            A03(this).A00("LinkHandlingHelper", "tryHandleWebUrl MDotMe");
            c34421GQnA05 = A05(this);
            str = null;
            num = C0RG.A02;
            c34421GQnA05.A03(num, strA08, str, true);
        } else {
            z = false;
        }
        return new C1FJ(Boolean.valueOf(z));
    }

    private final String A07(Context context, Intent intent, PackageManager packageManager) {
        Object next;
        C08060Dl c08060DlA00 = GI2.A00(intent, context.getApplicationInfo(), packageManager);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = c08060DlA00.iterator();
        while (it.hasNext()) {
            String str = ((PackageItemInfo) it.next()).packageName;
            C24750yX.A0B(str);
            arrayListA0t.add(str);
        }
        Iterator it2 = A0S.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            String str2 = (String) next;
            if (((AbstractC18840mw) C273418w.A0D(this.A01)).A01(str2, 0) != null && arrayListA0t.contains(str2)) {
                break;
            }
        }
        return (String) next;
    }

    public static String A08(Message message) {
        if (message == null) {
            return null;
        }
        return message.A1f;
    }

    public static final String A09(Message message, boolean z) {
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        if (z) {
            return (String) message.A1B.get(C1295168c.class.getName());
        }
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null) {
            return null;
        }
        return Integer.valueOf(c118275hOA0y.getIntValue(1208616083)).toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:799:0x048d, code lost:
    
        r15 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:702:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:729:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:741:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:804:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:859:0x0608  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0A(Context context, Intent intent, Uri uri, FbUserSession fbUserSession, C140926iV c140926iV, Message message, EnumC93794aH enumC93794aH, String str) {
        boolean z;
        boolean z2;
        String stringExtra;
        Uri uri2;
        String strA08;
        String strAYw;
        String stringExtra2;
        Uri uriBuild;
        Object next;
        String str2;
        boolean z3;
        Number numberA0m;
        A03(c140926iV).A00("LinkHandlingHelper", "Start handleNonIABThirdPartyIntent");
        C273418w.A0G(c140926iV.A0A);
        intent.addFlags(268435456);
        PackageManager packageManager = context.getPackageManager();
        boolean zA0I = A0I(enumC93794aH);
        C34421GQn c34421GQnA05 = A05(c140926iV);
        String strA082 = A08(message);
        c34421GQnA05.A04(strA082, "handle_non_iab_third_party_intent");
        if (packageManager != null) {
            z = intent.resolveActivity(packageManager) != null;
        }
        boolean z4 = false;
        if (uri != null) {
            if (C24750yX.A0W(C33651cP.A1C, 1, C24750yX.A03(uri))) {
                z4 = true;
            }
        }
        A05(c140926iV).A07(strA082, "is_native_intent_resolvable", z);
        A05(c140926iV).A07(strA082, "is_fb_deeplink", z4);
        A05(c140926iV).A07(strA082, "is_fb_web_url", C0CU.A03(uri));
        A05(c140926iV).A07(strA082, "is_fb_shim_url", C0CU.A06(uri));
        C34421GQn c34421GQnA052 = A05(c140926iV);
        int i = Build.VERSION.SDK_INT;
        if (strA082 != null && (numberA0m = C18N.A0m(strA082, c34421GQnA052.A01)) != null) {
            C34421GQn.A00(c34421GQnA052).markerAnnotate(268767160, numberA0m.intValue(), "sdk_version", i);
        }
        if (!z) {
            A03(c140926iV).A00("LinkHandlingHelper", "Start showOpenLinkFailureToast.");
            A05(c140926iV).A03(null, A08(message), "handle_non_iab_third_party_intent_failed", false);
            A02(c140926iV).A06();
            ((C1CI) C272118f.A01(16424)).A06(new RunnableC36066HDi(context, c140926iV, C24750yX.A03(intent)));
            return;
        }
        C0M4 c0m4 = c140926iV.A02.A00;
        C55872ea c55872ea = (C55872ea) c0m4.get();
        synchronized (c55872ea) {
            C672332t c672332t = c55872ea.A00;
            if (c672332t != null) {
                z2 = c672332t.A0P;
            }
        }
        if (z2) {
            String dataString = intent.getDataString();
            if (C18N.A1X(AbstractC93744aC.A0L(A0Q), 2342157606242558540L)) {
                C55872ea c55872ea2 = (C55872ea) c0m4.get();
                synchronized (c55872ea2) {
                    C672332t c672332t2 = c55872ea2.A00;
                    if (c672332t2 != null && dataString != null) {
                        c672332t2.A0K = dataString;
                    }
                }
            }
            ((C55872ea) c0m4.get()).A0C();
        } else if (intent.getData() != null) {
            Uri data = intent.getData();
            if ("fb.gg".equals(data != null ? data.getAuthority() : null)) {
            }
        }
        if (EnumC93794aH.A10 == enumC93794aH || EnumC93794aH.A0f == enumC93794aH || EnumC93794aH.A1T == enumC93794aH) {
            NPS nps = (NPS) C273418w.A0D(c140926iV.A0F);
            C273418w c273418w = c140926iV.A0M;
            C205439or c205439or = (C205439or) nps.A01.get();
            if (intent instanceof NativeThirdPartyUriHelper$FbrpcIntent) {
                Activity activity = (Activity) AnonymousClass039.A00(context, Activity.class);
                if (activity != null) {
                    C0M4 c0m42 = c205439or.A00;
                    ImmutableMap.Builder builderA0O = C18O.A0O();
                    builderA0O.put("dest_type", C18M.A00(409));
                    ImmutableMap immutableMapBuild = builderA0O.build();
                    ((C1SJ) C273418w.A0D(c273418w)).A08(activity, fbUserSession, null, null, null, immutableMapBuild);
                    ((C35221fa) c0m42.get()).A0A(immutableMapBuild);
                    ((C35221fa) c0m42.get()).A05("leaving_app");
                }
                NativeThirdPartyUriHelper$FbrpcIntent nativeThirdPartyUriHelper$FbrpcIntent = (NativeThirdPartyUriHelper$FbrpcIntent) intent;
                C2R7 c2r7 = new C2R7("open_application");
                long longExtra = nativeThirdPartyUriHelper$FbrpcIntent.getLongExtra("app_id", 0L);
                if (longExtra != 0) {
                    c2r7.A0E(C18M.A00(33), "fbobj");
                    c2r7.A0E("pigeon_reserved_keyword_obj_id", Long.toString(longExtra));
                    c2r7.A0D("app_id", longExtra);
                }
                String stringExtra3 = nativeThirdPartyUriHelper$FbrpcIntent.getStringExtra("unit_type");
                if (stringExtra3 != null) {
                    c2r7.A0E("unit_type", stringExtra3);
                }
                String strA00 = AbstractC76793hO.A00(22);
                String stringExtra4 = nativeThirdPartyUriHelper$FbrpcIntent.getStringExtra(strA00);
                if (stringExtra4 != null) {
                    c2r7.A0E(strA00, stringExtra4);
                }
                String stringExtra5 = nativeThirdPartyUriHelper$FbrpcIntent.getStringExtra("is_app_link");
                if (stringExtra5 != null) {
                    c2r7.A0E("is_app_link", stringExtra5);
                }
                String stringExtra6 = nativeThirdPartyUriHelper$FbrpcIntent.getStringExtra("ref");
                if (stringExtra6 != null) {
                    c2r7.A0E("pigeon_reserved_keyword_module", stringExtra6);
                }
                if (nativeThirdPartyUriHelper$FbrpcIntent.getBooleanExtra("extra_direct_installs_enabled", false)) {
                    c2r7.A0G("direct_install_intent", true);
                }
                String stringExtra7 = nativeThirdPartyUriHelper$FbrpcIntent.getStringExtra("native_template_url_extras");
                if (stringExtra7 != null) {
                    C2L6 c2l6A0v = AbstractC93734aB.A0v();
                    c2l6A0v.A0r("tracking", stringExtra7);
                    c2r7.A09(c2l6A0v, "tracking");
                }
                c2r7.A0E("target", intent.hasExtra("access_token") ? "app" : "market");
                if (intent.hasExtra("outbound_click_comment_id") && (stringExtra2 = intent.getStringExtra("outbound_click_comment_id")) != null) {
                    c2r7.A0E("outbound_click_comment_id", stringExtra2);
                }
                String dataString2 = intent.getDataString();
                if (C18N.A1X(C1CO.A08(), 36325776828488450L) && nativeThirdPartyUriHelper$FbrpcIntent.A00 != null && nativeThirdPartyUriHelper$FbrpcIntent.getBooleanExtra("extra_fallback_intent", false)) {
                    String queryParameter = nativeThirdPartyUriHelper$FbrpcIntent.A00.getQueryParameter(AbstractC76793hO.A00(227));
                    if (AbstractC156067Ts.A00(C7b6.A00(queryParameter)) && queryParameter != null) {
                        dataString2 = queryParameter;
                    }
                    c2r7.A0E("dest_uri", dataString2);
                    String strA002 = C18M.A00(333);
                    stringExtra = intent.getStringExtra(strA002);
                    if (stringExtra != null) {
                    }
                    uri2 = nativeThirdPartyUriHelper$FbrpcIntent.A00;
                    if (uri2 == null) {
                    }
                } else {
                    if (dataString2 != null) {
                        c2r7.A0E("dest_uri", dataString2);
                    }
                    String strA0022 = C18M.A00(333);
                    stringExtra = intent.getStringExtra(strA0022);
                    if (stringExtra != null) {
                        c2r7.A0E(strA0022, stringExtra);
                    }
                    uri2 = nativeThirdPartyUriHelper$FbrpcIntent.A00;
                    if (uri2 == null) {
                        C2L6 c2l6A0v2 = AbstractC93734aB.A0v();
                        String encodedQuery = uri2.getEncodedQuery();
                        if (encodedQuery != null) {
                            int i2 = 0;
                            while (true) {
                                int length = encodedQuery.length();
                                if (i2 >= length) {
                                    break;
                                }
                                int iIndexOf = encodedQuery.indexOf(38, i2);
                                if (iIndexOf == -1) {
                                    iIndexOf = length;
                                }
                                int iIndexOf2 = encodedQuery.indexOf(61, i2);
                                if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                                    iIndexOf2 = iIndexOf;
                                }
                                int i3 = iIndexOf2 + 1;
                                if (i2 < iIndexOf2) {
                                    String strDecode = Uri.decode(encodedQuery.substring(i2, iIndexOf2));
                                    String strDecode2 = i3 < iIndexOf ? Uri.decode(encodedQuery.substring(i3, iIndexOf)) : "";
                                    if (strDecode != null) {
                                        c2l6A0v2.A0r(strDecode, strDecode2);
                                    }
                                }
                                i2 = iIndexOf + 1;
                            }
                        }
                        c2r7.A09(c2l6A0v2, "fbrpc");
                        String queryParameter2 = uri2.getQueryParameter("has_app_link");
                        if (!TextUtils.isEmpty(queryParameter2)) {
                            c2r7.A0E("has_app_link", queryParameter2);
                            strA08 = c2r7.A08("pigeon_reserved_keyword_module");
                            if (strA08 != null) {
                                strA08 = null;
                            } else if (strA08.equals("nf") || strA08.equals("feed")) {
                                strA08 = "native_newsfeed";
                            } else if (strA08.equals("bookmark")) {
                                strA08 = "sidebar_menu";
                            }
                            c2r7.A0E("pigeon_reserved_keyword_module", strA08);
                            if (c2r7.A08("pigeon_reserved_keyword_module") == null) {
                                if (!(context instanceof InterfaceC83863v3) || (strAYw = ((InterfaceC83863v3) context).AYw()) == null) {
                                    strAYw = XplatRemoteAsset.UNKNOWN;
                                }
                                c2r7.A0E("pigeon_reserved_keyword_module", strAYw);
                            }
                            C1SJ c1sj = (C1SJ) C273418w.A0D(c273418w);
                            c2r7.A01 = C18P.A0D(c1sj.A0F);
                            if (context instanceof Activity) {
                                c2r7.A0E(C18M.A00(15), ((C24S) c1sj.A0J.get()).A00(context));
                            }
                            C55992em.A00((C35291fi) c1sj.A0O.get()).A00.Bf6(c2r7);
                        }
                    } else {
                        strA08 = c2r7.A08("pigeon_reserved_keyword_module");
                        if (strA08 != null) {
                        }
                        c2r7.A0E("pigeon_reserved_keyword_module", strA08);
                        if (c2r7.A08("pigeon_reserved_keyword_module") == null) {
                        }
                        C1SJ c1sj2 = (C1SJ) C273418w.A0D(c273418w);
                        c2r7.A01 = C18P.A0D(c1sj2.A0F);
                        if (context instanceof Activity) {
                        }
                        C55992em.A00((C35291fi) c1sj2.A0O.get()).A00.Bf6(c2r7);
                    }
                }
            }
        }
        if (!z4) {
            if (i <= 30) {
                if ((c140926iV.A07(context, intent, packageManager) != null && C18N.A1X((C4A5) C273418w.A0D(A0P), 72340434814440453L)) || !AbstractC33133FkW.A00(context, intent, packageManager)) {
                    if (c140926iV.A07(context, intent, packageManager) != null && C18N.A1X((C4A5) C273418w.A0D(A0P), 72340434814440453L)) {
                        A05(c140926iV).A04(strA082, "launch_FB_app_bypass_same_key_for_below_api_30");
                        intent.setPackage(c140926iV.A07(context, intent, packageManager));
                        if (str != null) {
                            C7Zk.A01(intent, str);
                        }
                        boolean zA0B = ((C10E) ((C06I) C273418w.A0D(c140926iV.A0G)).A01.get()).A0B(context, intent);
                        str2 = zA0B ? null : "launch_FB_app_bypass_same_key_for_below_api_30_failed";
                        A05(c140926iV).A03(C0RG.A00, strA082, str2, zA0B);
                        C45651zZ c45651zZA02 = A02(c140926iV);
                        if (zA0B) {
                            c45651zZA02.A08();
                        } else {
                            c45651zZA02.A06();
                        }
                        G9P g9pA03 = A03(c140926iV);
                        if (str2 == null) {
                            str2 = "below_api_30_success";
                        }
                        g9pA03.A00("LinkHandlingHelper", AbstractC10760Rg.A0Z("handleNonIABThirdPartyIntent launchActivity ", str2));
                        return;
                    }
                }
            }
            if (message != null && message.A09 != null) {
                c140926iV.A0N(intent, uri, fbUserSession, message, C18O.A1W(enumC93794aH, EnumC93794aH.A0i));
            }
            Integer num = C0RG.A04;
            C08060Dl c08060DlA00 = GI2.A00(intent, context.getApplicationInfo(), packageManager);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = c08060DlA00.iterator();
            while (it.hasNext()) {
                String str3 = ((PackageItemInfo) it.next()).packageName;
                C24750yX.A0B(str3);
                arrayListA0t.add(str3);
            }
            Iterator it2 = (C18N.A1V(C1DO.A0A, C1CO.A03(), 72339915124313671L) ? A0T : A0S).iterator();
            while (true) {
                next = null;
                if (!it2.hasNext()) {
                    break;
                }
                next = it2.next();
                String str4 = (String) next;
                if (((AbstractC18840mw) C273418w.A0D(c140926iV.A01)).A01(str4, 0) != null && arrayListA0t.contains(str4)) {
                    break;
                }
            }
            String str5 = (String) next;
            if (str5 != null) {
                Iterator it3 = A0T.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next2 = it3.next();
                    String str6 = (String) next2;
                    if (((AbstractC18840mw) C273418w.A0D(c140926iV.A01)).A01(str6, 0) != null && arrayListA0t.contains(str6)) {
                        z3 = true;
                        if (next2 == null) {
                            break;
                        }
                    }
                }
                if (((AbstractC18840mw) C273418w.A0D(c140926iV.A01)).A01("com.facebook.lite", 0) != null) {
                    boolean z5 = arrayListA0t.contains("com.facebook.lite");
                    if ((!z3 || !z5 || !C18N.A1X(C1CO.A03(), 72339915124641353L)) && i > 30 && C18N.A1X(C1CO.A03(), 72339915123920452L)) {
                        intent.setPackage(str5);
                        num = str5.equals("com.facebook.lite") ? C0RG.A0B : C0RG.A00;
                    }
                }
            }
            if (str != null) {
                C7Zk.A01(intent, str);
            }
            A02(c140926iV).A09(C0RG.A0j);
            boolean zA0B2 = ((C10E) ((C06I) C273418w.A0D(c140926iV.A0G)).A01.get()).A0B(context, intent);
            str2 = zA0B2 ? null : "launch_external_app_messenger_failed";
            A05(c140926iV).A03(num, strA082, str2, zA0B2);
            C45651zZ c45651zZA022 = A02(c140926iV);
            if (zA0B2) {
                c45651zZA022.A08();
            } else {
                c45651zZA022.A06();
            }
            G9P g9pA032 = A03(c140926iV);
            if (str2 == null) {
                str2 = "launch_external_app_success";
            }
            g9pA032.A00("LinkHandlingHelper", AbstractC10760Rg.A0Z("handleNonIABThirdPartyIntent launchActivity ", str2));
            if (zA0I) {
                A01(c140926iV).A0G(context, intent, message);
                return;
            }
            return;
        }
        A05(c140926iV).A04(strA082, "open_fb_url_when_user_matched");
        C45611zV c45611zV = (C45611zV) C273418w.A0D(c140926iV.A05);
        Integer num2 = C0RG.A02;
        if (message == null || message.A09 == null) {
            uriBuild = uri;
        } else {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.appendQueryParameter("from_xma_click", ConstantsKt.CAMERA_ID_BACK);
            boolean zA1W = C18O.A1W(enumC93794aH, EnumC93794aH.A0i);
            if (C18N.A1X(AbstractC93744aC.A0L(A0Q), 36318230570481274L) && A0I(enumC93794aH)) {
                A01(c140926iV);
                builderBuildUpon.appendQueryParameter("xma_click_id", C5w7.A07);
            }
            if (zA1W) {
                builderBuildUpon.appendQueryParameter("is_e2ee", "true");
            }
            if (A0F(uri)) {
                builderBuildUpon.appendQueryParameter("is_fb_content", "true");
            }
            if (A0H(message)) {
                builderBuildUpon.appendQueryParameter("is_xma_forwarded", "true");
            }
            builderBuildUpon.appendQueryParameter("xma_message_sent_time", String.valueOf(message.A05));
            builderBuildUpon.appendQueryParameter("msgr_navigation_chain", ((C55592e6) AbstractC29061Hl.A06(fbUserSession, 65831)).A0A());
            builderBuildUpon.appendQueryParameter("xma_content_type", A09(message, zA1W));
            uriBuild = builderBuildUpon.build();
            C24750yX.A0C(uriBuild);
        }
        C1E6.A0D(new H8Y(context, intent, uri, fbUserSession, c140926iV, message, zA0I), c45611zV.A0C(context, uriBuild, null, fbUserSession, num2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x01f1  */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v13, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.AbstractCollection, java.util.HashSet] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0B(Context context, Uri uri, FbUserSession fbUserSession, C140926iV c140926iV, Message message, ThreadKey threadKey, EnumC93794aH enumC93794aH, String str) throws JSONException, PackageManager.NameNotFoundException {
        boolean z;
        Uri uriA00;
        boolean z2;
        ?? A02;
        ComponentName componentNameResolveActivity;
        String packageName;
        C34421GQn c34421GQnA05 = A05(c140926iV);
        String strA08 = A08(message);
        c34421GQnA05.A04(strA08, "open_third_party_uri");
        C0M4 c0m4 = c140926iV.A0F.A00;
        Intent intentA07 = ((NPS) c0m4.get()).A07(context, uri);
        PackageManager packageManager = context.getPackageManager();
        boolean z3 = false;
        if (packageManager != null && (A02 = NPS.A02(uri)) != 0 && intentA07 != null && (componentNameResolveActivity = intentA07.resolveActivity(packageManager)) != null && (packageName = componentNameResolveActivity.getPackageName()) != null) {
            boolean zEquals = packageName.equals("com.facebook.orca");
            String scheme = A02.getScheme();
            if ("https".equals(scheme) || "http".equals(scheme)) {
                boolean z4 = A0G(A02) ? false : true;
                if (zEquals && z4) {
                    z3 = true;
                }
                A05(c140926iV).A07(A08(message), "is_target_app_and_uri_mismatched", z3);
            }
        }
        boolean zIsHierarchical = uri.isHierarchical();
        PackageManager packageManager2 = A02;
        if (!zIsHierarchical) {
            C18960nH.A0N("LinkHandlingHelper", "uri is not hierarchical: %s", uri);
            packageManager2 = "LinkHandlingHelper";
        }
        NPS nps = (NPS) c0m4.get();
        if (NPS.A05(uri)) {
            try {
                Uri uriA002 = C7b6.A00(uri.toString());
                ?? it = 0;
                PackageManager packageManager3 = packageManager2;
                if (uriA002 != null) {
                    ?? A0x = AnonymousClass001.A0x();
                    C1BN.A0B();
                    C35291fi c35291fi = (C35291fi) nps.A02.get();
                    String queryParameter = uriA002.getQueryParameter(AbstractC44809L6o.A00(327));
                    if (!TextUtils.isEmpty(queryParameter)) {
                        try {
                            JSONArray jSONArray = C18N.A18(queryParameter).getJSONArray("android");
                            ArrayList arrayListA0u = AnonymousClass001.A0u(jSONArray.length());
                            for (int i = 0; i < jSONArray.length(); i++) {
                                arrayListA0u.add(NLU.A00(jSONArray.getJSONObject(i)));
                            }
                            Iterator it2 = arrayListA0u.iterator();
                            while (it2.hasNext()) {
                                NLU nlu = (NLU) it2.next();
                                boolean zA00 = AbstractC14510di.A00(AbstractC48449N5o.A00(nlu.A02));
                                boolean zA002 = AbstractC14510di.A00(AbstractC48449N5o.A00(nlu.A05));
                                boolean zA003 = AbstractC14510di.A00(AbstractC48449N5o.A00(nlu.A03));
                                boolean zA02 = AbstractC17990lQ.A02(C7b6.A00(nlu.A02));
                                boolean zA022 = AbstractC17990lQ.A02(C7b6.A00(nlu.A05));
                                boolean zA023 = AbstractC17990lQ.A02(C7b6.A00(nlu.A03));
                                if (zA00 || zA002 || zA003) {
                                    if (!zA02 && !zA023 && !zA022) {
                                        AbstractC48449N5o.A01(c35291fi, nlu);
                                    }
                                    if (zA00 && !zA02) {
                                        nlu.A02 = null;
                                    }
                                    if (zA002 && !zA022) {
                                        nlu.A05 = null;
                                    }
                                    if (zA003 && !zA023) {
                                        nlu.A03 = null;
                                    }
                                }
                            }
                            if (!arrayListA0u.isEmpty()) {
                                Iterator it3 = arrayListA0u.iterator();
                                while (it3.hasNext()) {
                                    NLU nlu2 = (NLU) it3.next();
                                    if (!TextUtils.isEmpty(nlu2.A06)) {
                                        A0x.add(nlu2.A06);
                                    }
                                }
                            }
                        } catch (Exception e) {
                            C18960nH.A05(AbstractC48449N5o.class, "Error parsing appsites", e);
                        }
                    }
                    if (A0x.isEmpty() && (uriA00 = C7b6.A00(uriA002.getQueryParameter("market_uri"))) != null) {
                        String queryParameter2 = uriA00.getQueryParameter("id");
                        if (!TextUtils.isEmpty(queryParameter2)) {
                            A0x.add(queryParameter2);
                        }
                    }
                    if (A0x.isEmpty()) {
                        String queryParameter3 = uriA002.getQueryParameter("package_name");
                        if (!TextUtils.isEmpty(queryParameter3)) {
                            A0x.add(queryParameter3);
                        }
                    }
                    it = A0x;
                    packageManager3 = A0x;
                }
                z = false;
                if (it == 0 || (packageManager3 = context.getPackageManager()) == null) {
                    z = !z;
                } else {
                    it = it.iterator();
                }
                while (it.hasNext()) {
                    try {
                        packageManager3.getPackageInfo(AnonymousClass001.A0h(it), 1);
                        z = true;
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                z = !z;
            } catch (Exception unused2) {
                z = true;
            }
        } else {
            z = false;
        }
        c0m4.get();
        if (NPS.A06(uri)) {
            z2 = NPS.A05(uri);
        }
        A05(c140926iV).A07(strA08, "no_native_third_party_intent", AnonymousClass001.A1T(intentA07));
        A05(c140926iV).A07(strA08, "is_url_hierarchical", zIsHierarchical);
        A05(c140926iV).A07(strA08, "is_native_third_party_target_app_mismatched", z3);
        A05(c140926iV).A07(strA08, "should_native_third_party_uri_open_in_iab", z);
        A05(c140926iV).A07(strA08, "is_native_third_party_uri_open_and_can_open_in_iab", z2);
        if (intentA07 == null || z || z2 || z3) {
            Uri uriA02 = NPS.A02(uri);
            A05(c140926iV).A07(strA08, "is_native_third_party_uri_has_target_uri", uriA02 != null);
            if (intentA07 == null || z3) {
                A05(c140926iV).A04(strA08, "handle_native_third_party_uri_as_web_url");
                C1E6.A0D(new H8Z(context, uri, fbUserSession, c140926iV, message, enumC93794aH, str), c140926iV.A06(context, uriA02, fbUserSession, message, threadKey, enumC93794aH));
                return;
            }
        }
        A0A(context, intentA07, uri, fbUserSession, c140926iV, message, enumC93794aH, str);
    }

    public static final void A0C(Context context, Uri uri, FbUserSession fbUserSession, C140926iV c140926iV, Message message, ThreadKey threadKey, EnumC93794aH enumC93794aH, String str) {
        A03(c140926iV).A00("LinkHandlingHelper", "Start openWebUrl");
        ListenableFuture listenableFutureA06 = c140926iV.A06(context, uri, fbUserSession, message, threadKey, enumC93794aH);
        C273418w.A0J(c140926iV.A03, new C35948H8m(context, uri, fbUserSession, c140926iV, message, threadKey, enumC93794aH, str, 0), listenableFutureA06);
    }

    public static final void A0D(Context context, Uri uri, FbUserSession fbUserSession, C140926iV c140926iV, Message message, EnumC93794aH enumC93794aH, String str) {
        A05(c140926iV).A04(A08(message), "open_iab_handle_third_party_failed");
        C273418w.A0G(c140926iV.A0F);
        Intent intentA01 = NPS.A01(context, uri);
        intentA01.addCategory("android.intent.category.BROWSABLE");
        A0A(context, intentA01, uri, fbUserSession, c140926iV, message, enumC93794aH, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0E(Context context, Uri uri, C140926iV c140926iV, Message message, EnumC93794aH enumC93794aH) {
        G9P g9pA03;
        String str;
        String str2;
        Uri data;
        C0M4 c0m4 = A0Q.A00;
        String strBGE = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).BGE(36881751754212644L, "");
        int iA00 = C1Vd.A00(C7W6.A00, (InterfaceC88924Cq) c0m4.get(), 0);
        boolean zA1X = C18N.A1X((InterfaceC90164Io) c0m4.get(), 36318801800870491L);
        if (GLV.A02(strBGE, uri.toString())) {
            Intent intentAddCategory = AbstractC93734aB.A0D(uri).addCategory("android.intent.category.BROWSABLE");
            if (iA00 != 1 || (data = intentAddCategory.getData()) == null) {
                if (EnumC32458FLa.A00.A00(uri) == EnumC32458FLa.A06) {
                    if (((G9H) C273418w.A0D(c140926iV.A0C)).A00(context, uri)) {
                        if (message != null && message.A09 != null && A0I(enumC93794aH)) {
                            C5w7 c5w7A01 = A01(c140926iV);
                            C5w7.A0A(context, null, null, EnumC125855w8.XMA_REDIRECT_TO_EXTERNAL_APP, C1BN.A02(), c5w7A01, message, null, null, C5w7.A05(c5w7A01, message, null));
                        }
                        A02(c140926iV).A09(C0RG.A0N);
                        g9pA03 = A03(c140926iV);
                        str = "LinkHandlingHelper";
                        str2 = "messengerExtBrowserLauncher maybeOpenInExtBrowser success";
                    } else {
                        A03(c140926iV).A00("LinkHandlingHelper", "messengerExtBrowserLauncher maybeOpenInExtBrowser failed");
                    }
                }
                return false;
            }
            if (zA1X) {
                intentAddCategory.setData(GLV.A00(data, "messenger"));
            }
            if (AbstractC10200Or.A0B(context, intentAddCategory)) {
                g9pA03 = A03(c140926iV);
                str = "LinkHandlingHelper";
                str2 = "HorizonLinkLauncher launchExternalBrowser";
            }
        }
        g9pA03.A00(str, str2);
        return true;
    }

    public static final boolean A0F(Uri uri) {
        if (uri != null) {
            return (C0CU.A03(uri) && !C0CU.A06(uri)) || AbstractC17990lQ.A00(uri);
        }
        return false;
    }

    public static final boolean A0G(Uri uri) {
        return C0C4.A08(uri, "facebook.com") || C0C4.A08(uri, "messenger.com") || C0C4.A08(uri, "m.me") || C0C4.A08(uri, "threads.com") || C0C4.A08(uri, "threads.net") || C0C4.A08(uri, AnonymousClass000.A00(304)) || C0C4.A08(uri, AbstractC44809L6o.A00(163)) || C0C4.A08(uri, "wa.me") || C0C4.A08(uri, "meta.com") || C0C4.A08(uri, "fb.gg") || C0C4.A08(uri, "fb.me");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0H(Message message) {
        boolean z;
        boolean z2;
        String str;
        ImmutableMap immutableMap = message.A1B;
        if (!immutableMap.containsKey("action") || (str = (String) immutableMap.get("action")) == null) {
            z = false;
        } else {
            z = true;
            if (!C24750yX.A0W("copy", 1, str)) {
            }
        }
        Integer num = message.A1Q;
        if (num != null) {
            z2 = num == 3;
        }
        return z || z2 || message.A2B;
    }

    public static final boolean A0I(EnumC93794aH enumC93794aH) {
        if (enumC93794aH == EnumC93794aH.A0i) {
            return C18N.A1X(AbstractC93744aC.A0L(A0Q), 36318230571005565L);
        }
        return true;
    }

    private final void A0N(Intent intent, Uri uri, FbUserSession fbUserSession, Message message, boolean z) {
        if (message.A09 != null) {
            intent.putExtra("from_xma_click", true);
            intent.putExtra("is_e2ee", z);
            intent.putExtra("is_fb_content", A0F(uri));
            intent.putExtra("is_xma_forwarded", A0H(message));
            intent.putExtra("xma_message_sent_time", String.valueOf(message.A05));
            intent.putExtra("msgr_navigation_chain", ((C55592e6) AbstractC29061Hl.A06(fbUserSession, 65831)).A0A());
            intent.putExtra("xma_content_type", A09(message, z));
            if (C18N.A1X(AbstractC93744aC.A0L(A0Q), 36318230570481274L)) {
                A01(this);
                intent.putExtra("xma_click_id", C5w7.A07);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1368:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:1402:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:1455:0x04fa A[Catch: all -> 0x0e63, TRY_LEAVE, TryCatch #4 {all -> 0x0e63, blocks: (B:1414:0x0465, B:1416:0x0469, B:1436:0x04cc, B:1452:0x04f1, B:1449:0x04e7, B:1831:0x0d41, B:1832:0x0d44, B:1453:0x04f4, B:1455:0x04fa, B:1517:0x0620, B:1759:0x0c18, B:1822:0x0d25, B:1828:0x0d36, B:1518:0x0623, B:1520:0x0627, B:1540:0x0681, B:1556:0x06a3, B:1553:0x0699, B:1557:0x06a6, B:1559:0x06aa, B:1574:0x071f, B:1575:0x0722, B:1577:0x0726, B:1597:0x0780, B:1613:0x07a2, B:1610:0x0798, B:1614:0x07a5, B:1616:0x07a9, B:1635:0x0800, B:1636:0x0803, B:1638:0x0807, B:1660:0x089a, B:1676:0x08bc, B:1673:0x08b2, B:1677:0x08bf, B:1679:0x08c3, B:1762:0x0c22, B:1763:0x0c25, B:1765:0x0c29, B:1785:0x0c85, B:1801:0x0caa, B:1798:0x0c9d, B:1802:0x0cad, B:1804:0x0cb1, B:1820:0x0d1d, B:1824:0x0d2f, B:1417:0x0477, B:1419:0x047b, B:1421:0x0481, B:1435:0x04b7, B:1438:0x04d2, B:1439:0x04d6, B:1437:0x04cf, B:1422:0x0486, B:1424:0x048c, B:1426:0x0490, B:1427:0x0495, B:1433:0x04af, B:1430:0x049b, B:1432:0x04ac, B:1443:0x04dc, B:1444:0x04df, B:1446:0x04e1, B:1447:0x04e5, B:1639:0x0815, B:1641:0x0819, B:1643:0x081f, B:1657:0x0855, B:1659:0x0868, B:1662:0x089f, B:1663:0x08a3, B:1644:0x0824, B:1646:0x082a, B:1648:0x082e, B:1649:0x0833, B:1655:0x084d, B:1652:0x0839, B:1654:0x084a, B:1667:0x08a9, B:1668:0x08ac, B:1670:0x08ae, B:1671:0x08b0, B:1456:0x0505, B:1458:0x0515, B:1472:0x053e, B:1515:0x0618, B:1475:0x054c, B:1477:0x0555, B:1487:0x0579, B:1489:0x0586, B:1491:0x058c, B:1492:0x0593, B:1495:0x05a1, B:1496:0x05a9, B:1498:0x05af, B:1500:0x05b9, B:1502:0x05bd, B:1504:0x05c6, B:1507:0x05e3, B:1510:0x05f6, B:1512:0x05fc, B:1479:0x055b, B:1481:0x0564, B:1483:0x056a, B:1485:0x0573, B:1460:0x051b, B:1462:0x0524, B:1464:0x052a, B:1466:0x0533, B:1826:0x0d34, B:1560:0x06b5, B:1562:0x06c2, B:1572:0x0717, B:1564:0x06cb, B:1566:0x06d5, B:1568:0x06e6, B:1569:0x06ed, B:1617:0x07b4, B:1619:0x07be, B:1622:0x07d2, B:1624:0x07d8, B:1626:0x07de, B:1632:0x07f4, B:1628:0x07e5, B:1633:0x07f8, B:1680:0x08ce, B:1682:0x08ea, B:1685:0x091d, B:1686:0x0922, B:1688:0x092d, B:1689:0x0938, B:1692:0x095d, B:1694:0x096e, B:1697:0x0980, B:1700:0x099a, B:1701:0x09ad, B:1711:0x09f0, B:1713:0x0a00, B:1716:0x0a08, B:1717:0x0a22, B:1719:0x0a39, B:1721:0x0a3f, B:1724:0x0a47, B:1726:0x0a56, B:1727:0x0a58, B:1729:0x0a96, B:1746:0x0b6d, B:1747:0x0b6e, B:1749:0x0b79, B:1750:0x0bc2, B:1751:0x0bd6, B:1756:0x0c0f, B:1752:0x0bf5, B:1704:0x09c7, B:1706:0x09cd, B:1709:0x09e0, B:1805:0x0cbc, B:1807:0x0cc4, B:1808:0x0cc8, B:1810:0x0cce, B:1812:0x0cd9, B:1814:0x0cea, B:1818:0x0d15, B:1578:0x0734, B:1580:0x0738, B:1582:0x073e, B:1596:0x0774, B:1599:0x0785, B:1600:0x0789, B:1583:0x0743, B:1585:0x0749, B:1587:0x074d, B:1588:0x0752, B:1594:0x076c, B:1591:0x0758, B:1593:0x0769, B:1604:0x078f, B:1605:0x0792, B:1607:0x0794, B:1608:0x0796, B:1521:0x0635, B:1523:0x0639, B:1525:0x063f, B:1539:0x0675, B:1542:0x0686, B:1543:0x068a, B:1526:0x0644, B:1528:0x064a, B:1530:0x064e, B:1531:0x0653, B:1537:0x066d, B:1534:0x0659, B:1536:0x066a, B:1547:0x0690, B:1548:0x0693, B:1550:0x0695, B:1551:0x0697, B:1766:0x0c37, B:1768:0x0c3b, B:1770:0x0c41, B:1784:0x0c77, B:1787:0x0c8a, B:1788:0x0c8e, B:1771:0x0c46, B:1773:0x0c4c, B:1775:0x0c50, B:1776:0x0c55, B:1782:0x0c6f, B:1779:0x0c5b, B:1781:0x0c6c, B:1792:0x0c94, B:1793:0x0c97, B:1795:0x0c99, B:1796:0x0c9b), top: B:1888:0x0465, inners: #5, #10, #11, #28, #29, #31 }] */
    /* JADX WARN: Removed duplicated region for block: B:1518:0x0623 A[Catch: all -> 0x0e63, PHI: r5
      0x0623: PHI (r5v7 X.1YE) = (r5v6 boolean), (r5v50 ??) binds: [B:1454:0x04f8, B:1517:0x0620] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x0e63, blocks: (B:1414:0x0465, B:1416:0x0469, B:1436:0x04cc, B:1452:0x04f1, B:1449:0x04e7, B:1831:0x0d41, B:1832:0x0d44, B:1453:0x04f4, B:1455:0x04fa, B:1517:0x0620, B:1759:0x0c18, B:1822:0x0d25, B:1828:0x0d36, B:1518:0x0623, B:1520:0x0627, B:1540:0x0681, B:1556:0x06a3, B:1553:0x0699, B:1557:0x06a6, B:1559:0x06aa, B:1574:0x071f, B:1575:0x0722, B:1577:0x0726, B:1597:0x0780, B:1613:0x07a2, B:1610:0x0798, B:1614:0x07a5, B:1616:0x07a9, B:1635:0x0800, B:1636:0x0803, B:1638:0x0807, B:1660:0x089a, B:1676:0x08bc, B:1673:0x08b2, B:1677:0x08bf, B:1679:0x08c3, B:1762:0x0c22, B:1763:0x0c25, B:1765:0x0c29, B:1785:0x0c85, B:1801:0x0caa, B:1798:0x0c9d, B:1802:0x0cad, B:1804:0x0cb1, B:1820:0x0d1d, B:1824:0x0d2f, B:1417:0x0477, B:1419:0x047b, B:1421:0x0481, B:1435:0x04b7, B:1438:0x04d2, B:1439:0x04d6, B:1437:0x04cf, B:1422:0x0486, B:1424:0x048c, B:1426:0x0490, B:1427:0x0495, B:1433:0x04af, B:1430:0x049b, B:1432:0x04ac, B:1443:0x04dc, B:1444:0x04df, B:1446:0x04e1, B:1447:0x04e5, B:1639:0x0815, B:1641:0x0819, B:1643:0x081f, B:1657:0x0855, B:1659:0x0868, B:1662:0x089f, B:1663:0x08a3, B:1644:0x0824, B:1646:0x082a, B:1648:0x082e, B:1649:0x0833, B:1655:0x084d, B:1652:0x0839, B:1654:0x084a, B:1667:0x08a9, B:1668:0x08ac, B:1670:0x08ae, B:1671:0x08b0, B:1456:0x0505, B:1458:0x0515, B:1472:0x053e, B:1515:0x0618, B:1475:0x054c, B:1477:0x0555, B:1487:0x0579, B:1489:0x0586, B:1491:0x058c, B:1492:0x0593, B:1495:0x05a1, B:1496:0x05a9, B:1498:0x05af, B:1500:0x05b9, B:1502:0x05bd, B:1504:0x05c6, B:1507:0x05e3, B:1510:0x05f6, B:1512:0x05fc, B:1479:0x055b, B:1481:0x0564, B:1483:0x056a, B:1485:0x0573, B:1460:0x051b, B:1462:0x0524, B:1464:0x052a, B:1466:0x0533, B:1826:0x0d34, B:1560:0x06b5, B:1562:0x06c2, B:1572:0x0717, B:1564:0x06cb, B:1566:0x06d5, B:1568:0x06e6, B:1569:0x06ed, B:1617:0x07b4, B:1619:0x07be, B:1622:0x07d2, B:1624:0x07d8, B:1626:0x07de, B:1632:0x07f4, B:1628:0x07e5, B:1633:0x07f8, B:1680:0x08ce, B:1682:0x08ea, B:1685:0x091d, B:1686:0x0922, B:1688:0x092d, B:1689:0x0938, B:1692:0x095d, B:1694:0x096e, B:1697:0x0980, B:1700:0x099a, B:1701:0x09ad, B:1711:0x09f0, B:1713:0x0a00, B:1716:0x0a08, B:1717:0x0a22, B:1719:0x0a39, B:1721:0x0a3f, B:1724:0x0a47, B:1726:0x0a56, B:1727:0x0a58, B:1729:0x0a96, B:1746:0x0b6d, B:1747:0x0b6e, B:1749:0x0b79, B:1750:0x0bc2, B:1751:0x0bd6, B:1756:0x0c0f, B:1752:0x0bf5, B:1704:0x09c7, B:1706:0x09cd, B:1709:0x09e0, B:1805:0x0cbc, B:1807:0x0cc4, B:1808:0x0cc8, B:1810:0x0cce, B:1812:0x0cd9, B:1814:0x0cea, B:1818:0x0d15, B:1578:0x0734, B:1580:0x0738, B:1582:0x073e, B:1596:0x0774, B:1599:0x0785, B:1600:0x0789, B:1583:0x0743, B:1585:0x0749, B:1587:0x074d, B:1588:0x0752, B:1594:0x076c, B:1591:0x0758, B:1593:0x0769, B:1604:0x078f, B:1605:0x0792, B:1607:0x0794, B:1608:0x0796, B:1521:0x0635, B:1523:0x0639, B:1525:0x063f, B:1539:0x0675, B:1542:0x0686, B:1543:0x068a, B:1526:0x0644, B:1528:0x064a, B:1530:0x064e, B:1531:0x0653, B:1537:0x066d, B:1534:0x0659, B:1536:0x066a, B:1547:0x0690, B:1548:0x0693, B:1550:0x0695, B:1551:0x0697, B:1766:0x0c37, B:1768:0x0c3b, B:1770:0x0c41, B:1784:0x0c77, B:1787:0x0c8a, B:1788:0x0c8e, B:1771:0x0c46, B:1773:0x0c4c, B:1775:0x0c50, B:1776:0x0c55, B:1782:0x0c6f, B:1779:0x0c5b, B:1781:0x0c6c, B:1792:0x0c94, B:1793:0x0c97, B:1795:0x0c99, B:1796:0x0c9b), top: B:1888:0x0465, inners: #5, #10, #11, #28, #29, #31 }] */
    /* JADX WARN: Removed duplicated region for block: B:1557:0x06a6 A[Catch: all -> 0x0e63, PHI: r5
      0x06a6: PHI (r5v10 X.1YE) = (r5v86 X.1YE), (r5v87 X.1YE) binds: [B:1519:0x0625, B:1556:0x06a3] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x0e63, blocks: (B:1414:0x0465, B:1416:0x0469, B:1436:0x04cc, B:1452:0x04f1, B:1449:0x04e7, B:1831:0x0d41, B:1832:0x0d44, B:1453:0x04f4, B:1455:0x04fa, B:1517:0x0620, B:1759:0x0c18, B:1822:0x0d25, B:1828:0x0d36, B:1518:0x0623, B:1520:0x0627, B:1540:0x0681, B:1556:0x06a3, B:1553:0x0699, B:1557:0x06a6, B:1559:0x06aa, B:1574:0x071f, B:1575:0x0722, B:1577:0x0726, B:1597:0x0780, B:1613:0x07a2, B:1610:0x0798, B:1614:0x07a5, B:1616:0x07a9, B:1635:0x0800, B:1636:0x0803, B:1638:0x0807, B:1660:0x089a, B:1676:0x08bc, B:1673:0x08b2, B:1677:0x08bf, B:1679:0x08c3, B:1762:0x0c22, B:1763:0x0c25, B:1765:0x0c29, B:1785:0x0c85, B:1801:0x0caa, B:1798:0x0c9d, B:1802:0x0cad, B:1804:0x0cb1, B:1820:0x0d1d, B:1824:0x0d2f, B:1417:0x0477, B:1419:0x047b, B:1421:0x0481, B:1435:0x04b7, B:1438:0x04d2, B:1439:0x04d6, B:1437:0x04cf, B:1422:0x0486, B:1424:0x048c, B:1426:0x0490, B:1427:0x0495, B:1433:0x04af, B:1430:0x049b, B:1432:0x04ac, B:1443:0x04dc, B:1444:0x04df, B:1446:0x04e1, B:1447:0x04e5, B:1639:0x0815, B:1641:0x0819, B:1643:0x081f, B:1657:0x0855, B:1659:0x0868, B:1662:0x089f, B:1663:0x08a3, B:1644:0x0824, B:1646:0x082a, B:1648:0x082e, B:1649:0x0833, B:1655:0x084d, B:1652:0x0839, B:1654:0x084a, B:1667:0x08a9, B:1668:0x08ac, B:1670:0x08ae, B:1671:0x08b0, B:1456:0x0505, B:1458:0x0515, B:1472:0x053e, B:1515:0x0618, B:1475:0x054c, B:1477:0x0555, B:1487:0x0579, B:1489:0x0586, B:1491:0x058c, B:1492:0x0593, B:1495:0x05a1, B:1496:0x05a9, B:1498:0x05af, B:1500:0x05b9, B:1502:0x05bd, B:1504:0x05c6, B:1507:0x05e3, B:1510:0x05f6, B:1512:0x05fc, B:1479:0x055b, B:1481:0x0564, B:1483:0x056a, B:1485:0x0573, B:1460:0x051b, B:1462:0x0524, B:1464:0x052a, B:1466:0x0533, B:1826:0x0d34, B:1560:0x06b5, B:1562:0x06c2, B:1572:0x0717, B:1564:0x06cb, B:1566:0x06d5, B:1568:0x06e6, B:1569:0x06ed, B:1617:0x07b4, B:1619:0x07be, B:1622:0x07d2, B:1624:0x07d8, B:1626:0x07de, B:1632:0x07f4, B:1628:0x07e5, B:1633:0x07f8, B:1680:0x08ce, B:1682:0x08ea, B:1685:0x091d, B:1686:0x0922, B:1688:0x092d, B:1689:0x0938, B:1692:0x095d, B:1694:0x096e, B:1697:0x0980, B:1700:0x099a, B:1701:0x09ad, B:1711:0x09f0, B:1713:0x0a00, B:1716:0x0a08, B:1717:0x0a22, B:1719:0x0a39, B:1721:0x0a3f, B:1724:0x0a47, B:1726:0x0a56, B:1727:0x0a58, B:1729:0x0a96, B:1746:0x0b6d, B:1747:0x0b6e, B:1749:0x0b79, B:1750:0x0bc2, B:1751:0x0bd6, B:1756:0x0c0f, B:1752:0x0bf5, B:1704:0x09c7, B:1706:0x09cd, B:1709:0x09e0, B:1805:0x0cbc, B:1807:0x0cc4, B:1808:0x0cc8, B:1810:0x0cce, B:1812:0x0cd9, B:1814:0x0cea, B:1818:0x0d15, B:1578:0x0734, B:1580:0x0738, B:1582:0x073e, B:1596:0x0774, B:1599:0x0785, B:1600:0x0789, B:1583:0x0743, B:1585:0x0749, B:1587:0x074d, B:1588:0x0752, B:1594:0x076c, B:1591:0x0758, B:1593:0x0769, B:1604:0x078f, B:1605:0x0792, B:1607:0x0794, B:1608:0x0796, B:1521:0x0635, B:1523:0x0639, B:1525:0x063f, B:1539:0x0675, B:1542:0x0686, B:1543:0x068a, B:1526:0x0644, B:1528:0x064a, B:1530:0x064e, B:1531:0x0653, B:1537:0x066d, B:1534:0x0659, B:1536:0x066a, B:1547:0x0690, B:1548:0x0693, B:1550:0x0695, B:1551:0x0697, B:1766:0x0c37, B:1768:0x0c3b, B:1770:0x0c41, B:1784:0x0c77, B:1787:0x0c8a, B:1788:0x0c8e, B:1771:0x0c46, B:1773:0x0c4c, B:1775:0x0c50, B:1776:0x0c55, B:1782:0x0c6f, B:1779:0x0c5b, B:1781:0x0c6c, B:1792:0x0c94, B:1793:0x0c97, B:1795:0x0c99, B:1796:0x0c9b), top: B:1888:0x0465, inners: #5, #10, #11, #28, #29, #31 }] */
    /* JADX WARN: Removed duplicated region for block: B:1559:0x06aa A[Catch: all -> 0x0e63, TRY_LEAVE, TryCatch #4 {all -> 0x0e63, blocks: (B:1414:0x0465, B:1416:0x0469, B:1436:0x04cc, B:1452:0x04f1, B:1449:0x04e7, B:1831:0x0d41, B:1832:0x0d44, B:1453:0x04f4, B:1455:0x04fa, B:1517:0x0620, B:1759:0x0c18, B:1822:0x0d25, B:1828:0x0d36, B:1518:0x0623, B:1520:0x0627, B:1540:0x0681, B:1556:0x06a3, B:1553:0x0699, B:1557:0x06a6, B:1559:0x06aa, B:1574:0x071f, B:1575:0x0722, B:1577:0x0726, B:1597:0x0780, B:1613:0x07a2, B:1610:0x0798, B:1614:0x07a5, B:1616:0x07a9, B:1635:0x0800, B:1636:0x0803, B:1638:0x0807, B:1660:0x089a, B:1676:0x08bc, B:1673:0x08b2, B:1677:0x08bf, B:1679:0x08c3, B:1762:0x0c22, B:1763:0x0c25, B:1765:0x0c29, B:1785:0x0c85, B:1801:0x0caa, B:1798:0x0c9d, B:1802:0x0cad, B:1804:0x0cb1, B:1820:0x0d1d, B:1824:0x0d2f, B:1417:0x0477, B:1419:0x047b, B:1421:0x0481, B:1435:0x04b7, B:1438:0x04d2, B:1439:0x04d6, B:1437:0x04cf, B:1422:0x0486, B:1424:0x048c, B:1426:0x0490, B:1427:0x0495, B:1433:0x04af, B:1430:0x049b, B:1432:0x04ac, B:1443:0x04dc, B:1444:0x04df, B:1446:0x04e1, B:1447:0x04e5, B:1639:0x0815, B:1641:0x0819, B:1643:0x081f, B:1657:0x0855, B:1659:0x0868, B:1662:0x089f, B:1663:0x08a3, B:1644:0x0824, B:1646:0x082a, B:1648:0x082e, B:1649:0x0833, B:1655:0x084d, B:1652:0x0839, B:1654:0x084a, B:1667:0x08a9, B:1668:0x08ac, B:1670:0x08ae, B:1671:0x08b0, B:1456:0x0505, B:1458:0x0515, B:1472:0x053e, B:1515:0x0618, B:1475:0x054c, B:1477:0x0555, B:1487:0x0579, B:1489:0x0586, B:1491:0x058c, B:1492:0x0593, B:1495:0x05a1, B:1496:0x05a9, B:1498:0x05af, B:1500:0x05b9, B:1502:0x05bd, B:1504:0x05c6, B:1507:0x05e3, B:1510:0x05f6, B:1512:0x05fc, B:1479:0x055b, B:1481:0x0564, B:1483:0x056a, B:1485:0x0573, B:1460:0x051b, B:1462:0x0524, B:1464:0x052a, B:1466:0x0533, B:1826:0x0d34, B:1560:0x06b5, B:1562:0x06c2, B:1572:0x0717, B:1564:0x06cb, B:1566:0x06d5, B:1568:0x06e6, B:1569:0x06ed, B:1617:0x07b4, B:1619:0x07be, B:1622:0x07d2, B:1624:0x07d8, B:1626:0x07de, B:1632:0x07f4, B:1628:0x07e5, B:1633:0x07f8, B:1680:0x08ce, B:1682:0x08ea, B:1685:0x091d, B:1686:0x0922, B:1688:0x092d, B:1689:0x0938, B:1692:0x095d, B:1694:0x096e, B:1697:0x0980, B:1700:0x099a, B:1701:0x09ad, B:1711:0x09f0, B:1713:0x0a00, B:1716:0x0a08, B:1717:0x0a22, B:1719:0x0a39, B:1721:0x0a3f, B:1724:0x0a47, B:1726:0x0a56, B:1727:0x0a58, B:1729:0x0a96, B:1746:0x0b6d, B:1747:0x0b6e, B:1749:0x0b79, B:1750:0x0bc2, B:1751:0x0bd6, B:1756:0x0c0f, B:1752:0x0bf5, B:1704:0x09c7, B:1706:0x09cd, B:1709:0x09e0, B:1805:0x0cbc, B:1807:0x0cc4, B:1808:0x0cc8, B:1810:0x0cce, B:1812:0x0cd9, B:1814:0x0cea, B:1818:0x0d15, B:1578:0x0734, B:1580:0x0738, B:1582:0x073e, B:1596:0x0774, B:1599:0x0785, B:1600:0x0789, B:1583:0x0743, B:1585:0x0749, B:1587:0x074d, B:1588:0x0752, B:1594:0x076c, B:1591:0x0758, B:1593:0x0769, B:1604:0x078f, B:1605:0x0792, B:1607:0x0794, B:1608:0x0796, B:1521:0x0635, B:1523:0x0639, B:1525:0x063f, B:1539:0x0675, B:1542:0x0686, B:1543:0x068a, B:1526:0x0644, B:1528:0x064a, B:1530:0x064e, B:1531:0x0653, B:1537:0x066d, B:1534:0x0659, B:1536:0x066a, B:1547:0x0690, B:1548:0x0693, B:1550:0x0695, B:1551:0x0697, B:1766:0x0c37, B:1768:0x0c3b, B:1770:0x0c41, B:1784:0x0c77, B:1787:0x0c8a, B:1788:0x0c8e, B:1771:0x0c46, B:1773:0x0c4c, B:1775:0x0c50, B:1776:0x0c55, B:1782:0x0c6f, B:1779:0x0c5b, B:1781:0x0c6c, B:1792:0x0c94, B:1793:0x0c97, B:1795:0x0c99, B:1796:0x0c9b), top: B:1888:0x0465, inners: #5, #10, #11, #28, #29, #31 }] */
    /* JADX WARN: Removed duplicated region for block: B:1575:0x0722 A[Catch: all -> 0x0e63, PHI: r5
      0x0722: PHI (r5v11 X.1YE) = (r5v91 X.1YE), (r5v92 X.1YE) binds: [B:1558:0x06a8, B:1574:0x071f] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x0e63, blocks: (B:1414:0x0465, B:1416:0x0469, B:1436:0x04cc, B:1452:0x04f1, B:1449:0x04e7, B:1831:0x0d41, B:1832:0x0d44, B:1453:0x04f4, B:1455:0x04fa, B:1517:0x0620, B:1759:0x0c18, B:1822:0x0d25, B:1828:0x0d36, B:1518:0x0623, B:1520:0x0627, B:1540:0x0681, B:1556:0x06a3, B:1553:0x0699, B:1557:0x06a6, B:1559:0x06aa, B:1574:0x071f, B:1575:0x0722, B:1577:0x0726, B:1597:0x0780, B:1613:0x07a2, B:1610:0x0798, B:1614:0x07a5, B:1616:0x07a9, B:1635:0x0800, B:1636:0x0803, B:1638:0x0807, B:1660:0x089a, B:1676:0x08bc, B:1673:0x08b2, B:1677:0x08bf, B:1679:0x08c3, B:1762:0x0c22, B:1763:0x0c25, B:1765:0x0c29, B:1785:0x0c85, B:1801:0x0caa, B:1798:0x0c9d, B:1802:0x0cad, B:1804:0x0cb1, B:1820:0x0d1d, B:1824:0x0d2f, B:1417:0x0477, B:1419:0x047b, B:1421:0x0481, B:1435:0x04b7, B:1438:0x04d2, B:1439:0x04d6, B:1437:0x04cf, B:1422:0x0486, B:1424:0x048c, B:1426:0x0490, B:1427:0x0495, B:1433:0x04af, B:1430:0x049b, B:1432:0x04ac, B:1443:0x04dc, B:1444:0x04df, B:1446:0x04e1, B:1447:0x04e5, B:1639:0x0815, B:1641:0x0819, B:1643:0x081f, B:1657:0x0855, B:1659:0x0868, B:1662:0x089f, B:1663:0x08a3, B:1644:0x0824, B:1646:0x082a, B:1648:0x082e, B:1649:0x0833, B:1655:0x084d, B:1652:0x0839, B:1654:0x084a, B:1667:0x08a9, B:1668:0x08ac, B:1670:0x08ae, B:1671:0x08b0, B:1456:0x0505, B:1458:0x0515, B:1472:0x053e, B:1515:0x0618, B:1475:0x054c, B:1477:0x0555, B:1487:0x0579, B:1489:0x0586, B:1491:0x058c, B:1492:0x0593, B:1495:0x05a1, B:1496:0x05a9, B:1498:0x05af, B:1500:0x05b9, B:1502:0x05bd, B:1504:0x05c6, B:1507:0x05e3, B:1510:0x05f6, B:1512:0x05fc, B:1479:0x055b, B:1481:0x0564, B:1483:0x056a, B:1485:0x0573, B:1460:0x051b, B:1462:0x0524, B:1464:0x052a, B:1466:0x0533, B:1826:0x0d34, B:1560:0x06b5, B:1562:0x06c2, B:1572:0x0717, B:1564:0x06cb, B:1566:0x06d5, B:1568:0x06e6, B:1569:0x06ed, B:1617:0x07b4, B:1619:0x07be, B:1622:0x07d2, B:1624:0x07d8, B:1626:0x07de, B:1632:0x07f4, B:1628:0x07e5, B:1633:0x07f8, B:1680:0x08ce, B:1682:0x08ea, B:1685:0x091d, B:1686:0x0922, B:1688:0x092d, B:1689:0x0938, B:1692:0x095d, B:1694:0x096e, B:1697:0x0980, B:1700:0x099a, B:1701:0x09ad, B:1711:0x09f0, B:1713:0x0a00, B:1716:0x0a08, B:1717:0x0a22, B:1719:0x0a39, B:1721:0x0a3f, B:1724:0x0a47, B:1726:0x0a56, B:1727:0x0a58, B:1729:0x0a96, B:1746:0x0b6d, B:1747:0x0b6e, B:1749:0x0b79, B:1750:0x0bc2, B:1751:0x0bd6, B:1756:0x0c0f, B:1752:0x0bf5, B:1704:0x09c7, B:1706:0x09cd, B:1709:0x09e0, B:1805:0x0cbc, B:1807:0x0cc4, B:1808:0x0cc8, B:1810:0x0cce, B:1812:0x0cd9, B:1814:0x0cea, B:1818:0x0d15, B:1578:0x0734, B:1580:0x0738, B:1582:0x073e, B:1596:0x0774, B:1599:0x0785, B:1600:0x0789, B:1583:0x0743, B:1585:0x0749, B:1587:0x074d, B:1588:0x0752, B:1594:0x076c, B:1591:0x0758, B:1593:0x0769, B:1604:0x078f, B:1605:0x0792, B:1607:0x0794, B:1608:0x0796, B:1521:0x0635, B:1523:0x0639, B:1525:0x063f, B:1539:0x0675, B:1542:0x0686, B:1543:0x068a, B:1526:0x0644, B:1528:0x064a, B:1530:0x064e, B:1531:0x0653, B:1537:0x066d, B:1534:0x0659, B:1536:0x066a, B:1547:0x0690, B:1548:0x0693, B:1550:0x0695, B:1551:0x0697, B:1766:0x0c37, B:1768:0x0c3b, B:1770:0x0c41, B:1784:0x0c77, B:1787:0x0c8a, B:1788:0x0c8e, B:1771:0x0c46, B:1773:0x0c4c, B:1775:0x0c50, B:1776:0x0c55, B:1782:0x0c6f, B:1779:0x0c5b, B:1781:0x0c6c, B:1792:0x0c94, B:1793:0x0c97, B:1795:0x0c99, B:1796:0x0c9b), top: B:1888:0x0465, inners: #5, #10, #11, #28, #29, #31 }] */
    /* JADX WARN: Removed duplicated region for block: B:1614:0x07a5 A[Catch: all -> 0x0e63, PHI: r5
      0x07a5: PHI (r5v14 X.1YE) = (r5v93 X.1YE), (r5v94 X.1YE) binds: [B:1576:0x0724, B:1613:0x07a2] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x0e63, blocks: (B:1414:0x0465, B:1416:0x0469, B:1436:0x04cc, B:1452:0x04f1, B:1449:0x04e7, B:1831:0x0d41, B:1832:0x0d44, B:1453:0x04f4, B:1455:0x04fa, B:1517:0x0620, B:1759:0x0c18, B:1822:0x0d25, B:1828:0x0d36, B:1518:0x0623, B:1520:0x0627, B:1540:0x0681, B:1556:0x06a3, B:1553:0x0699, B:1557:0x06a6, B:1559:0x06aa, B:1574:0x071f, B:1575:0x0722, B:1577:0x0726, B:1597:0x0780, B:1613:0x07a2, B:1610:0x0798, B:1614:0x07a5, B:1616:0x07a9, B:1635:0x0800, B:1636:0x0803, B:1638:0x0807, B:1660:0x089a, B:1676:0x08bc, B:1673:0x08b2, B:1677:0x08bf, B:1679:0x08c3, B:1762:0x0c22, B:1763:0x0c25, B:1765:0x0c29, B:1785:0x0c85, B:1801:0x0caa, B:1798:0x0c9d, B:1802:0x0cad, B:1804:0x0cb1, B:1820:0x0d1d, B:1824:0x0d2f, B:1417:0x0477, B:1419:0x047b, B:1421:0x0481, B:1435:0x04b7, B:1438:0x04d2, B:1439:0x04d6, B:1437:0x04cf, B:1422:0x0486, B:1424:0x048c, B:1426:0x0490, B:1427:0x0495, B:1433:0x04af, B:1430:0x049b, B:1432:0x04ac, B:1443:0x04dc, B:1444:0x04df, B:1446:0x04e1, B:1447:0x04e5, B:1639:0x0815, B:1641:0x0819, B:1643:0x081f, B:1657:0x0855, B:1659:0x0868, B:1662:0x089f, B:1663:0x08a3, B:1644:0x0824, B:1646:0x082a, B:1648:0x082e, B:1649:0x0833, B:1655:0x084d, B:1652:0x0839, B:1654:0x084a, B:1667:0x08a9, B:1668:0x08ac, B:1670:0x08ae, B:1671:0x08b0, B:1456:0x0505, B:1458:0x0515, B:1472:0x053e, B:1515:0x0618, B:1475:0x054c, B:1477:0x0555, B:1487:0x0579, B:1489:0x0586, B:1491:0x058c, B:1492:0x0593, B:1495:0x05a1, B:1496:0x05a9, B:1498:0x05af, B:1500:0x05b9, B:1502:0x05bd, B:1504:0x05c6, B:1507:0x05e3, B:1510:0x05f6, B:1512:0x05fc, B:1479:0x055b, B:1481:0x0564, B:1483:0x056a, B:1485:0x0573, B:1460:0x051b, B:1462:0x0524, B:1464:0x052a, B:1466:0x0533, B:1826:0x0d34, B:1560:0x06b5, B:1562:0x06c2, B:1572:0x0717, B:1564:0x06cb, B:1566:0x06d5, B:1568:0x06e6, B:1569:0x06ed, B:1617:0x07b4, B:1619:0x07be, B:1622:0x07d2, B:1624:0x07d8, B:1626:0x07de, B:1632:0x07f4, B:1628:0x07e5, B:1633:0x07f8, B:1680:0x08ce, B:1682:0x08ea, B:1685:0x091d, B:1686:0x0922, B:1688:0x092d, B:1689:0x0938, B:1692:0x095d, B:1694:0x096e, B:1697:0x0980, B:1700:0x099a, B:1701:0x09ad, B:1711:0x09f0, B:1713:0x0a00, B:1716:0x0a08, B:1717:0x0a22, B:1719:0x0a39, B:1721:0x0a3f, B:1724:0x0a47, B:1726:0x0a56, B:1727:0x0a58, B:1729:0x0a96, B:1746:0x0b6d, B:1747:0x0b6e, B:1749:0x0b79, B:1750:0x0bc2, B:1751:0x0bd6, B:1756:0x0c0f, B:1752:0x0bf5, B:1704:0x09c7, B:1706:0x09cd, B:1709:0x09e0, B:1805:0x0cbc, B:1807:0x0cc4, B:1808:0x0cc8, B:1810:0x0cce, B:1812:0x0cd9, B:1814:0x0cea, B:1818:0x0d15, B:1578:0x0734, B:1580:0x0738, B:1582:0x073e, B:1596:0x0774, B:1599:0x0785, B:1600:0x0789, B:1583:0x0743, B:1585:0x0749, B:1587:0x074d, B:1588:0x0752, B:1594:0x076c, B:1591:0x0758, B:1593:0x0769, B:1604:0x078f, B:1605:0x0792, B:1607:0x0794, B:1608:0x0796, B:1521:0x0635, B:1523:0x0639, B:1525:0x063f, B:1539:0x0675, B:1542:0x0686, B:1543:0x068a, B:1526:0x0644, B:1528:0x064a, B:1530:0x064e, B:1531:0x0653, B:1537:0x066d, B:1534:0x0659, B:1536:0x066a, B:1547:0x0690, B:1548:0x0693, B:1550:0x0695, B:1551:0x0697, B:1766:0x0c37, B:1768:0x0c3b, B:1770:0x0c41, B:1784:0x0c77, B:1787:0x0c8a, B:1788:0x0c8e, B:1771:0x0c46, B:1773:0x0c4c, B:1775:0x0c50, B:1776:0x0c55, B:1782:0x0c6f, B:1779:0x0c5b, B:1781:0x0c6c, B:1792:0x0c94, B:1793:0x0c97, B:1795:0x0c99, B:1796:0x0c9b), top: B:1888:0x0465, inners: #5, #10, #11, #28, #29, #31 }] */
    /* JADX WARN: Removed duplicated region for block: B:1616:0x07a9 A[Catch: all -> 0x0e63, TRY_LEAVE, TryCatch #4 {all -> 0x0e63, blocks: (B:1414:0x0465, B:1416:0x0469, B:1436:0x04cc, B:1452:0x04f1, B:1449:0x04e7, B:1831:0x0d41, B:1832:0x0d44, B:1453:0x04f4, B:1455:0x04fa, B:1517:0x0620, B:1759:0x0c18, B:1822:0x0d25, B:1828:0x0d36, B:1518:0x0623, B:1520:0x0627, B:1540:0x0681, B:1556:0x06a3, B:1553:0x0699, B:1557:0x06a6, B:1559:0x06aa, B:1574:0x071f, B:1575:0x0722, B:1577:0x0726, B:1597:0x0780, B:1613:0x07a2, B:1610:0x0798, B:1614:0x07a5, B:1616:0x07a9, B:1635:0x0800, B:1636:0x0803, B:1638:0x0807, B:1660:0x089a, B:1676:0x08bc, B:1673:0x08b2, B:1677:0x08bf, B:1679:0x08c3, B:1762:0x0c22, B:1763:0x0c25, B:1765:0x0c29, B:1785:0x0c85, B:1801:0x0caa, B:1798:0x0c9d, B:1802:0x0cad, B:1804:0x0cb1, B:1820:0x0d1d, B:1824:0x0d2f, B:1417:0x0477, B:1419:0x047b, B:1421:0x0481, B:1435:0x04b7, B:1438:0x04d2, B:1439:0x04d6, B:1437:0x04cf, B:1422:0x0486, B:1424:0x048c, B:1426:0x0490, B:1427:0x0495, B:1433:0x04af, B:1430:0x049b, B:1432:0x04ac, B:1443:0x04dc, B:1444:0x04df, B:1446:0x04e1, B:1447:0x04e5, B:1639:0x0815, B:1641:0x0819, B:1643:0x081f, B:1657:0x0855, B:1659:0x0868, B:1662:0x089f, B:1663:0x08a3, B:1644:0x0824, B:1646:0x082a, B:1648:0x082e, B:1649:0x0833, B:1655:0x084d, B:1652:0x0839, B:1654:0x084a, B:1667:0x08a9, B:1668:0x08ac, B:1670:0x08ae, B:1671:0x08b0, B:1456:0x0505, B:1458:0x0515, B:1472:0x053e, B:1515:0x0618, B:1475:0x054c, B:1477:0x0555, B:1487:0x0579, B:1489:0x0586, B:1491:0x058c, B:1492:0x0593, B:1495:0x05a1, B:1496:0x05a9, B:1498:0x05af, B:1500:0x05b9, B:1502:0x05bd, B:1504:0x05c6, B:1507:0x05e3, B:1510:0x05f6, B:1512:0x05fc, B:1479:0x055b, B:1481:0x0564, B:1483:0x056a, B:1485:0x0573, B:1460:0x051b, B:1462:0x0524, B:1464:0x052a, B:1466:0x0533, B:1826:0x0d34, B:1560:0x06b5, B:1562:0x06c2, B:1572:0x0717, B:1564:0x06cb, B:1566:0x06d5, B:1568:0x06e6, B:1569:0x06ed, B:1617:0x07b4, B:1619:0x07be, B:1622:0x07d2, B:1624:0x07d8, B:1626:0x07de, B:1632:0x07f4, B:1628:0x07e5, B:1633:0x07f8, B:1680:0x08ce, B:1682:0x08ea, B:1685:0x091d, B:1686:0x0922, B:1688:0x092d, B:1689:0x0938, B:1692:0x095d, B:1694:0x096e, B:1697:0x0980, B:1700:0x099a, B:1701:0x09ad, B:1711:0x09f0, B:1713:0x0a00, B:1716:0x0a08, B:1717:0x0a22, B:1719:0x0a39, B:1721:0x0a3f, B:1724:0x0a47, B:1726:0x0a56, B:1727:0x0a58, B:1729:0x0a96, B:1746:0x0b6d, B:1747:0x0b6e, B:1749:0x0b79, B:1750:0x0bc2, B:1751:0x0bd6, B:1756:0x0c0f, B:1752:0x0bf5, B:1704:0x09c7, B:1706:0x09cd, B:1709:0x09e0, B:1805:0x0cbc, B:1807:0x0cc4, B:1808:0x0cc8, B:1810:0x0cce, B:1812:0x0cd9, B:1814:0x0cea, B:1818:0x0d15, B:1578:0x0734, B:1580:0x0738, B:1582:0x073e, B:1596:0x0774, B:1599:0x0785, B:1600:0x0789, B:1583:0x0743, B:1585:0x0749, B:1587:0x074d, B:1588:0x0752, B:1594:0x076c, B:1591:0x0758, B:1593:0x0769, B:1604:0x078f, B:1605:0x0792, B:1607:0x0794, B:1608:0x0796, B:1521:0x0635, B:1523:0x0639, B:1525:0x063f, B:1539:0x0675, B:1542:0x0686, B:1543:0x068a, B:1526:0x0644, B:1528:0x064a, B:1530:0x064e, B:1531:0x0653, B:1537:0x066d, B:1534:0x0659, B:1536:0x066a, B:1547:0x0690, B:1548:0x0693, B:1550:0x0695, B:1551:0x0697, B:1766:0x0c37, B:1768:0x0c3b, B:1770:0x0c41, B:1784:0x0c77, B:1787:0x0c8a, B:1788:0x0c8e, B:1771:0x0c46, B:1773:0x0c4c, B:1775:0x0c50, B:1776:0x0c55, B:1782:0x0c6f, B:1779:0x0c5b, B:1781:0x0c6c, B:1792:0x0c94, B:1793:0x0c97, B:1795:0x0c99, B:1796:0x0c9b), top: B:1888:0x0465, inners: #5, #10, #11, #28, #29, #31 }] */
    /* JADX WARN: Removed duplicated region for block: B:1636:0x0803 A[Catch: all -> 0x0e63, PHI: r5
      0x0803: PHI (r5v15 X.1YE) = (r5v99 X.1YE), (r5v100 X.1YE) binds: [B:1615:0x07a7, B:1635:0x0800] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x0e63, blocks: (B:1414:0x0465, B:1416:0x0469, B:1436:0x04cc, B:1452:0x04f1, B:1449:0x04e7, B:1831:0x0d41, B:1832:0x0d44, B:1453:0x04f4, B:1455:0x04fa, B:1517:0x0620, B:1759:0x0c18, B:1822:0x0d25, B:1828:0x0d36, B:1518:0x0623, B:1520:0x0627, B:1540:0x0681, B:1556:0x06a3, B:1553:0x0699, B:1557:0x06a6, B:1559:0x06aa, B:1574:0x071f, B:1575:0x0722, B:1577:0x0726, B:1597:0x0780, B:1613:0x07a2, B:1610:0x0798, B:1614:0x07a5, B:1616:0x07a9, B:1635:0x0800, B:1636:0x0803, B:1638:0x0807, B:1660:0x089a, B:1676:0x08bc, B:1673:0x08b2, B:1677:0x08bf, B:1679:0x08c3, B:1762:0x0c22, B:1763:0x0c25, B:1765:0x0c29, B:1785:0x0c85, B:1801:0x0caa, B:1798:0x0c9d, B:1802:0x0cad, B:1804:0x0cb1, B:1820:0x0d1d, B:1824:0x0d2f, B:1417:0x0477, B:1419:0x047b, B:1421:0x0481, B:1435:0x04b7, B:1438:0x04d2, B:1439:0x04d6, B:1437:0x04cf, B:1422:0x0486, B:1424:0x048c, B:1426:0x0490, B:1427:0x0495, B:1433:0x04af, B:1430:0x049b, B:1432:0x04ac, B:1443:0x04dc, B:1444:0x04df, B:1446:0x04e1, B:1447:0x04e5, B:1639:0x0815, B:1641:0x0819, B:1643:0x081f, B:1657:0x0855, B:1659:0x0868, B:1662:0x089f, B:1663:0x08a3, B:1644:0x0824, B:1646:0x082a, B:1648:0x082e, B:1649:0x0833, B:1655:0x084d, B:1652:0x0839, B:1654:0x084a, B:1667:0x08a9, B:1668:0x08ac, B:1670:0x08ae, B:1671:0x08b0, B:1456:0x0505, B:1458:0x0515, B:1472:0x053e, B:1515:0x0618, B:1475:0x054c, B:1477:0x0555, B:1487:0x0579, B:1489:0x0586, B:1491:0x058c, B:1492:0x0593, B:1495:0x05a1, B:1496:0x05a9, B:1498:0x05af, B:1500:0x05b9, B:1502:0x05bd, B:1504:0x05c6, B:1507:0x05e3, B:1510:0x05f6, B:1512:0x05fc, B:1479:0x055b, B:1481:0x0564, B:1483:0x056a, B:1485:0x0573, B:1460:0x051b, B:1462:0x0524, B:1464:0x052a, B:1466:0x0533, B:1826:0x0d34, B:1560:0x06b5, B:1562:0x06c2, B:1572:0x0717, B:1564:0x06cb, B:1566:0x06d5, B:1568:0x06e6, B:1569:0x06ed, B:1617:0x07b4, B:1619:0x07be, B:1622:0x07d2, B:1624:0x07d8, B:1626:0x07de, B:1632:0x07f4, B:1628:0x07e5, B:1633:0x07f8, B:1680:0x08ce, B:1682:0x08ea, B:1685:0x091d, B:1686:0x0922, B:1688:0x092d, B:1689:0x0938, B:1692:0x095d, B:1694:0x096e, B:1697:0x0980, B:1700:0x099a, B:1701:0x09ad, B:1711:0x09f0, B:1713:0x0a00, B:1716:0x0a08, B:1717:0x0a22, B:1719:0x0a39, B:1721:0x0a3f, B:1724:0x0a47, B:1726:0x0a56, B:1727:0x0a58, B:1729:0x0a96, B:1746:0x0b6d, B:1747:0x0b6e, B:1749:0x0b79, B:1750:0x0bc2, B:1751:0x0bd6, B:1756:0x0c0f, B:1752:0x0bf5, B:1704:0x09c7, B:1706:0x09cd, B:1709:0x09e0, B:1805:0x0cbc, B:1807:0x0cc4, B:1808:0x0cc8, B:1810:0x0cce, B:1812:0x0cd9, B:1814:0x0cea, B:1818:0x0d15, B:1578:0x0734, B:1580:0x0738, B:1582:0x073e, B:1596:0x0774, B:1599:0x0785, B:1600:0x0789, B:1583:0x0743, B:1585:0x0749, B:1587:0x074d, B:1588:0x0752, B:1594:0x076c, B:1591:0x0758, B:1593:0x0769, B:1604:0x078f, B:1605:0x0792, B:1607:0x0794, B:1608:0x0796, B:1521:0x0635, B:1523:0x0639, B:1525:0x063f, B:1539:0x0675, B:1542:0x0686, B:1543:0x068a, B:1526:0x0644, B:1528:0x064a, B:1530:0x064e, B:1531:0x0653, B:1537:0x066d, B:1534:0x0659, B:1536:0x066a, B:1547:0x0690, B:1548:0x0693, B:1550:0x0695, B:1551:0x0697, B:1766:0x0c37, B:1768:0x0c3b, B:1770:0x0c41, B:1784:0x0c77, B:1787:0x0c8a, B:1788:0x0c8e, B:1771:0x0c46, B:1773:0x0c4c, B:1775:0x0c50, B:1776:0x0c55, B:1782:0x0c6f, B:1779:0x0c5b, B:1781:0x0c6c, B:1792:0x0c94, B:1793:0x0c97, B:1795:0x0c99, B:1796:0x0c9b), top: B:1888:0x0465, inners: #5, #10, #11, #28, #29, #31 }] */
    /* JADX WARN: Removed duplicated region for block: B:1661:0x089d  */
    /* JADX WARN: Removed duplicated region for block: B:1677:0x08bf A[Catch: all -> 0x0e63, PHI: r5
      0x08bf: PHI (r5v18 X.1YE) = (r5v101 X.1YE), (r5v102 X.1YE) binds: [B:1637:0x0805, B:1676:0x08bc] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x0e63, blocks: (B:1414:0x0465, B:1416:0x0469, B:1436:0x04cc, B:1452:0x04f1, B:1449:0x04e7, B:1831:0x0d41, B:1832:0x0d44, B:1453:0x04f4, B:1455:0x04fa, B:1517:0x0620, B:1759:0x0c18, B:1822:0x0d25, B:1828:0x0d36, B:1518:0x0623, B:1520:0x0627, B:1540:0x0681, B:1556:0x06a3, B:1553:0x0699, B:1557:0x06a6, B:1559:0x06aa, B:1574:0x071f, B:1575:0x0722, B:1577:0x0726, B:1597:0x0780, B:1613:0x07a2, B:1610:0x0798, B:1614:0x07a5, B:1616:0x07a9, B:1635:0x0800, B:1636:0x0803, B:1638:0x0807, B:1660:0x089a, B:1676:0x08bc, B:1673:0x08b2, B:1677:0x08bf, B:1679:0x08c3, B:1762:0x0c22, B:1763:0x0c25, B:1765:0x0c29, B:1785:0x0c85, B:1801:0x0caa, B:1798:0x0c9d, B:1802:0x0cad, B:1804:0x0cb1, B:1820:0x0d1d, B:1824:0x0d2f, B:1417:0x0477, B:1419:0x047b, B:1421:0x0481, B:1435:0x04b7, B:1438:0x04d2, B:1439:0x04d6, B:1437:0x04cf, B:1422:0x0486, B:1424:0x048c, B:1426:0x0490, B:1427:0x0495, B:1433:0x04af, B:1430:0x049b, B:1432:0x04ac, B:1443:0x04dc, B:1444:0x04df, B:1446:0x04e1, B:1447:0x04e5, B:1639:0x0815, B:1641:0x0819, B:1643:0x081f, B:1657:0x0855, B:1659:0x0868, B:1662:0x089f, B:1663:0x08a3, B:1644:0x0824, B:1646:0x082a, B:1648:0x082e, B:1649:0x0833, B:1655:0x084d, B:1652:0x0839, B:1654:0x084a, B:1667:0x08a9, B:1668:0x08ac, B:1670:0x08ae, B:1671:0x08b0, B:1456:0x0505, B:1458:0x0515, B:1472:0x053e, B:1515:0x0618, B:1475:0x054c, B:1477:0x0555, B:1487:0x0579, B:1489:0x0586, B:1491:0x058c, B:1492:0x0593, B:1495:0x05a1, B:1496:0x05a9, B:1498:0x05af, B:1500:0x05b9, B:1502:0x05bd, B:1504:0x05c6, B:1507:0x05e3, B:1510:0x05f6, B:1512:0x05fc, B:1479:0x055b, B:1481:0x0564, B:1483:0x056a, B:1485:0x0573, B:1460:0x051b, B:1462:0x0524, B:1464:0x052a, B:1466:0x0533, B:1826:0x0d34, B:1560:0x06b5, B:1562:0x06c2, B:1572:0x0717, B:1564:0x06cb, B:1566:0x06d5, B:1568:0x06e6, B:1569:0x06ed, B:1617:0x07b4, B:1619:0x07be, B:1622:0x07d2, B:1624:0x07d8, B:1626:0x07de, B:1632:0x07f4, B:1628:0x07e5, B:1633:0x07f8, B:1680:0x08ce, B:1682:0x08ea, B:1685:0x091d, B:1686:0x0922, B:1688:0x092d, B:1689:0x0938, B:1692:0x095d, B:1694:0x096e, B:1697:0x0980, B:1700:0x099a, B:1701:0x09ad, B:1711:0x09f0, B:1713:0x0a00, B:1716:0x0a08, B:1717:0x0a22, B:1719:0x0a39, B:1721:0x0a3f, B:1724:0x0a47, B:1726:0x0a56, B:1727:0x0a58, B:1729:0x0a96, B:1746:0x0b6d, B:1747:0x0b6e, B:1749:0x0b79, B:1750:0x0bc2, B:1751:0x0bd6, B:1756:0x0c0f, B:1752:0x0bf5, B:1704:0x09c7, B:1706:0x09cd, B:1709:0x09e0, B:1805:0x0cbc, B:1807:0x0cc4, B:1808:0x0cc8, B:1810:0x0cce, B:1812:0x0cd9, B:1814:0x0cea, B:1818:0x0d15, B:1578:0x0734, B:1580:0x0738, B:1582:0x073e, B:1596:0x0774, B:1599:0x0785, B:1600:0x0789, B:1583:0x0743, B:1585:0x0749, B:1587:0x074d, B:1588:0x0752, B:1594:0x076c, B:1591:0x0758, B:1593:0x0769, B:1604:0x078f, B:1605:0x0792, B:1607:0x0794, B:1608:0x0796, B:1521:0x0635, B:1523:0x0639, B:1525:0x063f, B:1539:0x0675, B:1542:0x0686, B:1543:0x068a, B:1526:0x0644, B:1528:0x064a, B:1530:0x064e, B:1531:0x0653, B:1537:0x066d, B:1534:0x0659, B:1536:0x066a, B:1547:0x0690, B:1548:0x0693, B:1550:0x0695, B:1551:0x0697, B:1766:0x0c37, B:1768:0x0c3b, B:1770:0x0c41, B:1784:0x0c77, B:1787:0x0c8a, B:1788:0x0c8e, B:1771:0x0c46, B:1773:0x0c4c, B:1775:0x0c50, B:1776:0x0c55, B:1782:0x0c6f, B:1779:0x0c5b, B:1781:0x0c6c, B:1792:0x0c94, B:1793:0x0c97, B:1795:0x0c99, B:1796:0x0c9b), top: B:1888:0x0465, inners: #5, #10, #11, #28, #29, #31 }] */
    /* JADX WARN: Removed duplicated region for block: B:1679:0x08c3 A[Catch: all -> 0x0e63, TRY_LEAVE, TryCatch #4 {all -> 0x0e63, blocks: (B:1414:0x0465, B:1416:0x0469, B:1436:0x04cc, B:1452:0x04f1, B:1449:0x04e7, B:1831:0x0d41, B:1832:0x0d44, B:1453:0x04f4, B:1455:0x04fa, B:1517:0x0620, B:1759:0x0c18, B:1822:0x0d25, B:1828:0x0d36, B:1518:0x0623, B:1520:0x0627, B:1540:0x0681, B:1556:0x06a3, B:1553:0x0699, B:1557:0x06a6, B:1559:0x06aa, B:1574:0x071f, B:1575:0x0722, B:1577:0x0726, B:1597:0x0780, B:1613:0x07a2, B:1610:0x0798, B:1614:0x07a5, B:1616:0x07a9, B:1635:0x0800, B:1636:0x0803, B:1638:0x0807, B:1660:0x089a, B:1676:0x08bc, B:1673:0x08b2, B:1677:0x08bf, B:1679:0x08c3, B:1762:0x0c22, B:1763:0x0c25, B:1765:0x0c29, B:1785:0x0c85, B:1801:0x0caa, B:1798:0x0c9d, B:1802:0x0cad, B:1804:0x0cb1, B:1820:0x0d1d, B:1824:0x0d2f, B:1417:0x0477, B:1419:0x047b, B:1421:0x0481, B:1435:0x04b7, B:1438:0x04d2, B:1439:0x04d6, B:1437:0x04cf, B:1422:0x0486, B:1424:0x048c, B:1426:0x0490, B:1427:0x0495, B:1433:0x04af, B:1430:0x049b, B:1432:0x04ac, B:1443:0x04dc, B:1444:0x04df, B:1446:0x04e1, B:1447:0x04e5, B:1639:0x0815, B:1641:0x0819, B:1643:0x081f, B:1657:0x0855, B:1659:0x0868, B:1662:0x089f, B:1663:0x08a3, B:1644:0x0824, B:1646:0x082a, B:1648:0x082e, B:1649:0x0833, B:1655:0x084d, B:1652:0x0839, B:1654:0x084a, B:1667:0x08a9, B:1668:0x08ac, B:1670:0x08ae, B:1671:0x08b0, B:1456:0x0505, B:1458:0x0515, B:1472:0x053e, B:1515:0x0618, B:1475:0x054c, B:1477:0x0555, B:1487:0x0579, B:1489:0x0586, B:1491:0x058c, B:1492:0x0593, B:1495:0x05a1, B:1496:0x05a9, B:1498:0x05af, B:1500:0x05b9, B:1502:0x05bd, B:1504:0x05c6, B:1507:0x05e3, B:1510:0x05f6, B:1512:0x05fc, B:1479:0x055b, B:1481:0x0564, B:1483:0x056a, B:1485:0x0573, B:1460:0x051b, B:1462:0x0524, B:1464:0x052a, B:1466:0x0533, B:1826:0x0d34, B:1560:0x06b5, B:1562:0x06c2, B:1572:0x0717, B:1564:0x06cb, B:1566:0x06d5, B:1568:0x06e6, B:1569:0x06ed, B:1617:0x07b4, B:1619:0x07be, B:1622:0x07d2, B:1624:0x07d8, B:1626:0x07de, B:1632:0x07f4, B:1628:0x07e5, B:1633:0x07f8, B:1680:0x08ce, B:1682:0x08ea, B:1685:0x091d, B:1686:0x0922, B:1688:0x092d, B:1689:0x0938, B:1692:0x095d, B:1694:0x096e, B:1697:0x0980, B:1700:0x099a, B:1701:0x09ad, B:1711:0x09f0, B:1713:0x0a00, B:1716:0x0a08, B:1717:0x0a22, B:1719:0x0a39, B:1721:0x0a3f, B:1724:0x0a47, B:1726:0x0a56, B:1727:0x0a58, B:1729:0x0a96, B:1746:0x0b6d, B:1747:0x0b6e, B:1749:0x0b79, B:1750:0x0bc2, B:1751:0x0bd6, B:1756:0x0c0f, B:1752:0x0bf5, B:1704:0x09c7, B:1706:0x09cd, B:1709:0x09e0, B:1805:0x0cbc, B:1807:0x0cc4, B:1808:0x0cc8, B:1810:0x0cce, B:1812:0x0cd9, B:1814:0x0cea, B:1818:0x0d15, B:1578:0x0734, B:1580:0x0738, B:1582:0x073e, B:1596:0x0774, B:1599:0x0785, B:1600:0x0789, B:1583:0x0743, B:1585:0x0749, B:1587:0x074d, B:1588:0x0752, B:1594:0x076c, B:1591:0x0758, B:1593:0x0769, B:1604:0x078f, B:1605:0x0792, B:1607:0x0794, B:1608:0x0796, B:1521:0x0635, B:1523:0x0639, B:1525:0x063f, B:1539:0x0675, B:1542:0x0686, B:1543:0x068a, B:1526:0x0644, B:1528:0x064a, B:1530:0x064e, B:1531:0x0653, B:1537:0x066d, B:1534:0x0659, B:1536:0x066a, B:1547:0x0690, B:1548:0x0693, B:1550:0x0695, B:1551:0x0697, B:1766:0x0c37, B:1768:0x0c3b, B:1770:0x0c41, B:1784:0x0c77, B:1787:0x0c8a, B:1788:0x0c8e, B:1771:0x0c46, B:1773:0x0c4c, B:1775:0x0c50, B:1776:0x0c55, B:1782:0x0c6f, B:1779:0x0c5b, B:1781:0x0c6c, B:1792:0x0c94, B:1793:0x0c97, B:1795:0x0c99, B:1796:0x0c9b), top: B:1888:0x0465, inners: #5, #10, #11, #28, #29, #31 }] */
    /* JADX WARN: Removed duplicated region for block: B:1703:0x09c6  */
    /* JADX WARN: Removed duplicated region for block: B:1752:0x0bf5 A[Catch: Exception -> 0x0d33, all -> 0x0d35, TryCatch #11 {all -> 0x0d35, blocks: (B:1456:0x0505, B:1458:0x0515, B:1472:0x053e, B:1515:0x0618, B:1475:0x054c, B:1477:0x0555, B:1487:0x0579, B:1489:0x0586, B:1491:0x058c, B:1492:0x0593, B:1495:0x05a1, B:1496:0x05a9, B:1498:0x05af, B:1500:0x05b9, B:1502:0x05bd, B:1504:0x05c6, B:1507:0x05e3, B:1510:0x05f6, B:1512:0x05fc, B:1479:0x055b, B:1481:0x0564, B:1483:0x056a, B:1485:0x0573, B:1460:0x051b, B:1462:0x0524, B:1464:0x052a, B:1466:0x0533, B:1826:0x0d34, B:1560:0x06b5, B:1562:0x06c2, B:1572:0x0717, B:1564:0x06cb, B:1566:0x06d5, B:1568:0x06e6, B:1569:0x06ed, B:1617:0x07b4, B:1619:0x07be, B:1622:0x07d2, B:1624:0x07d8, B:1626:0x07de, B:1632:0x07f4, B:1628:0x07e5, B:1633:0x07f8, B:1680:0x08ce, B:1682:0x08ea, B:1685:0x091d, B:1686:0x0922, B:1688:0x092d, B:1689:0x0938, B:1692:0x095d, B:1694:0x096e, B:1697:0x0980, B:1700:0x099a, B:1701:0x09ad, B:1711:0x09f0, B:1713:0x0a00, B:1716:0x0a08, B:1717:0x0a22, B:1719:0x0a39, B:1721:0x0a3f, B:1724:0x0a47, B:1726:0x0a56, B:1727:0x0a58, B:1729:0x0a96, B:1746:0x0b6d, B:1747:0x0b6e, B:1749:0x0b79, B:1750:0x0bc2, B:1751:0x0bd6, B:1756:0x0c0f, B:1752:0x0bf5, B:1704:0x09c7, B:1706:0x09cd, B:1709:0x09e0, B:1805:0x0cbc, B:1807:0x0cc4, B:1808:0x0cc8, B:1810:0x0cce, B:1812:0x0cd9, B:1814:0x0cea, B:1818:0x0d15), top: B:1895:0x04f8, outer: #4, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:1758:0x0c17  */
    /* JADX WARN: Removed duplicated region for block: B:1804:0x0cb1 A[Catch: all -> 0x0e63, TRY_LEAVE, TryCatch #4 {all -> 0x0e63, blocks: (B:1414:0x0465, B:1416:0x0469, B:1436:0x04cc, B:1452:0x04f1, B:1449:0x04e7, B:1831:0x0d41, B:1832:0x0d44, B:1453:0x04f4, B:1455:0x04fa, B:1517:0x0620, B:1759:0x0c18, B:1822:0x0d25, B:1828:0x0d36, B:1518:0x0623, B:1520:0x0627, B:1540:0x0681, B:1556:0x06a3, B:1553:0x0699, B:1557:0x06a6, B:1559:0x06aa, B:1574:0x071f, B:1575:0x0722, B:1577:0x0726, B:1597:0x0780, B:1613:0x07a2, B:1610:0x0798, B:1614:0x07a5, B:1616:0x07a9, B:1635:0x0800, B:1636:0x0803, B:1638:0x0807, B:1660:0x089a, B:1676:0x08bc, B:1673:0x08b2, B:1677:0x08bf, B:1679:0x08c3, B:1762:0x0c22, B:1763:0x0c25, B:1765:0x0c29, B:1785:0x0c85, B:1801:0x0caa, B:1798:0x0c9d, B:1802:0x0cad, B:1804:0x0cb1, B:1820:0x0d1d, B:1824:0x0d2f, B:1417:0x0477, B:1419:0x047b, B:1421:0x0481, B:1435:0x04b7, B:1438:0x04d2, B:1439:0x04d6, B:1437:0x04cf, B:1422:0x0486, B:1424:0x048c, B:1426:0x0490, B:1427:0x0495, B:1433:0x04af, B:1430:0x049b, B:1432:0x04ac, B:1443:0x04dc, B:1444:0x04df, B:1446:0x04e1, B:1447:0x04e5, B:1639:0x0815, B:1641:0x0819, B:1643:0x081f, B:1657:0x0855, B:1659:0x0868, B:1662:0x089f, B:1663:0x08a3, B:1644:0x0824, B:1646:0x082a, B:1648:0x082e, B:1649:0x0833, B:1655:0x084d, B:1652:0x0839, B:1654:0x084a, B:1667:0x08a9, B:1668:0x08ac, B:1670:0x08ae, B:1671:0x08b0, B:1456:0x0505, B:1458:0x0515, B:1472:0x053e, B:1515:0x0618, B:1475:0x054c, B:1477:0x0555, B:1487:0x0579, B:1489:0x0586, B:1491:0x058c, B:1492:0x0593, B:1495:0x05a1, B:1496:0x05a9, B:1498:0x05af, B:1500:0x05b9, B:1502:0x05bd, B:1504:0x05c6, B:1507:0x05e3, B:1510:0x05f6, B:1512:0x05fc, B:1479:0x055b, B:1481:0x0564, B:1483:0x056a, B:1485:0x0573, B:1460:0x051b, B:1462:0x0524, B:1464:0x052a, B:1466:0x0533, B:1826:0x0d34, B:1560:0x06b5, B:1562:0x06c2, B:1572:0x0717, B:1564:0x06cb, B:1566:0x06d5, B:1568:0x06e6, B:1569:0x06ed, B:1617:0x07b4, B:1619:0x07be, B:1622:0x07d2, B:1624:0x07d8, B:1626:0x07de, B:1632:0x07f4, B:1628:0x07e5, B:1633:0x07f8, B:1680:0x08ce, B:1682:0x08ea, B:1685:0x091d, B:1686:0x0922, B:1688:0x092d, B:1689:0x0938, B:1692:0x095d, B:1694:0x096e, B:1697:0x0980, B:1700:0x099a, B:1701:0x09ad, B:1711:0x09f0, B:1713:0x0a00, B:1716:0x0a08, B:1717:0x0a22, B:1719:0x0a39, B:1721:0x0a3f, B:1724:0x0a47, B:1726:0x0a56, B:1727:0x0a58, B:1729:0x0a96, B:1746:0x0b6d, B:1747:0x0b6e, B:1749:0x0b79, B:1750:0x0bc2, B:1751:0x0bd6, B:1756:0x0c0f, B:1752:0x0bf5, B:1704:0x09c7, B:1706:0x09cd, B:1709:0x09e0, B:1805:0x0cbc, B:1807:0x0cc4, B:1808:0x0cc8, B:1810:0x0cce, B:1812:0x0cd9, B:1814:0x0cea, B:1818:0x0d15, B:1578:0x0734, B:1580:0x0738, B:1582:0x073e, B:1596:0x0774, B:1599:0x0785, B:1600:0x0789, B:1583:0x0743, B:1585:0x0749, B:1587:0x074d, B:1588:0x0752, B:1594:0x076c, B:1591:0x0758, B:1593:0x0769, B:1604:0x078f, B:1605:0x0792, B:1607:0x0794, B:1608:0x0796, B:1521:0x0635, B:1523:0x0639, B:1525:0x063f, B:1539:0x0675, B:1542:0x0686, B:1543:0x068a, B:1526:0x0644, B:1528:0x064a, B:1530:0x064e, B:1531:0x0653, B:1537:0x066d, B:1534:0x0659, B:1536:0x066a, B:1547:0x0690, B:1548:0x0693, B:1550:0x0695, B:1551:0x0697, B:1766:0x0c37, B:1768:0x0c3b, B:1770:0x0c41, B:1784:0x0c77, B:1787:0x0c8a, B:1788:0x0c8e, B:1771:0x0c46, B:1773:0x0c4c, B:1775:0x0c50, B:1776:0x0c55, B:1782:0x0c6f, B:1779:0x0c5b, B:1781:0x0c6c, B:1792:0x0c94, B:1793:0x0c97, B:1795:0x0c99, B:1796:0x0c9b), top: B:1888:0x0465, inners: #5, #10, #11, #28, #29, #31 }] */
    /* JADX WARN: Removed duplicated region for block: B:1836:0x0d51  */
    /* JADX WARN: Removed duplicated region for block: B:1838:0x0d66  */
    /* JADX WARN: Removed duplicated region for block: B:1894:0x0807 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1920:0x0726 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1921:0x0627 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1923:0x0c29 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v50, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r5v82 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0J(Context context, Uri uri, FbUserSession fbUserSession, Message message, ThreadKey threadKey, EnumC93794aH enumC93794aH, String str) throws NumberFormatException {
        boolean z;
        Object obj;
        Object obj2;
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj3;
        Boolean boolBZU;
        boolean zBooleanValue2;
        Boolean bool2;
        Object obj4;
        Boolean boolBZU2;
        boolean zBooleanValue3;
        Boolean bool3;
        Object obj5;
        Boolean boolBZU3;
        boolean zA0F;
        boolean zBooleanValue4;
        Boolean bool4;
        Object obj6;
        Boolean boolBZU4;
        boolean zA08;
        long j2;
        Intent intentA0C;
        String str2;
        ThreadKey threadKey2;
        String str3;
        String str4;
        C1YE c1ye;
        boolean z2;
        String host;
        String host2;
        String host3;
        String host4;
        String str5;
        boolean zBooleanValue5;
        Boolean bool5;
        String str6;
        Object obj7;
        String str7;
        Boolean boolBZU5;
        C0NH c0nhA06;
        String strA0Z;
        ThreadKey threadKey3;
        Uri uriA04 = uri;
        C24750yX.A0G(context, 1);
        if (message != null) {
            if (C18N.A1X(AbstractC93744aC.A0L(A0Q), 36322482588044187L) && (threadKey3 = message.A0V) != null && ThreadKey.A0q(threadKey3)) {
                C272118f.A01(68133);
                if (!C51682Qq.A00(String.valueOf(threadKey3.A04))) {
                    C119775kl c119775kl = (C119775kl) C1C7.A05(fbUserSession, 67841);
                    c119775kl.A01();
                    ((C2BR) AbstractC272018e.A07(context, 66826)).A00(context, fbUserSession, AbstractC93744aC.A0P(threadKey3.A02)).A02(new AC4(0, uriA04, c119775kl, this, threadKey3));
                }
            }
            ((C138236df) C1C7.A05(fbUserSession, 67155)).A02(EnumC125845w6.A0Y, A00(uriA04), message);
        }
        if (uriA04.getPathSegments().size() >= 1 && C24750yX.areEqual(uriA04.getPathSegments().get(0), "ar")) {
            String path = uriA04.getPath();
            if (path == null) {
                path = "";
            }
            try {
                uriA04 = C0C4.A04(AbstractC10760Rg.A0k("fb-messenger:/", path, uriA04.getQuery() != null ? AbstractC10760Rg.A0Z("/?", uriA04.getQuery()) : ""));
                if (uriA04 != null) {
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            throw AnonymousClass001.A0O();
        }
        if (A0F(uriA04) && str != null) {
            C45651zZ c45651zZA02 = A02(this);
            C45651zZ.A02(c45651zZA02, C0RG.A0S, C0RG.A0j, str, C18M.A00(192), c45651zZA02.A02);
        }
        UriMatcher uriMatcher = GPa.A02;
        if (uriMatcher.match(uriA04) == 1) {
            A03(this).A00("LinkHandlingHelper", "Start openExternalLink BISHOP");
            A05(this).A03(C0RG.A0Y, A08(message), null, true);
            EnumC93794aH enumC93794aH2 = EnumC93794aH.A0i;
            GPa gPa = (GPa) C273418w.A0D(this.A04);
            int iMatch = uriMatcher.match(uriA04);
            if (enumC93794aH == enumC93794aH2) {
                if (iMatch != 1) {
                    throw AnonymousClass001.A0L("Attempted to launch non-Bishop link in BishopLinkLauncher");
                }
                try {
                    GPa.A00(context, uriA04, gPa);
                    return;
                } catch (Exception e) {
                    e = e;
                    if (!C18N.A1X(C1CO.A08(), 36321069543474432L)) {
                        return;
                    }
                    c0nhA06 = C273418w.A06(gPa.A00);
                    strA0Z = "ActivityNotFoundException for URI";
                }
            } else {
                if (iMatch != 1) {
                    throw AnonymousClass001.A0L("Attempted to launch non-Bishop link in BishopLinkLauncher");
                }
                try {
                    GPa.A00(context, uriA04, gPa);
                    return;
                } catch (Exception e2) {
                    e = e2;
                    if (!C18N.A1X(C1CO.A08(), 36321069543474432L)) {
                        return;
                    }
                    c0nhA06 = C273418w.A06(gPa.A00);
                    strA0Z = AnonymousClass001.A0Z(uriA04, ECE.A00(97), AnonymousClass001.A0k());
                }
            }
            c0nhA06.softReport("BishopLinkLauncher", strA0Z, e);
            return;
        }
        Uri uriA00 = GST.A00(uriA04);
        C0M4 c0m4 = this.A08.A00;
        c0m4.get();
        C24750yX.A0F(uriA00);
        C24750yX.A0G(uriA00, 0);
        if (AbstractC33113FkC.A00(uriA00)) {
            A03(this).A00("LinkHandlingHelper", "Start openExternalLink INSTAGRAM");
            A05(this).A03(C0RG.A0j, A08(message), null, true);
            ((G9U) c0m4.get()).A00(context, uriA00);
            return;
        }
        C0M4 c0m42 = this.A0H.A00;
        c0m42.get();
        String host5 = uriA04.getHost();
        if (("www.threads.net".equalsIgnoreCase(host5) || "www.threads.com".equalsIgnoreCase(host5)) && C18N.A1X((C4A5) C273418w.A0D(A0P), 72339614475487497L)) {
            A03(this).A00("LinkHandlingHelper", "Start openExternalLink THREADS");
            A05(this).A03(C0RG.A0u, A08(message), null, true);
            ((G9V) c0m42.get()).A00(context, uriA04);
            return;
        }
        C0M4 c0m43 = this.A0E.A00;
        c0m43.get();
        if (C7UR.A00(uriA04)) {
            A03(this).A00("LinkHandlingHelper", "Start openExternalLink Meta AI");
            A05(this).A03(C0RG.A15, A08(message), null, true);
            ((C34148G9i) c0m43.get()).A00(context, uriA04, fbUserSession);
            return;
        }
        C0M4 c0m44 = this.A00.A00;
        if (C18N.A1X(C1CO.A09(c0m44), 36325802598554399L)) {
            z = NNA.A00(uriA00);
        }
        if (NNA.A01(uriA00) || z) {
            A03(this).A00("LinkHandlingHelper", "Start openExternalLink Horizon");
            A05(this).A03(C0RG.A0A, A08(message), null, true);
            GIT git = (GIT) c0m44.get();
            C22549AnT c22549AnT = new C22549AnT(18, context, fbUserSession, git);
            if (!NNA.A00(uriA00)) {
                GIT.A00(context, uriA00, fbUserSession, git);
                return;
            }
            try {
                NNA.A00.A02(uriA00, fbUserSession, new C22549AnT(17, context, fbUserSession, git), c22549AnT, new C29996E4l(c22549AnT, 20));
                return;
            } catch (Exception e3) {
                C18960nH.A0H("HorizonDeepLinkLauncher", "Failed resolveLinkAsync", e3);
                c22549AnT.invoke(uriA00);
                return;
            }
        }
        if (uriA04.getAuthority() != null && C24750yX.areEqual(uriA04.getAuthority(), "p2m_3pp")) {
            uriA04.getQueryParameter("order_ref");
            String strA00 = AbstractC76793hO.A00(87);
            uriA04.getQueryParameter(strA00);
            A03(this).A00("LinkHandlingHelper", "Start openExternalLink THIRD_PARTY_LINK");
            A05(this).A03(C0RG.A01, A08(message), null, true);
            A02(this).A09(C0RG.A0N);
            GTB gtb = (GTB) C273418w.A0D(this.A0B);
            EnumC93794aH enumC93794aH3 = EnumC93794aH.A15;
            String queryParameter = uriA04.getQueryParameter(strA00);
            if (queryParameter != null) {
                try {
                    Uri uriA042 = C0C4.A04(queryParameter);
                    if (uriA042 != null) {
                        if (GTB.A07(context, uriA042, fbUserSession, gtb, enumC93794aH3)) {
                            return;
                        }
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putString(AbstractC44809L6o.A00(410), uriA04.toString());
                        bundleA0G.putString("extra_order_ref", uriA04.getQueryParameter("order_ref"));
                        bundleA0G.putString("extra_redirect_url", uriA042.toString());
                        bundleA0G.putString("extra_presentation_behavior", uriA04.getQueryParameter("presentation_behavior"));
                        bundleA0G.putString("extra_seller_id", uriA04.getQueryParameter("seller_id"));
                        GJM gjm = new GJM();
                        gjm.A04 = MessengerInAppBrowserLaunchParam.A0I;
                        gjm.A03 = enumC93794aH3;
                        gjm.A00 = bundleA0G;
                        MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParamA01 = GTB.A01(new MessengerInAppBrowserLaunchParam(gjm));
                        uriA04.toString();
                        uriA04.getQueryParameter("order_ref");
                        uriA04.getQueryParameter(strA00);
                        bundleA0G.toString();
                        gtb.A0E(context, uriA042, fbUserSession, messengerInAppBrowserLaunchParamA01);
                        return;
                    }
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                C18960nH.A0G(ECE.A00(346), "redirectUrlStr is not a valid url");
                return;
            }
            return;
        }
        GIS gis = (GIS) C28231Dh.A01(context, 101014);
        if (gis != null) {
            C28231Dh.A01(context, 114980);
            if (C18N.A1X(C1CO.A08(), 36311152491170704L) && uriA04.getHost() != null) {
                if (!C24750yX.areEqual(uriA04.getHost(), "fb.gg")) {
                    String host6 = uriA04.getHost();
                    C24750yX.A0F(host6);
                    C24750yX.A0Q(0, host6, ".fb.gg");
                    if (host6.endsWith(".fb.gg")) {
                        List<String> pathSegments = uriA04.getPathSegments();
                        if (!pathSegments.isEmpty() && C24750yX.areEqual(pathSegments.get(0), "custom_updates") && C18N.A1X(C1CO.A08(), 36311152491236241L)) {
                            A03(this).A00("LinkHandlingHelper", "Start openExternalLink GAMING");
                            A05(this).A03(C0RG.A1G, A08(message), null, true);
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(416));
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A7f(TraceFieldType.Uri, uriA04.toString());
                                c62112rgA0A.A7f("event", "deeplink_received_native");
                                c62112rgA0A.Beo();
                            }
                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                            graphQlQueryParamSetA0U.A06("url", C24750yX.A03(uriA04));
                            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C7HR.class, null, "FbggRouterMessenger", null, "fbandroid", null, -1080167233, 0, 1806459448L, 1806459448L, false, true));
                            C273418w.A0G(gis.A02);
                            C273418w.A0J(gis.A01, new H8O(1, context, uriA04, fbUserSession, gis), AbstractC93744aC.A0T(fbUserSession, c84793wtA0F));
                            return;
                        }
                    }
                }
            }
        }
        C7XI c7xi = (C7XI) C1Y5.A00("com_facebook_messaging_linkhandling_plugins_interfaces_linkhandler_LinkHandlerInterfaceSpec", "All", new Object[]{fbUserSession});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0Kf c0Kf = C2TA.A02;
        C7Sq c7Sq = c7xi.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye2 = c7Sq.A07;
        c1ye2.A05("messaging.linkhandling.linkhandler.LinkHandlerInterfaceSpec", "handleLink");
        try {
            boolean z3 = "All";
            if (c7Sq.A0C == null) {
                atomicIntegerA15.getAndIncrement();
                C1YE c1ye3 = c7Sq.A07;
                c1ye3.A02("messaging.linkhandling.twilightlinkhandler.implementation.TwilightLinkHandler");
                try {
                    try {
                        C4H2 c4h2 = c7Sq.A01;
                        if (c4h2 == null || (boolBZU5 = c4h2.BZU("com.facebook.messaging.linkhandling.plugins.twilightlinkhandler.LinkhandlingTwilightlinkhandlerKillSwitch")) == null) {
                            int i2 = C1Y5.A00;
                            int i3 = C7O2.A00;
                            if (i3 != i2 || (bool5 = C7O2.A01) == null) {
                                if (C7O2.A01 == null || i3 != i2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye3.A03("messaging.linkhandling.twilightlinkhandler.LinkhandlingTwilightlinkhandlerKillSwitch");
                                    try {
                                        try {
                                            C7O2.A01 = true;
                                            C7O2.A00 = i2;
                                        } finally {
                                        }
                                    } catch (Exception e4) {
                                        throw e4;
                                    }
                                }
                                zBooleanValue5 = C7O2.A01.booleanValue();
                                str6 = i2;
                            } else {
                                zBooleanValue5 = bool5.booleanValue();
                                str6 = i2;
                            }
                        } else {
                            zBooleanValue5 = boolBZU5.booleanValue();
                            str6 = "com.facebook.messaging.linkhandling.plugins.twilightlinkhandler.LinkhandlingTwilightlinkhandlerKillSwitch";
                        }
                        if (zBooleanValue5) {
                            FbUserSession fbUserSession2 = c7Sq.A00;
                            C24750yX.A0G(fbUserSession2, 1);
                            TwilightLinkHandler twilightLinkHandler = new TwilightLinkHandler();
                            twilightLinkHandler.A00 = fbUserSession2;
                            twilightLinkHandler.A01 = C273518x.A00(65727);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c7Sq.A06 = twilightLinkHandler;
                            obj7 = C1Y5.A02;
                            str7 = twilightLinkHandler;
                        } else {
                            obj7 = C1Y5.A03;
                            str7 = str6;
                        }
                        c7Sq.A0C = obj7;
                        C18P.A17(c1ye3);
                        z3 = str7;
                        obj = c7Sq.A0C;
                        obj2 = C1Y5.A03;
                        try {
                            if (obj == obj2) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye2.A04("messaging.linkhandling.twilightlinkhandler.implementation.TwilightLinkHandler", "handleLink");
                                try {
                                    TwilightLinkHandler twilightLinkHandler2 = c7Sq.A06;
                                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                    String scheme = uriA04.getScheme();
                                    boolean z4 = true;
                                    if ((scheme == null || !scheme.equalsIgnoreCase("oculus")) && (((host = uriA04.getHost()) == null || !host.equalsIgnoreCase("oculus.com")) && ((host2 = uriA04.getHost()) == null || !host2.equalsIgnoreCase("www.oculus.com")))) {
                                        z4 = false;
                                    }
                                    boolean z5 = false;
                                    z3 = 0;
                                    boolean zA0B = false;
                                    z5 = false;
                                    z5 = false;
                                    if (!z4 || C18N.A1X(interfaceC90164IoA08, 36319312901913780L)) {
                                        String host7 = uriA04.getHost();
                                        if ((host7 != null && host7.equalsIgnoreCase("horizon.meta.com")) || (((host3 = uriA04.getHost()) != null && host3.equalsIgnoreCase("hz.me")) || ((host4 = uriA04.getHost()) != null && host4.equalsIgnoreCase("vr.meta.me")))) {
                                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                            if (mobileConfigUnsafeContext.Ac4(36323882747253563L)) {
                                                PackageManager packageManager = context.getPackageManager();
                                                Intent launchIntentForPackage = packageManager != null ? packageManager.getLaunchIntentForPackage("com.oculus.twilight") : null;
                                                Intent intentA0D = AbstractC93734aB.A0D(uriA04);
                                                intentA0D.setFlags(268435456);
                                                if (launchIntentForPackage != null) {
                                                    try {
                                                        for (ResolveInfo resolveInfo : AbstractC08370Ex.A03(context, intentA0D, 0)) {
                                                            ActivityInfo activityInfo = resolveInfo.activityInfo;
                                                            if (activityInfo != null && (str5 = ((PackageItemInfo) activityInfo).packageName) != null && str5.contentEquals("com.oculus.twilight")) {
                                                                ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                                                                intentA0D.setComponent(new ComponentName(((PackageItemInfo) activityInfo2).packageName, ((PackageItemInfo) activityInfo2).name));
                                                                if (C09a.A00().A0B().A0B(context, intentA0D)) {
                                                                    z5 = true;
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        zA0B = C09a.A00().A06().A0B(context, intentA0D);
                                                        z5 = zA0B;
                                                    } catch (Exception e5) {
                                                        z5 = zA0B;
                                                        if (mobileConfigUnsafeContext.Ac4(36321069543474432L)) {
                                                            C273418w.A06(twilightLinkHandler2.A01).softReport("TwilightLinkHandler", AnonymousClass001.A0Z(uriA04, ECE.A00(97), AnonymousClass001.A0k()), e5);
                                                            z5 = zA0B;
                                                        }
                                                    }
                                                } else {
                                                    zA0B = C09a.A00().A06().A0B(context, intentA0D);
                                                    z5 = zA0B;
                                                }
                                            }
                                        }
                                        zA08 = z5 ? 1 : 0;
                                        z3 = z5;
                                    } else {
                                        zA08 = false;
                                    }
                                    if (!AbstractC93744aC.A1R(c0Kf, z3)) {
                                        C18P.A18(c1ye2);
                                        C1YE c1ye4 = z3;
                                        if (c7Sq.A09 != null) {
                                            try {
                                                atomicIntegerA15.getAndIncrement();
                                                z3 = c7Sq.A07;
                                                z3.A02("messaging.linkhandling.broadcastchannelsdirectorylinkhandler.implementation.BroadcastChannelsDirectoryLinkHandler");
                                                try {
                                                    C4H2 c4h22 = c7Sq.A01;
                                                    if (c4h22 == null || (boolBZU = c4h22.BZU("com.facebook.messaging.linkhandling.plugins.broadcastchannelsdirectorylinkhandler.LinkhandlingBroadcastchannelsdirectorylinkhandlerKillSwitch")) == null) {
                                                        int i4 = C1Y5.A00;
                                                        int i5 = AbstractC155527Nz.A00;
                                                        if (i5 != i4 || (bool = AbstractC155527Nz.A01) == null) {
                                                            if (AbstractC155527Nz.A01 == null || i5 != i4) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                z3.A03("messaging.linkhandling.broadcastchannelsdirectorylinkhandler.LinkhandlingBroadcastchannelsdirectorylinkhandlerKillSwitch");
                                                                try {
                                                                    try {
                                                                        AbstractC155527Nz.A01 = true;
                                                                        AbstractC155527Nz.A00 = i4;
                                                                    } finally {
                                                                    }
                                                                } catch (Exception e6) {
                                                                    throw e6;
                                                                }
                                                            }
                                                            zBooleanValue = AbstractC155527Nz.A01.booleanValue();
                                                        } else {
                                                            zBooleanValue = bool.booleanValue();
                                                        }
                                                    } else {
                                                        zBooleanValue = boolBZU.booleanValue();
                                                    }
                                                    if (zBooleanValue) {
                                                        FbUserSession fbUserSession3 = c7Sq.A00;
                                                        C24750yX.A0G(fbUserSession3, 1);
                                                        BroadcastChannelsDirectoryLinkHandler broadcastChannelsDirectoryLinkHandler = new BroadcastChannelsDirectoryLinkHandler();
                                                        broadcastChannelsDirectoryLinkHandler.A00 = fbUserSession3;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        c7Sq.A03 = broadcastChannelsDirectoryLinkHandler;
                                                        obj3 = C1Y5.A02;
                                                    } else {
                                                        obj3 = obj2;
                                                    }
                                                    c7Sq.A09 = obj3;
                                                    C18P.A17(z3);
                                                    c1ye4 = z3;
                                                    C1YE c1ye5 = c1ye4;
                                                    if (c7Sq.A09 == obj2) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye2.A04("messaging.linkhandling.broadcastchannelsdirectorylinkhandler.implementation.BroadcastChannelsDirectoryLinkHandler", "handleLink");
                                                        String host8 = uriA04.getHost();
                                                        if (("messenger.com".equalsIgnoreCase(host8) || "www.messenger.com".equalsIgnoreCase(host8)) && uriA04.getPathSegments().size() == 1 && C24750yX.areEqual(uriA04.getPathSegments().get(0), "broadcastchannelsdirectory")) {
                                                            C06I c06i = (C06I) C272118f.A01(3);
                                                            try {
                                                                Intent intentA0E = C18N.A0E(context, context.getClassLoader().loadClass(AbstractC76793hO.A00(61)));
                                                                intentA0E.setData(uriA04);
                                                                intentA0E.putExtra(AbstractC76793hO.A00(199), true);
                                                                c06i.A06().A0B(context, intentA0E);
                                                                zA08 = true;
                                                                c1ye = c06i;
                                                            } catch (ClassNotFoundException unused3) {
                                                                zA08 = false;
                                                                c1ye = c06i;
                                                            }
                                                        } else {
                                                            zA08 = false;
                                                            c1ye = c1ye4;
                                                        }
                                                        if (!AbstractC93744aC.A1R(c0Kf, zA08)) {
                                                            C18P.A18(c1ye2);
                                                            c1ye5 = c1ye;
                                                            C1YE c1ye6 = c1ye5;
                                                            if (c7Sq.A0B != null) {
                                                                try {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye5 = c7Sq.A07;
                                                                    c1ye5.A02("messaging.linkhandling.familycenterlinkhandler.implementation.FamilyCenterLinkHandler");
                                                                    try {
                                                                        C4H2 c4h23 = c7Sq.A01;
                                                                        if (c4h23 == null || (boolBZU2 = c4h23.BZU("com.facebook.messaging.linkhandling.plugins.familycenterlinkhandler.LinkhandlingFamilycenterlinkhandlerKillSwitch")) == null) {
                                                                            int i6 = C1Y5.A00;
                                                                            int i7 = C7O1.A00;
                                                                            if (i7 != i6 || (bool2 = C7O1.A01) == null) {
                                                                                if (C7O1.A01 == null || i7 != i6) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye5.A03("messaging.linkhandling.familycenterlinkhandler.LinkhandlingFamilycenterlinkhandlerKillSwitch");
                                                                                    try {
                                                                                        try {
                                                                                            C7O1.A01 = true;
                                                                                            C7O1.A00 = i6;
                                                                                        } finally {
                                                                                        }
                                                                                    } catch (Exception e7) {
                                                                                        throw e7;
                                                                                    }
                                                                                }
                                                                                zBooleanValue2 = C7O1.A01.booleanValue();
                                                                            } else {
                                                                                zBooleanValue2 = bool2.booleanValue();
                                                                            }
                                                                        } else {
                                                                            zBooleanValue2 = boolBZU2.booleanValue();
                                                                        }
                                                                        if (zBooleanValue2) {
                                                                            FbUserSession fbUserSession4 = c7Sq.A00;
                                                                            C24750yX.A0G(fbUserSession4, 1);
                                                                            FamilyCenterLinkHandler familyCenterLinkHandler = new FamilyCenterLinkHandler();
                                                                            familyCenterLinkHandler.A00 = fbUserSession4;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            c7Sq.A05 = familyCenterLinkHandler;
                                                                            obj4 = C1Y5.A02;
                                                                        } else {
                                                                            obj4 = obj2;
                                                                        }
                                                                        c7Sq.A0B = obj4;
                                                                        C18P.A17(c1ye5);
                                                                        c1ye6 = c1ye5;
                                                                        C1YE c1ye7 = c1ye6;
                                                                        if (c7Sq.A0B == obj2) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye2.A04("messaging.linkhandling.familycenterlinkhandler.implementation.FamilyCenterLinkHandler", "handleLink");
                                                                            zA08 = false;
                                                                            C1YE c1ye8 = c1ye6;
                                                                            if (C34348GJh.A00.A00(uriA04)) {
                                                                                Uri uriA01 = GST.A01(uriA04);
                                                                                String host9 = uriA01.getHost();
                                                                                if (!C24750yX.areEqual(host9, "familycenter.meta.com")) {
                                                                                    c1ye8 = uriA01;
                                                                                    str4 = C24750yX.areEqual(host9, "familycenter.instagram.com") ? "com.instagram.android" : "com.oculus.twilight";
                                                                                }
                                                                                PackageManager packageManager2 = context.getPackageManager();
                                                                                boolean z6 = (packageManager2 == null || packageManager2.getLaunchIntentForPackage(str4) == null) ? false : true;
                                                                                Intent intentA0D2 = AbstractC93734aB.A0D(uriA01);
                                                                                c1ye8 = uriA01;
                                                                                if (z6) {
                                                                                    zA08 = AbstractC10200Or.A08(context, intentA0D2);
                                                                                    c1ye8 = uriA01;
                                                                                }
                                                                            }
                                                                            if (!AbstractC93744aC.A1R(c0Kf, zA08)) {
                                                                                C18P.A18(c1ye2);
                                                                                c1ye7 = c1ye8;
                                                                                C1YE c1ye9 = c1ye7;
                                                                                if (c7Sq.A0A != null) {
                                                                                    try {
                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                        c1ye7 = c7Sq.A07;
                                                                                        c1ye7.A02("messaging.linkhandling.facebookvideolinkhandler.implementation.FacebookVideosLinkHandler");
                                                                                        try {
                                                                                            C4H2 c4h24 = c7Sq.A01;
                                                                                            if (c4h24 == null || (boolBZU3 = c4h24.BZU("com.facebook.messaging.linkhandling.plugins.facebookvideolinkhandler.LinkhandlingFacebookvideolinkhandlerKillSwitch")) == null) {
                                                                                                int i8 = C1Y5.A00;
                                                                                                int i9 = C7O0.A00;
                                                                                                if (i9 != i8 || (bool3 = C7O0.A01) == null) {
                                                                                                    if (C7O0.A01 == null || i9 != i8) {
                                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                                        c1ye7.A03("messaging.linkhandling.facebookvideolinkhandler.LinkhandlingFacebookvideolinkhandlerKillSwitch");
                                                                                                        try {
                                                                                                            try {
                                                                                                                C7O0.A01 = true;
                                                                                                                C7O0.A00 = i8;
                                                                                                            } catch (Exception e8) {
                                                                                                                throw e8;
                                                                                                            }
                                                                                                        } finally {
                                                                                                        }
                                                                                                    }
                                                                                                    zBooleanValue3 = C7O0.A01.booleanValue();
                                                                                                } else {
                                                                                                    zBooleanValue3 = bool3.booleanValue();
                                                                                                }
                                                                                            } else {
                                                                                                zBooleanValue3 = boolBZU3.booleanValue();
                                                                                            }
                                                                                            if (zBooleanValue3) {
                                                                                                FbUserSession fbUserSession5 = c7Sq.A00;
                                                                                                if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSession5, 0), 72339915124510280L)) {
                                                                                                    FacebookVideosLinkHandler facebookVideosLinkHandler = new FacebookVideosLinkHandler();
                                                                                                    facebookVideosLinkHandler.A00 = fbUserSession5;
                                                                                                    facebookVideosLinkHandler.A02 = C273318u.A00(69385);
                                                                                                    facebookVideosLinkHandler.A04 = C273518x.A00(3);
                                                                                                    facebookVideosLinkHandler.A05 = C273518x.A00(66024);
                                                                                                    facebookVideosLinkHandler.A03 = C273518x.A00(100027);
                                                                                                    facebookVideosLinkHandler.A01 = C273518x.A00(67777);
                                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                    c7Sq.A04 = facebookVideosLinkHandler;
                                                                                                    obj5 = C1Y5.A02;
                                                                                                } else {
                                                                                                    obj5 = obj2;
                                                                                                }
                                                                                                c7Sq.A0A = obj5;
                                                                                                C18P.A17(c1ye7);
                                                                                                c1ye9 = c1ye7;
                                                                                                C1YE c1ye10 = c1ye9;
                                                                                                if (c7Sq.A0A != obj2) {
                                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                                    c1ye2.A04("messaging.linkhandling.facebookvideolinkhandler.implementation.FacebookVideosLinkHandler", "handleLink");
                                                                                                    FacebookVideosLinkHandler facebookVideosLinkHandler2 = c7Sq.A04;
                                                                                                    C273418w c273418wA00 = C273518x.A00(101211);
                                                                                                    GQO gqo = (GQO) C273418w.A0D(facebookVideosLinkHandler2.A02);
                                                                                                    FbUserSession fbUserSession6 = facebookVideosLinkHandler2.A00;
                                                                                                    boolean z7 = false;
                                                                                                    if (gqo.A03(uriA04, fbUserSession6)) {
                                                                                                        C45611zV c45611zV = (C45611zV) AbstractC272018e.A05(98361);
                                                                                                        String strA0i = C18P.A0i();
                                                                                                        C45651zZ.A02((C45651zZ) C273418w.A0D(facebookVideosLinkHandler2.A01), C0RG.A0U, C0RG.A0N, strA0i, C18M.A00(440), c45611zV.A0H());
                                                                                                        if (c45611zV.A0H()) {
                                                                                                            C273418w.A0G(facebookVideosLinkHandler2.A02);
                                                                                                            if (GQO.A00(context, fbUserSession6)) {
                                                                                                                ((C45651zZ) C273418w.A0D(facebookVideosLinkHandler2.A01)).A07();
                                                                                                            }
                                                                                                            C34162G9z c34162G9z = (C34162G9z) C273418w.A0D(c273418wA00);
                                                                                                            C24750yX.A0G(fbUserSession6, 0);
                                                                                                            boolean z8 = c34162G9z.A00(((FbUserSessionImpl) fbUserSession6).A00).A05;
                                                                                                            ((C45651zZ) C273418w.A0D(facebookVideosLinkHandler2.A01)).A0B(z8);
                                                                                                            if (z8) {
                                                                                                                if (((AbstractC18840mw) C273418w.A0D(c45611zV.A00)).A01("com.facebook.lite", 0) != null && !C18N.A1X(C1CO.A03(), 72342947371885861L)) {
                                                                                                                    str2 = "android.intent.category.BROWSABLE";
                                                                                                                } else if (c45611zV.A0H() && C18N.A1X(C1CO.A03(), 72342947371885861L)) {
                                                                                                                    str2 = "android.intent.category.DEFAULT";
                                                                                                                } else {
                                                                                                                    intentA0C = AbstractC93734aB.A0C();
                                                                                                                    intentA0C.setData(uriA04);
                                                                                                                    intentA0C.addCategory("android.intent.category.BROWSABLE");
                                                                                                                    C7Zk.A01(intentA0C, strA0i);
                                                                                                                    if (C10C.A00(context, intentA0C, (C0FN) ((C06I) C273418w.A0D(facebookVideosLinkHandler2.A04)).A02.get()) == null) {
                                                                                                                        if (message != null) {
                                                                                                                            C140926iV c140926iV = (C140926iV) C273418w.A0D(facebookVideosLinkHandler2.A03);
                                                                                                                            boolean z9 = false;
                                                                                                                            ThreadKey threadKey4 = message.A0V;
                                                                                                                            if (threadKey4 != null && threadKey4.A19()) {
                                                                                                                                z9 = true;
                                                                                                                            }
                                                                                                                            c140926iV.A0N(intentA0C, uriA04, fbUserSession6, message, z9);
                                                                                                                            ((C5w7) C273418w.A0D(facebookVideosLinkHandler2.A05)).A0G(context, intentA0C, message);
                                                                                                                        }
                                                                                                                        ((C45651zZ) C273418w.A0D(facebookVideosLinkHandler2.A01)).A09(C0RG.A0j);
                                                                                                                        FacebookVideosLinkHandler.A00("video_link_interface_success_open_fb");
                                                                                                                        boolean z10 = false;
                                                                                                                        if (message != null && (threadKey2 = message.A0V) != null && threadKey2.A19()) {
                                                                                                                            z10 = true;
                                                                                                                        }
                                                                                                                        if (C18N.A1X(C1CO.A03(), 72341079059339746L)) {
                                                                                                                            D49 d49 = D49.A01;
                                                                                                                            try {
                                                                                                                                Context contextA00 = FbInjector.A00();
                                                                                                                                C0MD c0md = new C0MD();
                                                                                                                                C24750yX.A0F(contextA00);
                                                                                                                                C0MD.A06(contextA00, c0md, C0XS.A03, "dash", ".xml");
                                                                                                                                C09370Kj c09370KjA0A = c0md.A0A();
                                                                                                                                C12410Yz c12410Yz = new C12410Yz();
                                                                                                                                C12950b3 c12950b3 = new C12950b3();
                                                                                                                                c12950b3.A00 = c09370KjA0A;
                                                                                                                                c12950b3.A01 = c12410Yz;
                                                                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                                                c12950b3.A01(contextA00, intentA0C, false);
                                                                                                                                MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A03();
                                                                                                                                if (mobileConfigUnsafeContext2.Ac4(72341079059601892L)) {
                                                                                                                                    long jAxI = mobileConfigUnsafeContext2.AxI(72622554036372563L);
                                                                                                                                    String path2 = c09370KjA0A.getPath();
                                                                                                                                    C24750yX.A0C(path2);
                                                                                                                                    String strA03 = C24750yX.A03(uriA04);
                                                                                                                                    RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
                                                                                                                                    C24750yX.A0C(realtimeSinceBootClock);
                                                                                                                                    C24750yX.A0G(contextA00, 1);
                                                                                                                                    if (VideoLinkHandlerHelperNotificationService.A02) {
                                                                                                                                        realtimeSinceBootClock.now();
                                                                                                                                    }
                                                                                                                                    Intent intentA0E2 = C18N.A0E(contextA00, VideoLinkHandlerHelperNotificationService.class);
                                                                                                                                    intentA0E2.putExtra("video_metadata_file_path", path2);
                                                                                                                                    intentA0E2.putExtra("video_uri", strA03);
                                                                                                                                    intentA0E2.putExtra("is_e2ee", z10);
                                                                                                                                    intentA0E2.putExtra(AbstractC76793hO.A00(594), AbstractC93744aC.A0k(contextA00.getResources(), 2132035199));
                                                                                                                                    intentA0E2.putExtra("notification_text", AbstractC93744aC.A0k(contextA00.getResources(), 2132035198));
                                                                                                                                    intentA0E2.putExtra("notification_icon", ((C78773lK) C272118f.A01(81983)).A01());
                                                                                                                                    intentA0E2.putExtra("max_service_duration_ms", jAxI > 0 ? Math.min(jAxI, 10000L) : 10000L);
                                                                                                                                    NotificationChannel notificationChannelA0D = ((C40341pU) C272118f.A01(66069)).A0D(((C78753lI) C272118f.A01(68123)).A05(20030));
                                                                                                                                    Object systemService = contextA00.getSystemService("notification");
                                                                                                                                    NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                                                                                                                                    if (notificationChannelA0D != null) {
                                                                                                                                        if (notificationManager != null) {
                                                                                                                                            notificationManager.createNotificationChannel(notificationChannelA0D);
                                                                                                                                        }
                                                                                                                                        intentA0E2.putExtra("notification_channel_id", notificationChannelA0D.getId());
                                                                                                                                    }
                                                                                                                                    C18O.A0M().A0H(contextA00, intentA0E2);
                                                                                                                                    realtimeSinceBootClock.now();
                                                                                                                                } else if (mobileConfigUnsafeContext2.Ac4(72341079059536355L)) {
                                                                                                                                    C101864pK c101864pK = new C101864pK();
                                                                                                                                    String path3 = c09370KjA0A.getPath();
                                                                                                                                    Map map = c101864pK.A00;
                                                                                                                                    map.put("video_metadata_file_path", path3);
                                                                                                                                    AbstractC93734aB.A1S(uriA04, "video_uri", map);
                                                                                                                                    C18N.A1O("is_e2ee", z10, map);
                                                                                                                                    C101854pJ c101854pJA00 = c101864pK.A00();
                                                                                                                                    C101894pN c101894pN = new C101894pN(VideoLinkHandlerHelper$SaveDashManifestWorker.class);
                                                                                                                                    c101894pN.A00.A0C = c101854pJA00;
                                                                                                                                    Integer num = C0RG.A00;
                                                                                                                                    C24750yX.A0G(num, 0);
                                                                                                                                    C101824pG c101824pG = c101894pN.A00;
                                                                                                                                    c101824pG.A0K = true;
                                                                                                                                    c101824pG.A0G = num;
                                                                                                                                    C44L.A00(contextA00).A02((C118465hl) c101894pN.A00(), num, "SaveDashManifestWorker");
                                                                                                                                } else {
                                                                                                                                    String path4 = c09370KjA0A.getPath();
                                                                                                                                    C24750yX.A0C(path4);
                                                                                                                                    d49.A00(fbUserSession6, path4, C24750yX.A03(uriA04), null, z10);
                                                                                                                                }
                                                                                                                            } catch (SecurityException unused4) {
                                                                                                                            }
                                                                                                                        }
                                                                                                                        ((C0FN) ((C06I) C273418w.A0D(facebookVideosLinkHandler2.A04)).A02.get()).A0B(context, intentA0C);
                                                                                                                        ((C45651zZ) C273418w.A0D(facebookVideosLinkHandler2.A01)).A08();
                                                                                                                        z7 = true;
                                                                                                                    } else {
                                                                                                                        C18960nH.A0G("FacebookVideosLinkHandler", AnonymousClass001.A0Z(uriA04, "Handler enabled, but fb4a could not be launched for link: ", AnonymousClass001.A0k()));
                                                                                                                        FacebookVideosLinkHandler.A00("video_link_interface_fail");
                                                                                                                    }
                                                                                                                    zA08 = z7;
                                                                                                                    if (!AbstractC93744aC.A1R(c0Kf, z7)) {
                                                                                                                        C18P.A18(c1ye2);
                                                                                                                        c1ye10 = facebookVideosLinkHandler2;
                                                                                                                    }
                                                                                                                }
                                                                                                                String str8 = ((C45661za) C273418w.A0D(((C45611zV) AbstractC272018e.A05(98361)).A00)).A01("com.facebook.wakizashi", 0) == null ? "com.facebook.katana" : "com.facebook.wakizashi";
                                                                                                                FacebookVideosLinkHandler.A00("video_link_interface_add_fb_intent_when_fb_and_fblite_installed");
                                                                                                                intentA0C = AbstractC93734aB.A0C();
                                                                                                                intentA0C.setData(uriA04);
                                                                                                                intentA0C.addCategory(str2);
                                                                                                                intentA0C.setPackage(str8);
                                                                                                                C7Zk.A01(intentA0C, strA0i);
                                                                                                                if (C10C.A00(context, intentA0C, (C0FN) ((C06I) C273418w.A0D(facebookVideosLinkHandler2.A04)).A02.get()) == null) {
                                                                                                                }
                                                                                                                zA08 = z7;
                                                                                                                if (!AbstractC93744aC.A1R(c0Kf, z7)) {
                                                                                                                }
                                                                                                            } else {
                                                                                                                str3 = "video_link_interface_skip_user_utils_mismatch";
                                                                                                            }
                                                                                                        } else {
                                                                                                            str3 = "video_link_interface_skip_fb_not_installed";
                                                                                                        }
                                                                                                        FacebookVideosLinkHandler.A00(str3);
                                                                                                        zA08 = false;
                                                                                                        if (!AbstractC93744aC.A1R(c0Kf, z7)) {
                                                                                                        }
                                                                                                    } else {
                                                                                                        zA08 = false;
                                                                                                        if (!AbstractC93744aC.A1R(c0Kf, z7)) {
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                if (c7Sq.A08 == null) {
                                                                                                    try {
                                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                                        c1ye10 = c7Sq.A07;
                                                                                                        c1ye10.A02("messaging.linkhandling.broadcastchannelinvitelinkhandler.implementation.BroadcastChannelInviteLinkHandlerImplementation");
                                                                                                        try {
                                                                                                            C4H2 c4h25 = c7Sq.A01;
                                                                                                            if (c4h25 == null || (boolBZU4 = c4h25.BZU("com.facebook.messaging.linkhandling.plugins.broadcastchannelinvitelinkhandler.LinkhandlingBroadcastchannelinvitelinkhandlerKillSwitch")) == null) {
                                                                                                                int i10 = C1Y5.A00;
                                                                                                                int i11 = AbstractC155517Ny.A00;
                                                                                                                if (i11 != i10 || (bool4 = AbstractC155517Ny.A01) == null) {
                                                                                                                    if (AbstractC155517Ny.A01 == null || i11 != i10) {
                                                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                                                        c1ye10.A03("messaging.linkhandling.broadcastchannelinvitelinkhandler.LinkhandlingBroadcastchannelinvitelinkhandlerKillSwitch");
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                AbstractC155517Ny.A01 = true;
                                                                                                                                AbstractC155517Ny.A00 = i10;
                                                                                                                            } finally {
                                                                                                                            }
                                                                                                                        } catch (Exception e9) {
                                                                                                                            throw e9;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    zBooleanValue4 = AbstractC155517Ny.A01.booleanValue();
                                                                                                                } else {
                                                                                                                    zBooleanValue4 = bool4.booleanValue();
                                                                                                                }
                                                                                                            } else {
                                                                                                                zBooleanValue4 = boolBZU4.booleanValue();
                                                                                                            }
                                                                                                            if (zBooleanValue4) {
                                                                                                                FbUserSession fbUserSession7 = c7Sq.A00;
                                                                                                                ImmutableSet immutableSet = BroadcastChannelInviteLinkHandlerImplementation.A01;
                                                                                                                C24750yX.A0G(fbUserSession7, 1);
                                                                                                                BroadcastChannelInviteLinkHandlerImplementation broadcastChannelInviteLinkHandlerImplementation = new BroadcastChannelInviteLinkHandlerImplementation();
                                                                                                                broadcastChannelInviteLinkHandlerImplementation.A00 = fbUserSession7;
                                                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                                c7Sq.A02 = broadcastChannelInviteLinkHandlerImplementation;
                                                                                                                obj6 = C1Y5.A02;
                                                                                                            } else {
                                                                                                                obj6 = obj2;
                                                                                                            }
                                                                                                            c7Sq.A08 = obj6;
                                                                                                            C18P.A17(c1ye10);
                                                                                                        } catch (Exception e10) {
                                                                                                            c7Sq.A08 = obj2;
                                                                                                            throw e10;
                                                                                                        }
                                                                                                    } finally {
                                                                                                        th = th;
                                                                                                        if (!zA0F) {
                                                                                                        }
                                                                                                        i = -1763805368;
                                                                                                        C0CT.A00(j, i);
                                                                                                        throw th;
                                                                                                    }
                                                                                                }
                                                                                                if (c7Sq.A08 != obj2) {
                                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                                    c1ye2.A04("messaging.linkhandling.broadcastchannelinvitelinkhandler.implementation.BroadcastChannelInviteLinkHandlerImplementation", "handleLink");
                                                                                                    String authority = uriA04.getAuthority();
                                                                                                    if (BroadcastChannelInviteLinkHandlerImplementation.A01.contains(authority != null ? C24750yX.A04(authority) : null) && uriA04.getPathSegments().size() >= 2 && C24750yX.areEqual(uriA04.getPathSegments().get(0), "channel")) {
                                                                                                        ((C0FN) ((C06I) C272118f.A01(3)).A04.get()).A0B(context, AbstractC93734aB.A0D(uriA04.buildUpon().scheme("fb-messenger").build()));
                                                                                                        zA08 = true;
                                                                                                    } else {
                                                                                                        zA08 = false;
                                                                                                    }
                                                                                                    if (AbstractC93744aC.A1R(c0Kf, zA08)) {
                                                                                                        j2 = c1ye2.A00;
                                                                                                        if (Systrace.A0F(j2)) {
                                                                                                            C0CT.A00(j2, 820237276);
                                                                                                        }
                                                                                                    } else {
                                                                                                        C18P.A18(c1ye2);
                                                                                                    }
                                                                                                }
                                                                                                c1ye2.A00();
                                                                                                zA08 = false;
                                                                                            }
                                                                                        } catch (Exception e11) {
                                                                                            c7Sq.A0A = obj2;
                                                                                            throw e11;
                                                                                        }
                                                                                    } catch (Throwable th) {
                                                                                        th = th;
                                                                                        j = c1ye7.A00;
                                                                                        if (!Systrace.A0F(j)) {
                                                                                            throw th;
                                                                                        }
                                                                                        i = -1763805368;
                                                                                        C0CT.A00(j, i);
                                                                                        throw th;
                                                                                    }
                                                                                } else {
                                                                                    C1YE c1ye102 = c1ye9;
                                                                                    if (c7Sq.A0A != obj2) {
                                                                                    }
                                                                                    if (c7Sq.A08 == null) {
                                                                                    }
                                                                                    if (c7Sq.A08 != obj2) {
                                                                                    }
                                                                                    c1ye2.A00();
                                                                                    zA08 = false;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            C1YE c1ye92 = c1ye7;
                                                                            if (c7Sq.A0A != null) {
                                                                            }
                                                                        }
                                                                    } catch (Exception e12) {
                                                                        c7Sq.A0B = obj2;
                                                                        throw e12;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    j = c1ye5.A00;
                                                                    if (!Systrace.A0F(j)) {
                                                                        throw th;
                                                                    }
                                                                    i = -1763805368;
                                                                    C0CT.A00(j, i);
                                                                    throw th;
                                                                }
                                                            } else {
                                                                C1YE c1ye72 = c1ye6;
                                                                if (c7Sq.A0B == obj2) {
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        C1YE c1ye62 = c1ye5;
                                                        if (c7Sq.A0B != null) {
                                                        }
                                                    }
                                                } catch (Exception e13) {
                                                    c7Sq.A09 = obj2;
                                                    throw e13;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                j = z3.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        } else {
                                            C1YE c1ye52 = c1ye4;
                                            if (c7Sq.A09 == obj2) {
                                            }
                                        }
                                    }
                                    j2 = c1ye2.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } catch (Exception e14) {
                                    throw e14;
                                }
                            } else {
                                C1YE c1ye42 = z3;
                                if (c7Sq.A09 != null) {
                                }
                            }
                            G9P g9pA03 = A03(this);
                            if (!zA08) {
                                g9pA03.A00("LinkHandlingHelper", "Start openExternalLink GENERIC_LAUNCHER");
                                A05(this).A03(C0RG.A0N, A08(message), null, true);
                                return;
                            }
                            g9pA03.A00("LinkHandlingHelper", "Start openExternalLink AUTO_LOGIN_LAUNCHER");
                            C273418w c273418wA002 = C273318u.A00(101212);
                            if (!(message == null && A0I(enumC93794aH)) && A00(uriA04) == Pif.A01) {
                                z2 = false;
                            } else {
                                boolean z11 = false;
                                if ((A0F(uriA04) || A00(uriA04) == Pif.A01) && ((C4MQ) C273418w.A0D(A0R)).Ac4(18310519324825610L)) {
                                    z11 = true;
                                }
                                z2 = !z11;
                            }
                            if (((C4MQ) C273418w.A0D(A0R)).Ac4(18310519324694536L)) {
                                GHW ghw = (GHW) C273418w.A0D(c273418wA002);
                                FLL fllA00 = AbstractC33003Fhe.A00(C0RG.A00);
                                long j3 = Long.parseLong(((FbUserSessionImpl) fbUserSession).A00);
                                boolean z12 = !z2;
                                C24750yX.A0G(fllA00, 1);
                                GHW.A00(fllA00, ghw, Long.valueOf(j3), null, z12 ? "msgr_auto_login_link_eligible" : "msgr_auto_login_link_ineligible");
                            }
                            C34421GQn c34421GQnA05 = A05(this);
                            String strA08 = A08(message);
                            boolean z13 = !z2;
                            c34421GQnA05.A07(strA08, "is_url_elgibile_for_auto_login", z13);
                            A02(this).A0A(z13);
                            if (z2) {
                                A0C(context, uriA04, fbUserSession, this, message, threadKey, enumC93794aH, str);
                                return;
                            }
                            C45651zZ c45651zZA022 = A02(this);
                            Integer num2 = C0RG.A00;
                            c45651zZA022.A09(num2);
                            A05(this).A04(strA08, "try_auto_login");
                            ListenableFuture listenableFutureA01 = AbstractC33560Fre.A00.A01(context, fbUserSession, AbstractC33003Fhe.A00(num2), A08(message));
                            H7D h7d = new H7D(context, uriA04, fbUserSession, this, message, str);
                            C1E5 c1e5 = C1E5.A01;
                            C1E6.A0E(new C35948H8m(context, uriA04, fbUserSession, this, message, threadKey, enumC93794aH, str, 1), C2AA.A02(h7d, listenableFutureA01, c1e5), c1e5);
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            j = c1ye2.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    } catch (Exception e15) {
                        c7Sq.A0C = C1Y5.A03;
                        throw e15;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    j = c1ye3.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                    C0CT.A00(j, i);
                    throw th;
                }
            } else {
                obj = c7Sq.A0C;
                obj2 = C1Y5.A03;
                if (obj == obj2) {
                }
                G9P g9pA032 = A03(this);
                if (!zA08) {
                }
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye2.A00();
        }
    }

    public final void A0K(Context context, Uri uri, FbUserSession fbUserSession, Message message, EnumC93794aH enumC93794aH) throws NumberFormatException {
        C24750yX.A0I(fbUserSession, context);
        C24750yX.A0G(enumC93794aH, 3);
        A0J(context, uri, fbUserSession, message, message != null ? message.A0V : null, enumC93794aH, C18O.A0e());
    }

    @NeverInline
    public final void A0L(Context context, Uri uri, FbUserSession fbUserSession, EnumC93794aH enumC93794aH) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(context, uri, enumC93794aH);
        A0J(context, uri, fbUserSession, null, null, enumC93794aH, C18O.A0e());
    }

    public final void A0M(Context context, Uri uri, FbUserSession fbUserSession, String str) throws NumberFormatException {
        String strA0e;
        StringBuilder sbA0k;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(context, uri, str);
        C56332fO c56332fOA03 = C56332fO.A03((InterfaceC12540aG) C272118f.A01(16518));
        if (C0JZ.A00(c56332fOA03)) {
            try {
                Uri uriA04 = C0C4.A04(uri.toString());
                if (uriA04 != null) {
                    String scheme = uriA04.getScheme();
                    if ((!"https".equalsIgnoreCase(scheme) && !"http".equalsIgnoreCase(scheme)) || A0G(uriA04)) {
                        sbA0k = AnonymousClass001.A0k();
                    } else if (C24750yX.A0W("AdminMessageWebUrlHandler.getAdminMessageWithLinkViewModel", 1, str)) {
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("https://thirdpartydomain.com original: ");
                    } else {
                        strA0e = "https://thirdpartydomain.com";
                        c56332fOA03.A0C(AnonymousClass000.A00(144), strA0e);
                        c56332fOA03.A0C(Property.SYMBOL_Z_ORDER_SOURCE, AbstractC10760Rg.A0Z(str, ";;"));
                        c56332fOA03.Beo();
                    }
                    sbA0k.append(scheme);
                    sbA0k.append("://");
                    strA0e = AnonymousClass001.A0e(uriA04.getHost(), sbA0k);
                    c56332fOA03.A0C(AnonymousClass000.A00(144), strA0e);
                    c56332fOA03.A0C(Property.SYMBOL_Z_ORDER_SOURCE, AbstractC10760Rg.A0Z(str, ";;"));
                    c56332fOA03.Beo();
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        A0J(context, uri, fbUserSession, null, null, EnumC93794aH.A1V, C18O.A0e());
    }

    public final boolean A0O(Context context, Uri uri) {
        if (EnumC32458FLa.A00.A00(uri) != EnumC32458FLa.A09) {
            return false;
        }
        Uri uriBuild = uri.buildUpon().scheme("fb-messenger").appendQueryParameter("tactic", "handle_mdotme_natively_messenger").build();
        ((C34184GBi) C273418w.A0D(this.A0D)).A00(uriBuild);
        return ((InterfaceC15950gF) C273418w.A0D(this.A0I)).Bd4(context, uriBuild);
    }
}
