package com.facebook.messenger.intents;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.debug.activitytracer.ActivityTracer;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messenger.intents.AbstractIntentHandlerActivity;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10190Oq;
import p000X.AbstractC12100Xa;
import p000X.AbstractC187008qz;
import p000X.AbstractC272018e;
import p000X.AbstractC76803hP;
import p000X.AbstractC83543uH;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.AnonymousClass089;
import p000X.AnonymousClass154;
import p000X.C00F;
import p000X.C02P;
import p000X.C02S;
import p000X.C03L;
import p000X.C08800Hc;
import p000X.C0C4;
import p000X.C0HZ;
import p000X.C0Ha;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C126565xc;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1CI;
import p000X.C1E6;
import p000X.C1NF;
import p000X.C1OD;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273618z;
import p000X.C28231Dh;
import p000X.C2R7;
import p000X.C35291fi;
import p000X.C4LW;
import p000X.C4MP;
import p000X.C51S;
import p000X.C62112rg;
import p000X.C83483uB;
import p000X.C83533uG;
import p000X.C83563uN;
import p000X.C83573uO;
import p000X.EWr;
import p000X.HRL;
import p000X.InterfaceC55562e3;
import p000X.InterfaceC75773db;
import p000X.InterfaceC90234Iy;

/* loaded from: classes3.dex */
public abstract class AbstractIntentHandlerActivity extends FbFragmentActivity implements InterfaceC75773db, HRL, InterfaceC55562e3 {
    public FbUserSession A00;
    public boolean A01;
    public C83533uG A02;
    public C0M4 A03;
    public C83483uB A04;
    public ListenableFuture A05;
    public Executor A06;

    public static final void A1A(Activity activity) {
        String strA0Y;
        if (activity instanceof FamilyIntentHandlerActivity) {
            strA0Y = "com.facebook.messenger.intents.FamilyIntentHandlerActivity";
        } else if (activity instanceof SameTaskIntentHandlerActivity) {
            strA0Y = "com.facebook.messenger.intents.SameTaskIntentHandlerActivity";
        } else if (activity instanceof SecureSameTaskIntentHandlerActivity) {
            strA0Y = "com.facebook.messenger.intents.SecureSameTaskIntentHandlerActivity";
        } else if (activity instanceof SecureIntentHandlerActivity) {
            strA0Y = "com.facebook.messenger.intents.SecureIntentHandlerActivity";
        } else if (activity instanceof IntentHandlerActivity) {
            return;
        } else {
            strA0Y = AnonymousClass001.A0Y(activity);
        }
        AbstractC10190Oq.A00(activity, strA0Y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.google.common.util.concurrent.ListenableFuture] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A1B(final FbUserSession fbUserSession, final Intent intent) throws Exception {
        Integer num;
        ActivityTracer activityTracer;
        C0M4 c0m4;
        SettableFuture settableFutureA09;
        ThreadKey threadKeyA02;
        String strA00;
        Uri uriA02;
        this.A01 = false;
        C83483uB c83483uB = this.A04;
        if (this instanceof SecureSameTaskIntentHandlerActivity) {
            num = C0RG.A00;
        } else if (this instanceof IntentHandlerActivity) {
            num = C0RG.A0C;
        } else if (!(this instanceof SecureIntentHandlerActivity)) {
            if (!(this instanceof SameTaskIntentHandlerActivity)) {
                num = C0RG.A01;
            }
        }
        C24750yX.A0G(intent, 1);
        Uri referrer = getReferrer();
        c83483uB.A01 = intent.getBooleanExtra("silent_switch_account", false);
        C83563uN c83563uN = (C83563uN) c83483uB.A0B.get();
        FbUserSession fbUserSession2 = c83483uB.A03;
        if (referrer != null && "android-app".equals(referrer.getScheme())) {
            C0M4 c0m42 = c83563uN.A00.A00;
            if (c0m42.get() != null) {
                C02S c02s = (C02S) c0m42.get();
                if (c02s == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                C02P c02p = c02s.A02;
                C24750yX.A0C(c02p);
                String authority = referrer.getAuthority();
                if (c02p == C02P.A0Q && authority != null) {
                    switch (authority.hashCode()) {
                        case -1547699361:
                            strA00 = "com.whatsapp";
                            if (authority.equals(strA00)) {
                                if (!"com.facebook.orca".equals(authority)) {
                                    String dataString = intent.getDataString();
                                    String stringExtra = intent.getStringExtra("funlid");
                                    String stringExtra2 = intent.getStringExtra("source_surface");
                                    String stringExtra3 = intent.getStringExtra("dest_intended_surface");
                                    C2R7 c2r7 = new C2R7("opened_from_family_app");
                                    c2r7.A0E("pigeon_reserved_keyword_module", "family_bridges");
                                    c2r7.A0E("source_package", authority);
                                    c2r7.A0E("dest_type", "android");
                                    c2r7.A0E("funnel_id", stringExtra);
                                    c2r7.A0E("source_surface", stringExtra2);
                                    c2r7.A0E("dest_intended_surface", stringExtra3);
                                    c2r7.A0E("url", dataString);
                                    if (dataString != null && (uriA02 = C0C4.A02(new AnonymousClass154(), dataString)) != null) {
                                        c2r7.A0E("funnel_id_from_url", uriA02.getQueryParameter("funlid"));
                                    }
                                    C35291fi c35291fi = (C35291fi) C273418w.A0D(c83563uN.A01);
                                    if (C83573uO.A00 == null) {
                                        synchronized (C83573uO.class) {
                                            if (C83573uO.A00 == null) {
                                                C83573uO.A00 = new C83573uO(c35291fi);
                                            }
                                        }
                                    }
                                    C83573uO.A00.A03(c2r7);
                                }
                            }
                            break;
                        case -662003450:
                            strA00 = AnonymousClass000.A00(20);
                            if (authority.equals(strA00)) {
                            }
                            break;
                        case 419128298:
                            strA00 = "com.facebook.wakizashi";
                            if (authority.equals(strA00)) {
                            }
                            break;
                        case 714499313:
                            strA00 = "com.facebook.katana";
                            if (authority.equals(strA00)) {
                            }
                            break;
                        case 908140028:
                            if (authority.equals("com.facebook.orca")) {
                            }
                            break;
                        default:
                            activityTracer = (ActivityTracer) c83483uB.A06.get();
                            ((C1CI) activityTracer.A02.get()).A01();
                            if (activityTracer.A00 == null) {
                                activityTracer.A03(fbUserSession2, "external_intent");
                            }
                            c0m4 = c83483uB.A07;
                            if (((C273618z) c0m4.get()).A04()) {
                                SettableFuture settableFuture = new SettableFuture();
                                ((C273618z) c0m4.get()).A03(new EWr(intent, referrer, c83483uB, settableFuture, num));
                                settableFutureA09 = settableFuture;
                            } else {
                                settableFutureA09 = C83483uB.A09(intent, referrer, c83483uB, num);
                            }
                            this.A05 = settableFutureA09;
                            C1E6.A0E(new C4LW() { // from class: X.3vE
                                @Override // p000X.C4LW
                                public void onFailure(Throwable th) {
                                    Intent intent2 = intent;
                                    AbstractIntentHandlerActivity abstractIntentHandlerActivity = this;
                                    C18960nH.A0P("AbstractIntentHandlerActivity", "Future failed for intent %s. Waiting for result: %b.", intent2, Boolean.valueOf(abstractIntentHandlerActivity.A01));
                                    abstractIntentHandlerActivity.finish();
                                }

                                @Override // p000X.C4LW
                                public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                                    String queryParameter;
                                    AbstractIntentHandlerActivity abstractIntentHandlerActivity = this;
                                    if (abstractIntentHandlerActivity.getCallingActivity() != null) {
                                        abstractIntentHandlerActivity.A01 = true;
                                        return;
                                    }
                                    Uri data = intent.getData();
                                    if (data != null && (queryParameter = data.getQueryParameter("_notif_data")) != null) {
                                        try {
                                            if (new JSONObject(queryParameter).getString(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM).equals("email")) {
                                                C4N9.A00((C4N9) AbstractC272018e.A05(131170), null, "email", data.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE), null, null, null, null, null, null);
                                            }
                                        } catch (JSONException e) {
                                            C18960nH.A0P("AbstractIntentHandlerActivity", "failed to convert \"%s\" to JSON.\nException: %s", queryParameter, e);
                                        }
                                    }
                                    abstractIntentHandlerActivity.finish();
                                }
                            }, settableFutureA09, this.A06);
                            if (intent.getAction() == null) {
                                if (intent.getAction().equals("android.intent.action.VIEW") || intent.getAction().equals("com.facebook.orca.notify.SECURE_VIEW")) {
                                    if (intent.hasExtra("thread_key")) {
                                        threadKeyA02 = (ThreadKey) intent.getParcelableExtra("thread_key");
                                    } else if (intent.hasExtra("thread_key_string")) {
                                        threadKeyA02 = ThreadKey.A0Q(intent.getStringExtra("thread_key_string"), true);
                                    } else if (!intent.hasExtra("user_id")) {
                                        return;
                                    } else {
                                        threadKeyA02 = ((C51S) C28231Dh.A01(this, 65901)).A02(Long.parseLong(intent.getStringExtra("user_id")));
                                    }
                                    if (threadKeyA02 != null) {
                                        C126565xc c126565xc = (C126565xc) AbstractC272018e.A05(100098);
                                        FbUserSession fbUserSession3 = this.A00;
                                        AnonymousClass066.A00(fbUserSession3);
                                        C24750yX.A0G(fbUserSession3, 0);
                                        if (!C126565xc.A00(threadKeyA02, c126565xc)) {
                                            C0M4 c0m43 = this.A03;
                                            AnonymousClass066.A00(c0m43);
                                            c0m43.get();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            }
        }
        activityTracer = (ActivityTracer) c83483uB.A06.get();
        ((C1CI) activityTracer.A02.get()).A01();
        if (activityTracer.A00 == null) {
        }
        c0m4 = c83483uB.A07;
        if (((C273618z) c0m4.get()).A04()) {
        }
        this.A05 = settableFutureA09;
        C1E6.A0E(new C4LW() { // from class: X.3vE
            @Override // p000X.C4LW
            public void onFailure(Throwable th) {
                Intent intent2 = intent;
                AbstractIntentHandlerActivity abstractIntentHandlerActivity = this;
                C18960nH.A0P("AbstractIntentHandlerActivity", "Future failed for intent %s. Waiting for result: %b.", intent2, Boolean.valueOf(abstractIntentHandlerActivity.A01));
                abstractIntentHandlerActivity.finish();
            }

            @Override // p000X.C4LW
            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                String queryParameter;
                AbstractIntentHandlerActivity abstractIntentHandlerActivity = this;
                if (abstractIntentHandlerActivity.getCallingActivity() != null) {
                    abstractIntentHandlerActivity.A01 = true;
                    return;
                }
                Uri data = intent.getData();
                if (data != null && (queryParameter = data.getQueryParameter("_notif_data")) != null) {
                    try {
                        if (new JSONObject(queryParameter).getString(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM).equals("email")) {
                            C4N9.A00((C4N9) AbstractC272018e.A05(131170), null, "email", data.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE), null, null, null, null, null, null);
                        }
                    } catch (JSONException e) {
                        C18960nH.A0P("AbstractIntentHandlerActivity", "failed to convert \"%s\" to JSON.\nException: %s", queryParameter, e);
                    }
                }
                abstractIntentHandlerActivity.finish();
            }
        }, settableFutureA09, this.A06);
        if (intent.getAction() == null) {
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        ListenableFuture listenableFuture = this.A05;
        if (listenableFuture != null) {
            listenableFuture.cancel(false);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) throws Exception {
        super.A30(intent);
        A1A(this);
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        A1B(fbUserSession, intent);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws Exception {
        super.A31(bundle);
        this.A00 = C18O.A0C().A03(this);
        if (bundle != null) {
            this.A01 = bundle.getBoolean("waiting_for_result_key");
        }
        A1A(this);
        if (this.A01) {
            return;
        }
        A1B(this.A00, getIntent());
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0301 A[SYNTHETIC] */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A33(Bundle bundle) throws JSONException {
        Uri data;
        String strA00;
        String string;
        Boolean boolValueOf;
        List listA0p;
        int length;
        int i;
        JSONObject jSONObject;
        String string2;
        ArrayList arrayListA0t;
        String str;
        ApplicationInfo applicationInfo;
        String str2;
        FbUserSession fbUserSessionA03 = C18O.A0C().A03(this);
        AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(114743));
        try {
            C83483uB c83483uB = new C83483uB(fbUserSessionA03, this);
            AbstractC272018e.A0D();
            this.A04 = c83483uB;
            this.A06 = (Executor) C272118f.A01(16398);
            this.A03 = C271918d.A00(67490);
            this.A02 = (C83533uG) AbstractC272018e.A05(100094);
            Context applicationContext = getApplicationContext();
            Intent intent = getIntent();
            if (applicationContext != null && intent != null) {
                C83533uG c83533uG = this.A02;
                Uri referrer = getReferrer();
                if (referrer != null && (data = intent.getData()) != null) {
                    C1BN.A06((InterfaceC90234Iy) AbstractC76803hP.A0G(applicationContext));
                    if (referrer.getScheme() != null && intent.getData() != null) {
                        if (C24750yX.areEqual(referrer.getScheme(), "http") || C24750yX.areEqual(referrer.getScheme(), "https")) {
                            strA00 = AnonymousClass000.A00(210);
                        } else {
                            strA00 = "android-app";
                            if (C24750yX.areEqual(referrer.getScheme(), "android-app")) {
                                try {
                                    if (!"android-app".equals(referrer.getScheme())) {
                                        throw AnonymousClass001.A0L("'android-app://' schema is required.");
                                    }
                                    String authority = referrer.getAuthority();
                                    if (authority == null || authority.length() == 0) {
                                        throw AnonymousClass001.A0L("package name cannot be empty.");
                                    }
                                    String authority2 = referrer.getAuthority();
                                    if (!C24750yX.areEqual(applicationContext.getPackageName(), authority2)) {
                                        if ("com.google.android.googlequicksearchbox".equals(authority2)) {
                                            strA00 = "quick-search";
                                        } else if (!"com.google.appcrawler".equals(authority2)) {
                                        }
                                    }
                                } catch (IllegalArgumentException e) {
                                    C273418w.A06(c83533uG.A02).softReport("DeepLinkingLogger", e);
                                }
                            }
                        }
                        PackageManager packageManager = applicationContext.getPackageManager();
                        if (!data.isOpaque()) {
                            C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A01(), C1OD.A03, "app_deeplink");
                            if (c62112rgA00.isSampled()) {
                                AnonymousClass089 anonymousClass089A00 = null;
                                try {
                                    arrayListA0t = AnonymousClass001.A0t();
                                } catch (Exception unused) {
                                }
                                if (packageManager != null) {
                                    Iterator<ResolveInfo> it = packageManager.queryIntentActivities(new Intent("android.intent.action.VIEW", data), 131072).iterator();
                                    while (it.hasNext()) {
                                        ActivityInfo activityInfo = it.next().activityInfo;
                                        if (activityInfo != null && (str = ((PackageItemInfo) activityInfo).name) != null && (applicationInfo = ((ComponentInfo) activityInfo).applicationInfo) != null && (str2 = ((PackageItemInfo) applicationInfo).packageName) != null && (str2.equals("com.facebook.katana") || str2.equals("com.facebook.wakizashi"))) {
                                            arrayListA0t.add(str);
                                        }
                                    }
                                    string = new JSONArray((Collection) arrayListA0t).toString();
                                } else {
                                    string = null;
                                }
                                HashMap mapA0w = AnonymousClass001.A0w();
                                try {
                                    C08800Hc c08800HcA00 = C0HZ.A00(intent, null, C83533uG.A03);
                                    if (c08800HcA00 != null && (jSONObject = c08800HcA00.A01) != null) {
                                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("extra_names");
                                        if (jSONArrayOptJSONArray == null) {
                                            jSONArrayOptJSONArray = new JSONArray();
                                        }
                                        int length2 = jSONArrayOptJSONArray.length();
                                        for (int i2 = 0; i2 < length2; i2++) {
                                            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                                            if (C24750yX.areEqual(jSONObject2.getString("name"), "extra_launch_uri")) {
                                                String string3 = jSONObject2.getString("name");
                                                Uri uri = Uri.parse(jSONObject2.optString("value"));
                                                C24750yX.A0C(uri);
                                                try {
                                                    JSONObject jSONObjectA01 = C0Ha.A00(uri, C83533uG.A04).A01();
                                                    string2 = new URI(jSONObjectA01.optString("scheme"), jSONObjectA01.optString("authority"), jSONObjectA01.optString("path", "/"), jSONObjectA01.optString("query", null), null).toString();
                                                } catch (URISyntaxException e2) {
                                                    C273418w.A06(c83533uG.A02).softReport("DeepLinkingLogger", e2);
                                                    string2 = "";
                                                }
                                                mapA0w.put(string3, string2);
                                            } else if (C24750yX.areEqual(jSONObject2.getString("name"), "is_from_messenger_e2ee_thread")) {
                                                C83533uG.A07 = jSONObject2.optBoolean("value");
                                            } else {
                                                mapA0w.put(jSONObject2.getString("name"), jSONObject2.optString("value"));
                                            }
                                        }
                                    }
                                } catch (JSONException e3) {
                                    C273418w.A06(c83533uG.A02).softReport("DeepLinkingLogger", e3);
                                }
                                c62112rgA00.A7f("launcher_type", strA00);
                                c62112rgA00.A7f("fb_session_id", intent.getStringExtra("fb_session_id"));
                                c62112rgA00.A7X(C0Ha.A00(data, (AbstractC83543uH.A01(data) && C18N.A1X(C18N.A0N(c83533uG.A00), 72339318124643383L)) ? C83533uG.A06 : C83533uG.A07 ? C83533uG.A05 : C83533uG.A04), "link_tag");
                                C0M4 c0m4 = c83533uG.A01;
                                if (C18N.A1X(C18N.A0N(c0m4), 18308775567970293L)) {
                                    boolean zA01 = false;
                                    if (intent.hasExtra("from_xma_click")) {
                                        zA01 = intent.getBooleanExtra("from_xma_click", false);
                                    } else if (!strA00.equals("fbm-thread") || !data.isOpaque()) {
                                        zA01 = data.getQueryParameter("mibextid") != null ? true : AbstractC83543uH.A01(data);
                                    }
                                    boolValueOf = Boolean.valueOf(zA01);
                                } else {
                                    boolValueOf = null;
                                }
                                c62112rgA00.A5N("is_shared", boolValueOf);
                                if (!AbstractC83543uH.A01(data)) {
                                    String strA03 = C24750yX.A03(referrer);
                                    String strBGD = ((MobileConfigUnsafeContext) C18N.A0N(c0m4)).BGD(18861138427314750L);
                                    C24750yX.A0C(strBGD);
                                    List listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(strBGD, 0);
                                    if (!listA04.isEmpty()) {
                                        ListIterator listIterator = listA04.listIterator(listA04.size());
                                        while (listIterator.hasPrevious()) {
                                            if (((String) listIterator.previous()).length() != 0) {
                                                listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                                                break;
                                            }
                                        }
                                        listA0p = C17700kr.A00;
                                        String[] strArr = (String[]) listA0p.toArray(new String[0]);
                                        length = strArr.length;
                                        i = 0;
                                        while (true) {
                                            if (i < length) {
                                                anonymousClass089A00 = C0Ha.A00(referrer, C83533uG.A04);
                                                break;
                                            }
                                            String str3 = strArr[i];
                                            C24750yX.A0G(str3, 1);
                                            if (strA03.endsWith(str3)) {
                                                break;
                                            } else {
                                                i++;
                                            }
                                        }
                                    } else {
                                        listA0p = C17700kr.A00;
                                        String[] strArr2 = (String[]) listA0p.toArray(new String[0]);
                                        length = strArr2.length;
                                        i = 0;
                                        while (true) {
                                            if (i < length) {
                                            }
                                            i++;
                                        }
                                    }
                                }
                                c62112rgA00.A7X(anonymousClass089A00, "referrer_uri");
                                c62112rgA00.A6Z("intent_extras", mapA0w);
                                c62112rgA00.A7f("web_trigger_sid", data.getQueryParameter("wtsid"));
                                c62112rgA00.A0E("is_from_catch_all_intent");
                                if (string != null) {
                                    c62112rgA00.A7f("matched_activities", string);
                                }
                                c62112rgA00.Beo();
                            }
                        }
                    }
                }
            }
            super.A33(bundle);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // p000X.InterfaceC75773db
    public Integer AeP() {
        return C0RG.A0N;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        setResult(i2, intent);
        finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("waiting_for_result_key", this.A01);
        C00F.A00(getApplicationContext());
    }
}
