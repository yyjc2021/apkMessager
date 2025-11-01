package com.facebook.rti.push.service;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.rti.mqtt.manager.MqttPushServiceDelegate;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.facebook.rti.push.service.FbnsServiceDelegate;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC066106z;
import p000X.AbstractC072209w;
import p000X.AbstractC07800Ch;
import p000X.AbstractC07930Cw;
import p000X.AbstractC09830Mx;
import p000X.AbstractC10760Rg;
import p000X.AbstractC14970eT;
import p000X.AbstractC254811k;
import p000X.AbstractC259413e;
import p000X.AbstractC260013k;
import p000X.AbstractServiceC24500xv;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.AnonymousClass116;
import p000X.AnonymousClass121;
import p000X.AnonymousClass129;
import p000X.AnonymousClass132;
import p000X.AnonymousClass165;
import p000X.AnonymousClass166;
import p000X.AnonymousClass168;
import p000X.C06V;
import p000X.C071709r;
import p000X.C071809s;
import p000X.C072009u;
import p000X.C072109v;
import p000X.C072409y;
import p000X.C07780Cf;
import p000X.C07840Cn;
import p000X.C07870Cq;
import p000X.C07890Cs;
import p000X.C07900Ct;
import p000X.C07920Cv;
import p000X.C0C8;
import p000X.C0Cy;
import p000X.C0DL;
import p000X.C0DM;
import p000X.C0DX;
import p000X.C0EH;
import p000X.C0G4;
import p000X.C0Q1;
import p000X.C0Q7;
import p000X.C0QB;
import p000X.C0RG;
import p000X.C10Z;
import p000X.C10l;
import p000X.C11B;
import p000X.C11E;
import p000X.C11F;
import p000X.C11H;
import p000X.C11I;
import p000X.C11L;
import p000X.C11M;
import p000X.C11N;
import p000X.C11S;
import p000X.C11T;
import p000X.C12A;
import p000X.C13I;
import p000X.C13J;
import p000X.C13P;
import p000X.C13Y;
import p000X.C14G;
import p000X.C14I;
import p000X.C14S;
import p000X.C14T;
import p000X.C14W;
import p000X.C15H;
import p000X.C15t;
import p000X.C16B;
import p000X.C16C;
import p000X.C16D;
import p000X.C16H;
import p000X.C16J;
import p000X.C16L;
import p000X.C16M;
import p000X.C16O;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C251710a;
import p000X.C251810b;
import p000X.C251910c;
import p000X.C252010d;
import p000X.C252310g;
import p000X.C252410h;
import p000X.C253110r;
import p000X.C254511h;
import p000X.C255811u;
import p000X.C256712d;
import p000X.C256912f;
import p000X.C257312j;
import p000X.C258212s;
import p000X.C259113b;
import p000X.C259713h;
import p000X.C261614a;
import p000X.C264415d;
import p000X.C264715h;
import p000X.C264815i;
import p000X.C264915j;
import p000X.C265015k;
import p000X.C265115l;
import p000X.C265515p;
import p000X.C265615q;
import p000X.C265715r;
import p000X.C265915u;
import p000X.ExecutorC253910z;
import p000X.InterfaceC252510i;
import p000X.InterfaceC258412u;
import p000X.InterfaceC264315c;
import p000X.InterfaceC266415z;
import p000X.MDp;
import p000X.OG9;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public class FbnsServiceDelegate extends MqttPushServiceDelegate {
    public static FbnsServiceDelegate A0E;
    public static final List A0F;
    public static final List A0G;
    public static final Map A0H;
    public C072109v A00;
    public FbnsAIDLService A01;
    public C264715h A02;
    public C265515p A03;
    public C265615q A04;
    public C15t A05;
    public C16B A06;
    public C16H A07;
    public C16L A08;
    public String A09;
    public Map A0A;
    public final InterfaceC258412u A0B;
    public final C265015k A0C;
    public final Object A0D;

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0X() throws Throwable {
        LinkedList<C16D> linkedListA01 = this.A07.A01();
        this.A07.A02();
        A0A(this, "credentials_updated", "", "", null, Collections.singletonMap("package_size", String.valueOf(linkedListA01.size())));
        C259113b c259113b = new C259113b();
        AbstractServiceC24500xv abstractServiceC24500xv = ((AbstractC09830Mx) this).A01;
        Context applicationContext = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext);
        C07890Cs c07890Cs = (C07890Cs) AbstractC07800Ch.A00;
        C24750yX.A0C(abstractServiceC24500xv.getApplicationContext());
        A0i(c259113b.A00(applicationContext, c07890Cs.A02()), C0RG.A05);
        for (C16D c16d : linkedListA01) {
            Intent intentA08 = AnonymousClass001.A08("com.facebook.rti.fbns.intent.REGISTER");
            intentA08.putExtra("pkg_name", c16d.A02);
            intentA08.putExtra("appid", c16d.A01);
            intentA08.setClassName(AbstractC09830Mx.A02(this), AnonymousClass001.A0Y(this));
            A07(intentA08, this);
        }
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0k(C14S c14s) throws Throwable {
        C16H c16h = this.A07;
        C07870Cq c07870Cq = c16h.A01;
        Context context = c16h.A00;
        Integer num = C0RG.A0N;
        boolean z = System.currentTimeMillis() - ((C07920Cv) AbstractC07930Cw.A00(context, c07870Cq, num)).getLong("auto_reg_retry", 0L) > 86400000;
        if (C14S.FAILED_CONNECTION_REFUSED_BAD_USER_NAME_OR_PASSWORD.equals(c14s) && z) {
            C16H c16h2 = this.A07;
            C11S c11sAQE = AbstractC07930Cw.A00(c16h2.A00, c16h2.A01, num).AQE();
            c11sAQE.CkC("auto_reg_retry", System.currentTimeMillis());
            c11sAQE.AGz();
            LinkedList<C16D> linkedListA01 = this.A07.A01();
            this.A07.A02();
            A0A(this, "authfail_auto_register", "", "", null, Collections.singletonMap("package_size", String.valueOf(linkedListA01.size())));
            for (C16D c16d : linkedListA01) {
                Intent intentA08 = AnonymousClass001.A08("com.facebook.rti.fbns.intent.REGISTER");
                intentA08.putExtra("pkg_name", c16d.A02);
                intentA08.putExtra("appid", c16d.A01);
                intentA08.setClassName(AbstractC09830Mx.A02(this), AnonymousClass001.A0Y(this));
                A07(intentA08, this);
            }
        }
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public boolean A0n(Intent intent) {
        if (intent == null) {
            return true;
        }
        String strA00 = C072109v.A00(intent);
        if (AbstractC09830Mx.A02(this).equals(strA00)) {
            return true;
        }
        this.A08.A00("verify_sender_failed", strA00);
        return false;
    }

    public synchronized void A0r(ArrayList arrayList) {
        Iterator it = this.A07.A01().iterator();
        while (it.hasNext()) {
            arrayList.add(((C16D) it.next()).A02);
        }
    }

    private AnonymousClass166 A04(String str) {
        AnonymousClass166 anonymousClass166;
        synchronized (this.A0D) {
            HashMap mapA0w = AnonymousClass001.A0w();
            if (TextUtils.isEmpty(str) || !mapA0w.containsKey(str)) {
                str = "default";
            }
            Map map = this.A0A;
            if (map.containsKey(str)) {
                anonymousClass166 = (AnonymousClass166) map.get(str);
            } else {
                anonymousClass166 = new AnonymousClass166();
                map.put(str, anonymousClass166);
            }
        }
        return anonymousClass166;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A07(Intent intent, FbnsServiceDelegate fbnsServiceDelegate) throws Throwable {
        String strA0e;
        String strEncodeToString;
        String stringExtra = intent.getStringExtra("pkg_name");
        String stringExtra2 = intent.getStringExtra("appid");
        boolean booleanExtra = intent.getBooleanExtra("local_generation", false);
        HashMap mapA0w = AnonymousClass001.A0w();
        boolean zHasExtra = intent.hasExtra("push_renew_trigger");
        String str = XplatRemoteAsset.UNKNOWN;
        String stringExtra3 = zHasExtra ? intent.getStringExtra("push_renew_trigger") : XplatRemoteAsset.UNKNOWN;
        fbnsServiceDelegate.A05.A00(stringExtra);
        if (!((MqttPushServiceDelegate) fbnsServiceDelegate).A0A.get()) {
            C18960nH.A0E("FbnsServiceDelegate", "service/register/not_started");
            A0A(fbnsServiceDelegate, "reg_fail", stringExtra, stringExtra2, "service not started", mapA0w);
        }
        A0A(fbnsServiceDelegate, "reg_called", stringExtra, stringExtra2, null, mapA0w);
        C16H c16h = fbnsServiceDelegate.A07;
        if (!(!TextUtils.isEmpty(stringExtra))) {
            throw new IllegalArgumentException();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference(null);
        C07920Cv c07920Cv = (C07920Cv) AbstractC07930Cw.A00(c16h.A00, c16h.A01, C0RG.A1G);
        C24750yX.A0G(stringExtra, 0);
        String string = c07920Cv.getString(stringExtra, "");
        if (TextUtils.isEmpty(string)) {
            countDownLatch.countDown();
        } else {
            try {
                C16D c16dA00 = C16D.A00(string);
                if (!c16dA00.A04) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    atomicReference.set(c16dA00.A03);
                    long jLongValue = c16dA00.A00.longValue();
                    if (jLongValue + 86400000 < jCurrentTimeMillis || jLongValue > jCurrentTimeMillis) {
                        atomicReference.set(null);
                    }
                }
                countDownLatch.countDown();
            } catch (JSONException e) {
                C18960nH.A0Q("RegistrationState", e, "Parse failed");
                countDownLatch.countDown();
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e2) {
            C18960nH.A0K("RegistrationState", "Waiting for latch was interrupted", e2, e2);
        }
        String str2 = (String) atomicReference.get();
        if (!TextUtils.isEmpty(str2)) {
            if (stringExtra3 != null) {
                str = stringExtra3;
            }
            A09(fbnsServiceDelegate, stringExtra, str2, str);
            A0A(fbnsServiceDelegate, "cache_hit", stringExtra, stringExtra2, null, mapA0w);
            return;
        }
        if (booleanExtra && C0G4.A02(AbstractC09830Mx.A02(fbnsServiceDelegate))) {
            if (((C07890Cs) AbstractC07800Ch.A00).A09.contains(stringExtra)) {
                String str3 = (String) ((Pair) ((MqttPushServiceDelegate) fbnsServiceDelegate).A09.A0J.Av8()).first;
                if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(fbnsServiceDelegate.A09)) {
                    strA0e = null;
                    if (!TextUtils.isEmpty(strA0e)) {
                        if (stringExtra3 != null) {
                            str = stringExtra3;
                        }
                        A09(fbnsServiceDelegate, stringExtra, strA0e, str);
                        return;
                    }
                } else {
                    String str4 = fbnsServiceDelegate.A09;
                    if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(stringExtra)) {
                        strEncodeToString = null;
                        if (strEncodeToString == null) {
                            StringBuilder sbA0o = AnonymousClass001.A0o("{");
                            sbA0o.append("\"k\":");
                            sbA0o.append(AbstractC10760Rg.A0k("\"", strEncodeToString, "\""));
                            sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            sbA0o.append("\"v\":");
                            sbA0o.append(0);
                            sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            sbA0o.append("\"t\":");
                            sbA0o.append(AbstractC10760Rg.A0k("\"", "fbns-b64", "\""));
                            strA0e = AnonymousClass001.A0e("}", sbA0o);
                        } else {
                            strA0e = null;
                        }
                        if (TextUtils.isEmpty(strA0e)) {
                        }
                        if (!TextUtils.isEmpty(strA0e)) {
                        }
                    } else {
                        StringBuilder sbA0o2 = AnonymousClass001.A0o("{");
                        sbA0o2.append("\"pn\":");
                        sbA0o2.append(AbstractC10760Rg.A0k("\"", stringExtra, "\""));
                        sbA0o2.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        sbA0o2.append("\"di\":");
                        sbA0o2.append(AbstractC10760Rg.A0k("\"", str4, "\""));
                        sbA0o2.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        sbA0o2.append("\"ai\":");
                        sbA0o2.append("567310203415052");
                        sbA0o2.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        sbA0o2.append("\"ck\":");
                        sbA0o2.append(AbstractC10760Rg.A0k("\"", str3, "\""));
                        try {
                            strEncodeToString = Base64.encodeToString(AnonymousClass001.A0e("}", sbA0o2).getBytes(), 2);
                        } catch (AssertionError unused) {
                        }
                        if (strEncodeToString == null) {
                        }
                        if (TextUtils.isEmpty(strA0e)) {
                        }
                        if (!TextUtils.isEmpty(strA0e)) {
                        }
                    }
                }
            }
        }
        A08(fbnsServiceDelegate, stringExtra, stringExtra2);
    }

    public static void A09(FbnsServiceDelegate fbnsServiceDelegate, String str, String str2, String str3) throws Throwable {
        fbnsServiceDelegate.A05.A00(str);
        Intent intentA03 = A03(C0RG.A00, str, "registered", str2, null);
        intentA03.putExtra("push_renew_trigger", str3);
        fbnsServiceDelegate.A06(intentA03);
    }

    public static void A0A(FbnsServiceDelegate fbnsServiceDelegate, String str, String str2, String str3, String str4, Map map) {
        String str5 = str2;
        fbnsServiceDelegate.A08.A01("registrations", new String[]{str, str5}, 1L);
        C264715h c264715h = fbnsServiceDelegate.A02;
        long j = ((MqttPushServiceDelegate) fbnsServiceDelegate).A00;
        boolean zA00 = ((MqttPushServiceDelegate) fbnsServiceDelegate).A07.A00();
        long j2 = ((MqttPushServiceDelegate) fbnsServiceDelegate).A07.A05.get();
        C11T c11t = c264715h.A02;
        String str6 = C0Q7.A02.mPrefKey;
        C24750yX.A0G(str6, 0);
        boolean z = ((C07920Cv) c11t).getBoolean(str6, false);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = jElapsedRealtime - c264715h.A00;
        long j4 = jElapsedRealtime - j;
        long jA00 = jElapsedRealtime - C256712d.A00(c264715h.A05);
        long j5 = jElapsedRealtime - j2;
        if (j2 < 0) {
            j5 = 0;
        }
        String str7 = c264715h.A07;
        String string = c264715h.A04.A03;
        if (string == null) {
            string = Locale.getDefault().toString();
        }
        C16O c16o = new C16O("fbns_push_registration_lifecycle", str7, string, Build.MODEL, Build.MANUFACTURER);
        c16o.A08 = str;
        if (str5 == null) {
            str5 = "";
        }
        c16o.A07 = str5;
        c16o.A05 = str4;
        c16o.A00 = jElapsedRealtime;
        c16o.A04 = j3;
        c16o.A01 = j4;
        c16o.A02 = jA00;
        c16o.A03 = j5;
        c16o.A0A = zA00;
        c16o.A06 = str3;
        c16o.A09 = z;
        c16o.A04(map);
        c16o.toString();
        c264715h.A01.Cqe(c16o);
    }

    public static void A0B(FbnsServiceDelegate fbnsServiceDelegate, String str, String str2, String str3, String str4, Map map, long j) {
        fbnsServiceDelegate.A08.A01("notifications", new String[]{str, str3}, 1L);
        C264715h c264715h = fbnsServiceDelegate.A02;
        long j2 = ((MqttPushServiceDelegate) fbnsServiceDelegate).A00;
        boolean zA00 = ((MqttPushServiceDelegate) fbnsServiceDelegate).A07.A00();
        long j3 = ((MqttPushServiceDelegate) fbnsServiceDelegate).A07.A05.get();
        C11T c11t = c264715h.A02;
        String str5 = C0Q7.A02.mPrefKey;
        C24750yX.A0G(str5, 0);
        boolean z = ((C07920Cv) c11t).getBoolean(str5, false);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j4 = jElapsedRealtime - c264715h.A00;
        long j5 = jElapsedRealtime - j2;
        long jA00 = jElapsedRealtime - C256712d.A00(c264715h.A05);
        long j6 = jElapsedRealtime - j3;
        if (j3 < 0) {
            j6 = 0;
        }
        String str6 = c264715h.A07;
        String string = c264715h.A04.A03;
        if (string == null) {
            string = Locale.getDefault().toString();
        }
        C16M c16m = new C16M("fbns_push_notification_lifecycle", str6, string, Build.MODEL, Build.MANUFACTURER);
        c16m.A08 = str;
        c16m.A07 = str3;
        c16m.A09 = str2;
        c16m.A01 = jElapsedRealtime;
        c16m.A05 = j4;
        c16m.A02 = j5;
        c16m.A03 = jA00;
        c16m.A04 = j6;
        c16m.A0B = zA00;
        c16m.A06 = str4;
        c16m.A00 = j;
        c16m.A0A = z;
        c16m.A04(map);
        c16m.toString();
        c264715h.A01.Cqe(c16m);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0C(String str, String str2, String str3) {
        boolean z;
        C16L c16l = this.A08;
        if (c16l != null) {
            c16l.A01("services", new String[]{str, AbstractC09830Mx.A02(this), str2}, 1L);
        }
        C264715h c264715h = this.A02;
        if (c264715h != null) {
            boolean z2 = super.A0A.get();
            long j = ((MqttPushServiceDelegate) this).A00;
            C256912f c256912f = super.A07;
            if (c256912f != null) {
                z = c256912f.A00();
            }
            C256912f c256912f2 = super.A07;
            c264715h.A01(str, str2, str3, null, j, c256912f2 != null ? c256912f2.A05.get() : 0L, z2, z);
        }
    }

    @Override // p000X.AbstractC09830Mx
    public IBinder A0I(Intent intent) throws NumberFormatException {
        intent.toString();
        A0C("bind", intent.getAction(), intent.getStringExtra("caller"));
        C072109v c072109v = this.A00;
        C11B c11b = new C11B();
        c11b.A01 = c072109v;
        c11b.A00 = intent;
        c11b.A02 = "fbns_aidl_auth_domain";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA00 = C072109v.A00(intent);
        if (c11b.BcY()) {
            this.A08.A01("fbns_ipc_auth", new String[]{"authorised", "secure", strA00, intent.getAction()}, 1L);
            return this.A01;
        }
        C18960nH.A0N("FbnsServiceDelegate", "onBind invalid signature: %s", intent.toString());
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("cntr", AbstractC09830Mx.A02(this));
        mapA0w.put("clr", strA00);
        C072109v c072109v2 = this.A00;
        int i = 0;
        if (strA00 != null) {
            try {
                PackageManager packageManager = c072109v2.A00.getPackageManager();
                if (packageManager != null) {
                    i = Integer.parseInt(packageManager.getPackageInfo(strA00, 0).versionName.split("\\.", 2)[0]);
                }
            } catch (PackageManager.NameNotFoundException e) {
                C18960nH.A0H("FbnsSecurityContextHelper", "requested package not found on the device", e);
            } catch (NumberFormatException e2) {
                C18960nH.A0K("FbnsSecurityContextHelper", "Failed to parse major version for package: %s", e2, strA00);
            }
        }
        mapA0w.put("ver", String.valueOf(i));
        C264715h c264715h = this.A02;
        boolean z = super.A0A.get();
        c264715h.A01("bind", "TRUSTED_APP_AUTH_INVALID", intent.getAction(), mapA0w, ((MqttPushServiceDelegate) this).A00, super.A07.A05.get(), z, super.A07.A00());
        this.A08.A01("fbns_ipc_auth", new String[]{"unauthorized", "secure", strA00, intent.getAction()}, 1L);
        return null;
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate, com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate
    public void A0R(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        try {
            printWriter.println(AbstractC10760Rg.A0k("[ ", "FbnsServiceDelegate", " ]"));
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Context applicationContext = ((AbstractC09830Mx) this).A01.getApplicationContext();
            C24750yX.A0C(applicationContext);
            C0G4.A01(applicationContext, arrayListA0t, arrayListA0t2);
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            A0r(arrayListA0t3);
            printWriter.println(AnonymousClass001.A0Z(arrayListA0t, "validCompatibleApps=", AnonymousClass001.A0k()));
            printWriter.println(AnonymousClass001.A0Z(arrayListA0t2, "enabledCompatibleApps=", AnonymousClass001.A0k()));
            printWriter.println(AnonymousClass001.A0Z(arrayListA0t3, "registeredApps=", AnonymousClass001.A0k()));
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("notificationCounter=");
            printWriter.println(AnonymousClass001.A0b(super.A05.A0D, sbA0k));
        } catch (Exception unused) {
        }
        super.A0R(fileDescriptor, printWriter, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public C13P A0S() {
        int i;
        FbnsServiceDelegate fbnsServiceDelegate = A0E;
        if (fbnsServiceDelegate != null) {
            fbnsServiceDelegate.A0Y();
        }
        A0E = this;
        C07890Cs c07890Cs = (C07890Cs) AbstractC07800Ch.A00;
        AbstractServiceC24500xv abstractServiceC24500xv = ((AbstractC09830Mx) this).A01;
        C24750yX.A0C(abstractServiceC24500xv.getApplicationContext());
        C07870Cq c07870CqA02 = c07890Cs.A02();
        Context applicationContext = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext);
        C265515p c265515p = new C265515p();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US);
        c265515p.A04 = simpleDateFormat;
        c265515p.A05 = AnonymousClass001.A0t();
        c265515p.A08 = null;
        c265515p.A03 = null;
        c265515p.A01 = applicationContext;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("America/Los_Angeles"));
        C11T c11tA00 = c07870CqA02.A00(applicationContext, "Fbnslite_Flytrap");
        c265515p.A02 = c11tA00;
        c265515p.A07 = Executors.newSingleThreadScheduledExecutor();
        final int i2 = 1;
        c265515p.A06 = new CountDownLatch(1);
        final int i3 = 0;
        c265515p.A00 = ((C07920Cv) c11tA00).getInt("CurrentFile", 0);
        c265515p.A06.countDown();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c265515p;
        C10l c10l = new C10l(this, i3) { // from class: X.18D

            /* renamed from: $t */
            public final int f79$t;
            public final Object A00;

            {
                this.f79$t = i3;
                this.A00 = this;
            }

            @Override // p000X.C10l
            public /* bridge */ /* synthetic */ Object get() {
                switch (this.f79$t) {
                    case 0:
                        return Long.valueOf(1 << 7);
                    case 1:
                        return null;
                    default:
                        return false;
                }
            }
        };
        C10l c10l2 = new C10l(this, i2) { // from class: X.18D

            /* renamed from: $t */
            public final int f79$t;
            public final Object A00;

            {
                this.f79$t = i2;
                this.A00 = this;
            }

            @Override // p000X.C10l
            public /* bridge */ /* synthetic */ Object get() {
                switch (this.f79$t) {
                    case 0:
                        return Long.valueOf(1 << 7);
                    case 1:
                        return null;
                    default:
                        return false;
                }
            }
        };
        final int i4 = 2;
        C10l c10l3 = new C10l(this, i4) { // from class: X.18D

            /* renamed from: $t */
            public final int f79$t;
            public final Object A00;

            {
                this.f79$t = i4;
                this.A00 = this;
            }

            @Override // p000X.C10l
            public /* bridge */ /* synthetic */ Object get() {
                switch (this.f79$t) {
                    case 0:
                        return Long.valueOf(1 << 7);
                    case 1:
                        return null;
                    default:
                        return false;
                }
            }
        };
        Context applicationContext2 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext2);
        C072109v c072109v = new C072109v(applicationContext2, null, C11L.A01(new Object() { // from class: X.164
        }), null);
        boolean zA02 = C0G4.A02(AbstractC09830Mx.A02(this));
        C071809s c071809s = c07890Cs.A00;
        if (c071809s.A00 == null) {
            throw AnonymousClass001.A0T("MqttIdManagerBuilder not bound in Fbns Config Manager");
        }
        c071809s.A00();
        Context applicationContext3 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext3);
        C16J c16j = new C16J();
        c16j.A02 = C258212s.A01;
        c16j.A03 = new CountDownLatch(1);
        c16j.A04 = zA02;
        c16j.A00 = applicationContext3;
        Integer num = C0RG.A0j;
        C11T c11tA002 = AbstractC07930Cw.A00(applicationContext3, c07870CqA02, num);
        c16j.A01 = c11tA002;
        c16j.A02 = new C258212s(((C07920Cv) c11tA002).getString("/settings/mqtt/id/mqtt_device_id", ""), ((C07920Cv) c16j.A01).getString("/settings/mqtt/id/mqtt_device_secret", ""), Long.valueOf(((C07920Cv) c16j.A01).getLong("/settings/mqtt/id/timestamp", Long.MAX_VALUE)).longValue());
        c16j.A03.countDown();
        C16J.A00(c16j);
        String str = (String) ((Pair) c16j.A02).first;
        if ((str == null || str.equals("")) && c16j.A04) {
            c16j.DHR(new C258212s(AbstractC066106z.A00().toString(), "", System.currentTimeMillis()));
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c16j.getDeviceId();
        Context applicationContext4 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext4);
        final C264915j c264915j = new C264915j();
        c264915j.A00 = applicationContext4;
        String packageName = applicationContext4.getPackageName();
        if (!packageName.contains("com.instagram.lite")) {
            packageName.contains("com.instagram.android");
        }
        c264915j.A01 = new C07780Cf(AnonymousClass001.A15());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Context applicationContext5 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext5);
        Integer num2 = C0RG.A01;
        C11T c11tA003 = AbstractC07930Cw.A00(applicationContext5, c07870CqA02, num2);
        Context applicationContext6 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext6);
        int i5 = C0DM.A00(applicationContext6).A02 ^ true ? 1 : HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        C11S c11sAQE = c11tA003.AQE();
        boolean z = new Random().nextInt(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS) < i5;
        C0Q7 c0q7 = C0Q7.A0A;
        c0q7.A01(c11sAQE, Integer.valueOf(i5));
        C0Q7.A09.A01(c11sAQE, Boolean.valueOf(z));
        Iterator itA12 = AnonymousClass001.A12(A0H);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Object value = entryA13.getValue();
            if (value != null && !c0q7.mWrapper.A00().isInstance(value)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                AnonymousClass001.A1D(value, "Cannot cast", sbA0k);
                throw new ClassCastException(sbA0k.toString());
            }
            c0q7.mWrapper.A03(c11sAQE, value, AbstractC10760Rg.A0k("LOG_SR", "/", strA0j));
        }
        c11sAQE.AGz();
        final AtomicInteger atomicInteger = new AtomicInteger(-1);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        C0Q7 c0q72 = C0Q7.A08;
        InterfaceC252510i interfaceC252510i = new InterfaceC252510i() { // from class: X.15w
            @Override // p000X.InterfaceC252510i
            public final void onResult(Object obj) {
                AtomicInteger atomicInteger2 = atomicInteger;
                CountDownLatch countDownLatch2 = countDownLatch;
                FbnsServiceDelegate fbnsServiceDelegate2 = FbnsServiceDelegate.A0E;
                atomicInteger2.set(((Number) obj).intValue());
                countDownLatch2.countDown();
            }
        };
        if (!c0q72.mWrapper.A00().isInstance(-1)) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            AnonymousClass001.A1D(-1, "Cannot cast", sbA0k2);
            throw new ClassCastException(sbA0k2.toString());
        }
        c0q72.mWrapper.A04(interfaceC252510i, c11tA003, -1, c0q72.mPrefKey);
        try {
            AnonymousClass002.A0I(countDownLatch);
        } catch (InterruptedException e) {
            C18960nH.A0H("FbnsServiceDelegate", "Waiting for current health sample rate fetch in initHealthStatsAnalytics was interrupted", e);
        }
        int i6 = atomicInteger.get();
        if (i6 < 0 || i6 > 10000) {
            Context applicationContext7 = abstractServiceC24500xv.getApplicationContext();
            C24750yX.A0C(applicationContext7);
            i = C0DM.A00(applicationContext7).A02 ^ true ? 1 : HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
            Integer numValueOf = Integer.valueOf(i);
            C11S c11sAQE2 = c11tA003.AQE();
            c0q72.A01(c11sAQE2, numValueOf);
            c11sAQE2.AGz();
        } else {
            i = i6;
        }
        AtomicLong atomicLong = new AtomicLong(-1L);
        CountDownLatch countDownLatch2 = new CountDownLatch(1);
        String str2 = C0Q7.A01.mPrefKey;
        C24750yX.A0G(str2, 0);
        try {
            atomicLong.set(Long.parseLong(((C07920Cv) c11tA003).getString(str2, "")));
        } catch (NumberFormatException unused) {
        }
        countDownLatch2.countDown();
        try {
            AnonymousClass002.A0I(countDownLatch2);
        } catch (InterruptedException e2) {
            C18960nH.A0H("FbnsServiceDelegate", "Waiting for logger user id fetch was interrupted", e2);
        }
        Long lValueOf = Long.valueOf(atomicLong.get());
        C16B c16b = new C16B();
        c16b.A00 = c11tA003;
        this.A06 = c16b;
        boolean z2 = new Random().nextInt(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS) < i;
        C071809s c071809s2 = c07890Cs.A03;
        if (c071809s2.A00 == null) {
            throw AnonymousClass001.A0T("IMqttStatsLogSwitcher not bound in FBNS Config Manager");
        }
        C07840Cn c07840Cn = (C07840Cn) c071809s2.A00();
        Context applicationContext8 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext8);
        c07840Cn.A00 = z2;
        Executor executor = C252310g.A04;
        C10l c10l4 = new C10l(c264915j, this, i2) { // from class: X.18E

            /* renamed from: $t */
            public final int f80$t;
            public final Object A00;
            public final Object A01;

            {
                this.f80$t = i2;
                this.A00 = this;
                this.A01 = c264915j;
            }

            @Override // p000X.C10l
            public /* bridge */ /* synthetic */ Object get() {
                return ((C264915j) this.A01).A01.A0T;
            }
        };
        final C252310g c252310g = new C252310g();
        c252310g.A03 = new AtomicBoolean(false);
        C0DM c0dmA00 = C0DM.A00(applicationContext8);
        C0EH c0eh = new C0EH(applicationContext8, c0dmA00, "MQTT", null, null);
        C251710a c251710a = new C251710a();
        c251710a.A00 = c10l4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA01 = c0eh.A01();
        C10Z c10z = new C10Z();
        c10z.A01 = "725056107548211|0e20c3123a90c76c02c901b7415ff67f";
        c10z.A00 = c251710a;
        c10z.A02 = strA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c252310g.A01 = c10z;
        final Looper mainLooper = applicationContext8.getMainLooper();
        c252310g.A00 = new Handler(mainLooper, c252310g, i3) { // from class: X.17O

            /* renamed from: $t */
            public final int f28$t;
            public final Object A00;

            {
                this.f28$t = i3;
                this.A00 = c252310g;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i7 = this.f28$t;
                int i8 = message.what;
                if (i7 != 0) {
                    if (i8 == 1) {
                        final C253110r c253110r = (C253110r) this.A00;
                        C253110r.A01(c253110r, new Runnable() { // from class: X.10p
                            public static final String __redex_internal_original_name = "DefaultAnalyticsLogger$StoreBatchRunnable";

                            @Override // java.lang.Runnable
                            public void run() {
                                C253110r.A00(c253110r);
                            }
                        });
                        C253110r.A01(c253110r, new Runnable() { // from class: X.10q
                            public static final String __redex_internal_original_name = "DefaultAnalyticsLogger$UploadRunnable";

                            /* JADX WARN: Removed duplicated region for block: B:46:0x00ea A[LOOP:0: B:18:0x005c->B:46:0x00ea, LOOP_END] */
                            /* JADX WARN: Removed duplicated region for block: B:66:0x00e3 A[SYNTHETIC] */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public void run() throws Throwable {
                                Pair pairCreate;
                                C10Y c10y;
                                InputStreamReader inputStreamReader;
                                int iA00;
                                C253110r c253110r2 = c253110r;
                                ExecutorC253910z executorC253910z = C253110r.A0F;
                                C252010d c252010d = c253110r2.A04;
                                C252310g c252310g2 = c252010d.A01;
                                c252310g2.A00(new C10Y("upload_event_attempted", 1L));
                                File file = c252010d.A02;
                                if (file.exists()) {
                                    File[] fileArrListFiles = file.listFiles();
                                    long jA07 = 0;
                                    if (fileArrListFiles == null) {
                                        C18960nH.A0E("AnalyticsUploader", !file.exists() ? "directory_not_found" : file.isFile() ? "directory_is_file" : "directory_unknown_error");
                                    } else {
                                        for (File file2 : fileArrListFiles) {
                                            boolean z3 = false;
                                            try {
                                                inputStreamReader = new InputStreamReader(new FileInputStream(file2), "UTF-8");
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                            try {
                                                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                                                char[] cArr = new char[1024];
                                                while (true) {
                                                    int i9 = inputStreamReader.read(cArr);
                                                    if (i9 == -1) {
                                                        break;
                                                    } else {
                                                        sbA0k3.append(cArr, 0, i9);
                                                    }
                                                }
                                                String string = sbA0k3.toString();
                                                try {
                                                    try {
                                                        inputStreamReader.close();
                                                    } catch (IOException e3) {
                                                        C18960nH.A0Q("AnalyticsUploader", e3, "Unable to read file");
                                                        pairCreate = Pair.create(false, 0L);
                                                    }
                                                } catch (IOException unused2) {
                                                }
                                                try {
                                                    iA00 = c252010d.A00.A00(string);
                                                } catch (Exception unused3) {
                                                }
                                                if (iA00 == 200) {
                                                    try {
                                                        if (!file2.delete()) {
                                                            C18960nH.A0O("AnalyticsUploader", "File %s was not deleted", file2);
                                                        }
                                                    } catch (Exception unused4) {
                                                    }
                                                    z3 = true;
                                                    pairCreate = Pair.create(Boolean.valueOf(z3), Long.valueOf(string.length()));
                                                    if (AnonymousClass001.A1U(pairCreate.first)) {
                                                        c10y = new C10Y("uploaded_log_event_file_size_in_bytes", jA07);
                                                        break;
                                                    }
                                                    jA07 += AnonymousClass001.A07(pairCreate.second);
                                                } else {
                                                    if (iA00 == 200) {
                                                        z3 = true;
                                                    }
                                                    pairCreate = Pair.create(Boolean.valueOf(z3), Long.valueOf(string.length()));
                                                    if (AnonymousClass001.A1U(pairCreate.first)) {
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                try {
                                                    inputStreamReader.close();
                                                } catch (IOException unused5) {
                                                }
                                                throw th;
                                            }
                                        }
                                    }
                                    c252310g2.A00(new C10Y("uploaded_log_event_file_size_in_bytes", jA07));
                                    c10y = new C10Y("upload_event_succeeded", 1L);
                                    c252310g2.A00(c10y);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                if (i8 == 1) {
                    C252310g c252310g2 = (C252310g) this.A00;
                    Executor executor2 = C252310g.A04;
                    c252310g2.A03.set(false);
                    C252310g.A04.execute(new RunnableC252210f(c252310g2));
                }
            }
        };
        String str3 = c0dmA00.A01;
        String str4 = c0dmA00.A00;
        C252410h c252410h = new C252410h();
        c252410h.A01 = 0L;
        c252410h.A00 = 0;
        c252410h.A02 = "567310203415052";
        c252410h.A03 = str3;
        c252410h.A04 = str4;
        c252410h.A06 = UUID.randomUUID();
        c252410h.A05 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c252310g.A02 = c252410h;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0EH c0eh2 = new C0EH(applicationContext8, C0DM.A00(applicationContext8), "MQTT", null, null);
        final String deviceId = c16j.getDeviceId();
        Context applicationContext9 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext9);
        C265915u c265915u = new C265915u();
        c265915u.A00 = c11tA003;
        String strA00 = AbstractC260013k.A00(A0U());
        C10l c10l5 = new C10l(c264915j, this, i3) { // from class: X.18E

            /* renamed from: $t */
            public final int f80$t;
            public final Object A00;
            public final Object A01;

            {
                this.f80$t = i3;
                this.A00 = this;
                this.A01 = c264915j;
            }

            @Override // p000X.C10l
            public /* bridge */ /* synthetic */ Object get() {
                return ((C264915j) this.A01).A01.A0T;
            }
        };
        ExecutorC253910z executorC253910z = C253110r.A0F;
        C0DM c0dmA002 = C0DM.A00(applicationContext9);
        C0EH c0eh3 = new C0EH(applicationContext9, c0dmA002, "MQTT", null, null);
        C10l c10l6 = new C10l() { // from class: X.10m
            @Override // p000X.C10l
            public /* bridge */ /* synthetic */ Object get() {
                String str5 = deviceId;
                return TextUtils.isEmpty(str5) ? "unset" : str5;
            }
        };
        String strA012 = c0eh3.A01();
        String str5 = c0dmA002.A01;
        String str6 = c0dmA002.A00;
        final C253110r c253110r = new C253110r();
        c253110r.A0D = new ConcurrentLinkedQueue();
        c253110r.A0E = new AtomicBoolean(false);
        c253110r.A00 = applicationContext9;
        c253110r.A06 = c11tA003;
        c253110r.A07 = c10l6;
        c253110r.A0C = str6;
        c253110r.A0B = str5;
        c253110r.A0A = "567310203415052";
        c253110r.A05 = c252310g;
        final Looper mainLooper2 = applicationContext9.getMainLooper();
        c253110r.A01 = new Handler(mainLooper2, c253110r, i2) { // from class: X.17O

            /* renamed from: $t */
            public final int f28$t;
            public final Object A00;

            {
                this.f28$t = i2;
                this.A00 = c253110r;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i7 = this.f28$t;
                int i8 = message.what;
                if (i7 != 0) {
                    if (i8 == 1) {
                        final C253110r c253110r2 = (C253110r) this.A00;
                        C253110r.A01(c253110r2, new Runnable() { // from class: X.10p
                            public static final String __redex_internal_original_name = "DefaultAnalyticsLogger$StoreBatchRunnable";

                            @Override // java.lang.Runnable
                            public void run() {
                                C253110r.A00(c253110r2);
                            }
                        });
                        C253110r.A01(c253110r2, new Runnable() { // from class: X.10q
                            public static final String __redex_internal_original_name = "DefaultAnalyticsLogger$UploadRunnable";

                            /* JADX WARN: Removed duplicated region for block: B:46:0x00ea A[LOOP:0: B:18:0x005c->B:46:0x00ea, LOOP_END] */
                            /* JADX WARN: Removed duplicated region for block: B:66:0x00e3 A[SYNTHETIC] */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public void run() throws Throwable {
                                Pair pairCreate;
                                C10Y c10y;
                                InputStreamReader inputStreamReader;
                                int iA00;
                                C253110r c253110r22 = c253110r2;
                                ExecutorC253910z executorC253910z2 = C253110r.A0F;
                                C252010d c252010d = c253110r22.A04;
                                C252310g c252310g2 = c252010d.A01;
                                c252310g2.A00(new C10Y("upload_event_attempted", 1L));
                                File file = c252010d.A02;
                                if (file.exists()) {
                                    File[] fileArrListFiles = file.listFiles();
                                    long jA07 = 0;
                                    if (fileArrListFiles == null) {
                                        C18960nH.A0E("AnalyticsUploader", !file.exists() ? "directory_not_found" : file.isFile() ? "directory_is_file" : "directory_unknown_error");
                                    } else {
                                        for (File file2 : fileArrListFiles) {
                                            boolean z3 = false;
                                            try {
                                                inputStreamReader = new InputStreamReader(new FileInputStream(file2), "UTF-8");
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                            try {
                                                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                                                char[] cArr = new char[1024];
                                                while (true) {
                                                    int i9 = inputStreamReader.read(cArr);
                                                    if (i9 == -1) {
                                                        break;
                                                    } else {
                                                        sbA0k3.append(cArr, 0, i9);
                                                    }
                                                }
                                                String string = sbA0k3.toString();
                                                try {
                                                    try {
                                                        inputStreamReader.close();
                                                    } catch (IOException e3) {
                                                        C18960nH.A0Q("AnalyticsUploader", e3, "Unable to read file");
                                                        pairCreate = Pair.create(false, 0L);
                                                    }
                                                } catch (IOException unused2) {
                                                }
                                                try {
                                                    iA00 = c252010d.A00.A00(string);
                                                } catch (Exception unused3) {
                                                }
                                                if (iA00 == 200) {
                                                    try {
                                                        if (!file2.delete()) {
                                                            C18960nH.A0O("AnalyticsUploader", "File %s was not deleted", file2);
                                                        }
                                                    } catch (Exception unused4) {
                                                    }
                                                    z3 = true;
                                                    pairCreate = Pair.create(Boolean.valueOf(z3), Long.valueOf(string.length()));
                                                    if (AnonymousClass001.A1U(pairCreate.first)) {
                                                        c10y = new C10Y("uploaded_log_event_file_size_in_bytes", jA07);
                                                        break;
                                                    }
                                                    jA07 += AnonymousClass001.A07(pairCreate.second);
                                                } else {
                                                    if (iA00 == 200) {
                                                        z3 = true;
                                                    }
                                                    pairCreate = Pair.create(Boolean.valueOf(z3), Long.valueOf(string.length()));
                                                    if (AnonymousClass001.A1U(pairCreate.first)) {
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                try {
                                                    inputStreamReader.close();
                                                } catch (IOException unused5) {
                                                }
                                                throw th;
                                            }
                                        }
                                    }
                                    c252310g2.A00(new C10Y("uploaded_log_event_file_size_in_bytes", jA07));
                                    c10y = new C10Y("upload_event_succeeded", 1L);
                                    c252310g2.A00(c10y);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                if (i8 == 1) {
                    C252310g c252310g2 = (C252310g) this.A00;
                    Executor executor2 = C252310g.A04;
                    c252310g2.A03.set(false);
                    C252310g.A04.execute(new RunnableC252210f(c252310g2));
                }
            }
        };
        c253110r.A09 = new Runnable() { // from class: X.10n
            public static final String __redex_internal_original_name = "DefaultAnalyticsLogger$AnalyticsBackgroundWorker";

            @Override // java.lang.Runnable
            public void run() {
                C253110r c253110r2 = c253110r;
                ExecutorC253910z executorC253910z2 = C253110r.A0F;
                c253110r2.A0E.set(false);
                while (true) {
                    Queue queue = c253110r2.A0D;
                    if (queue.isEmpty()) {
                        return;
                    }
                    Object objRemove = queue.remove();
                    AnonymousClass066.A00(objRemove);
                    ((Runnable) objRemove).run();
                }
            }
        };
        Context applicationContext10 = applicationContext9.getApplicationContext();
        C251910c c251910c = new C251910c();
        File fileA0F = AnonymousClass001.A0F(AbstractC14970eT.A00(applicationContext10, 343672752), strA00);
        AbstractC10760Rg.A01("mqtt_analytics.", strA00, applicationContext10.getFilesDir()).renameTo(fileA0F);
        c251910c.A01 = fileA0F;
        c251910c.A00 = c252310g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c253110r.A03 = c251910c;
        Context applicationContext11 = applicationContext9.getApplicationContext();
        C252010d c252010d = new C252010d();
        String strA0k = AbstractC10760Rg.A0k("725056107548211", "|", "0e20c3123a90c76c02c901b7415ff67f");
        C251710a c251710a2 = new C251710a();
        c251710a2.A00 = c10l5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C10Z c10z2 = new C10Z();
        c10z2.A01 = strA0k;
        c10z2.A00 = c251710a2;
        c10z2.A02 = strA012;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c252010d.A00 = c10z2;
        File fileA0F2 = AnonymousClass001.A0F(AbstractC14970eT.A00(applicationContext11, 343672752), strA00);
        AbstractC10760Rg.A01("mqtt_analytics.", strA00, applicationContext11.getFilesDir()).renameTo(fileA0F2);
        c252010d.A02 = fileA0F2;
        c252010d.A01 = c252310g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c253110r.A04 = c252010d;
        c253110r.A08 = c265915u;
        if (c253110r.A02 != null) {
            C253110r.A00(c253110r);
        }
        C251810b c251810b = new C251810b();
        c251810b.A04 = c253110r.A0B;
        c251810b.A05 = c253110r.A0C;
        AtomicReference atomicReference = new AtomicReference("");
        CountDownLatch countDownLatch3 = new CountDownLatch(1);
        atomicReference.set(((C07920Cv) c253110r.A06).getString("fb_uid", ""));
        countDownLatch3.countDown();
        try {
            AnonymousClass002.A0I(countDownLatch3);
        } catch (InterruptedException e3) {
            C18960nH.A0Q("DefaultAnalyticsLogger", e3, "Waiting for fb user id interrupted");
        }
        String str7 = (String) atomicReference.get();
        if (TextUtils.isEmpty(str7)) {
            str7 = ConstantsKt.CAMERA_ID_FRONT;
        }
        c251810b.A06 = str7;
        c251810b.A03 = c253110r.A0A;
        c251810b.A02 = c253110r.A07;
        c253110r.A02 = c251810b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C16L c16l = new C16L();
        c16l.A00 = c252310g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = c16l;
        Context applicationContext12 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext12);
        C11T c11tA004 = AbstractC07930Cw.A00(applicationContext12, c07870CqA02, num);
        Context applicationContext13 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext13);
        boolean z3 = c07870CqA02.A00(applicationContext13, "zero_pre_init_qe").getBoolean("use_instagram_free_endpoint_fbns", false);
        Context applicationContext14 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext14);
        boolean z4 = c07870CqA02.A00(applicationContext14, "com.instagram.lite").getBoolean("use_instagram_free_endpoint_fbns", false);
        C14I c14i = new C14I();
        C261614a c261614a = new C261614a();
        Context applicationContext15 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext15);
        Context applicationContext16 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext16);
        boolean zA1N = AnonymousClass001.A1N(C11I.A00(applicationContext16) ? 1 : 0);
        C13J c13j = new C13J();
        c13j.A0d = "FbnsConnectionManager";
        C06V.A01(c13j);
        c13j.A0t = zA1N;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C13I c13i = super.A0D;
        AnonymousClass168 anonymousClass168 = new AnonymousClass168();
        anonymousClass168.A01 = C0DL.A00;
        ReentrantLock reentrantLock = new ReentrantLock();
        anonymousClass168.A02 = reentrantLock;
        anonymousClass168.A03 = false;
        anonymousClass168.A00 = c11tA004;
        reentrantLock.lock();
        CountDownLatch countDownLatch4 = new CountDownLatch(1);
        C07920Cv c07920Cv = (C07920Cv) c11tA004;
        anonymousClass168.A01 = C0DL.A00(c07920Cv.getString("/settings/mqtt/id/connection_key", ""), c07920Cv.getString("/settings/mqtt/id/connection_secret", ""));
        countDownLatch4.countDown();
        try {
            AnonymousClass002.A0I(countDownLatch4);
        } catch (InterruptedException e4) {
            C18960nH.A0H("MqttDeviceAuthCredentials", "Interrupted while waiting for latch", e4);
        }
        reentrantLock.unlock();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C15H c15h = new C15H();
        Handler handlerA09 = AnonymousClass001.A09();
        C11H c11h = new C11H();
        C265515p c265515p2 = this.A03;
        C265015k c265015k = this.A0C;
        if (c265015k.A02 == null) {
            c265015k.A02 = c264915j;
        }
        InterfaceC258412u interfaceC258412u = this.A0B;
        C14G c14g = new C14G();
        C11N c11nA01 = C11L.A01(c07840Cn);
        boolean z5 = z3 || z4;
        AnonymousClass165 anonymousClass165 = new AnonymousClass165(this);
        C264815i c264815i = new C264815i();
        c264815i.A01(c072109v, c0eh2, C13Y.A00(applicationContext15, handlerA09, null, null, c253110r, c11h, c11nA01, c265515p2, c07870CqA02, null, c10l3, c10l3, null, c10l, c10l2, c264915j, anonymousClass168, interfaceC258412u, c13i, c13j, c16j, c14g, c14i, c261614a, c15h, null, anonymousClass165, num2, lValueOf, "567310203415052", null, null, null, null, 0, -1, -1, 0, 0, 0, 0, 0, -1, 0, 0, false, false, false, z5, false, false, false, false, false, false, false, false, false, false, false, false, false), new Object() { // from class: X.162
        });
        return c264815i;
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public Integer A0U() {
        return C0RG.A01;
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public String A0V() {
        return "FBNS_ALWAYS";
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0a() {
        super.A0a();
        C264815i c264815i = (C264815i) super.A0C;
        C16H c16h = c264815i.A03;
        C264715h c264715h = c264815i.A01;
        C15t c15t = c264815i.A02;
        C072109v c072109v = c264815i.A00;
        HashMap mapA0w = AnonymousClass001.A0w();
        C07900Ct c07900Ct = c264815i.A05;
        AbstractServiceC24500xv abstractServiceC24500xv = ((AbstractC09830Mx) this).A01;
        Context applicationContext = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext);
        C265615q c265615q = new C265615q(applicationContext, c072109v, c07900Ct, C0RG.A00, AbstractC260013k.A00(A0U()), mapA0w);
        c265615q.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Context applicationContext2 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext2);
        C264415d c264415d = new C264415d();
        c264415d.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C265515p c265515p = this.A03;
        FbnsAIDLService fbnsAIDLService = new FbnsAIDLService();
        int iA03 = C0DX.A03(426944757);
        HashMap mapA0w2 = AnonymousClass001.A0w();
        fbnsAIDLService.A01 = mapA0w2;
        C0QB c0qb = C0QB.GET_PREF_BASED_CONFIG;
        InterfaceC264315c interfaceC264315c = C16C.A02;
        mapA0w2.put(c0qb, interfaceC264315c);
        mapA0w2.put(C0QB.SET_PREF_BASED_CONFIG, interfaceC264315c);
        C0QB c0qb2 = C0QB.GET_ANALYTICS_CONFIG;
        InterfaceC264315c interfaceC264315c2 = C16C.A01;
        mapA0w2.put(c0qb2, interfaceC264315c2);
        mapA0w2.put(C0QB.SET_ANALYTICS_CONFIG, interfaceC264315c2);
        C0QB c0qb3 = C0QB.GET_PREF_IDS;
        InterfaceC264315c interfaceC264315c3 = C16C.A03;
        mapA0w2.put(c0qb3, interfaceC264315c3);
        mapA0w2.put(C0QB.SET_PREF_IDS, interfaceC264315c3);
        fbnsAIDLService.A00 = applicationContext2;
        mapA0w2.put(C0QB.GET_APPS_STATISTICS, c264415d);
        mapA0w2.put(C0QB.GET_FLYTRAP_REPORT, c265515p);
        C0DX.A09(-393220584, iA03);
        C0DX.A09(181612027, C0DX.A03(-450747708));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = c16h;
        this.A02 = c264715h;
        this.A05 = c15t;
        this.A00 = c072109v;
        this.A04 = c265615q;
        this.A01 = fbnsAIDLService;
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0b() {
        ((AtomicLong) ((AnonymousClass121) super.A05.A05(C12A.class)).A01(AnonymousClass129.FbnsLiteNotificationDeliveryRetried)).addAndGet(this.A04.A01());
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0c() {
        this.A04.A03(null);
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0d() {
        C265615q c265615q = this.A04;
        BroadcastReceiver broadcastReceiver = ((AbstractC259413e) c265615q).A00;
        if (broadcastReceiver != null) {
            C071709r.A02.A07(broadcastReceiver, c265615q.A04);
            ((AbstractC259413e) c265615q).A00 = null;
        }
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0e(int i) {
        this.A04.A04(TimeUnit.SECONDS, i);
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0g(Intent intent, C0Q1 c0q1) throws Throwable {
        StringBuilder sbA0o;
        String action = intent.getAction();
        String stringExtra = intent.getStringExtra("appid");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = "";
        }
        if ("com.facebook.rti.fbns.intent.REGISTER".equals(action) || "com.facebook.rti.fbns.intent.REGISTER_RETRY".equals(action) || "com.facebook.rti.fbns.intent.UNREGISTER".equals(action)) {
            String stringExtra2 = intent.getStringExtra("pkg_name");
            String strA00 = C072109v.A00(intent);
            String str = "com.facebook.rti.fbns.intent.UNREGISTER".equals(action) ? "unreg_fail" : "reg_fail";
            if (TextUtils.isEmpty(stringExtra2)) {
                sbA0o = AnonymousClass001.A0o("Empty package name for ");
                AnonymousClass001.A1F(action, " from ", strA00, sbA0o);
            } else {
                String strA02 = "com.facebook.rti.fbns.intent.REGISTER_RETRY".equals(action) ? AbstractC09830Mx.A02(this) : stringExtra2;
                if (!strA02.equals(strA00)) {
                    sbA0o = AnonymousClass001.A0o("Package mismatch for ");
                    AnonymousClass001.A1F(action, " from ", strA00, sbA0o);
                    sbA0o.append(": packageName ");
                    sbA0o.append(strA02);
                }
            }
            String string = sbA0o.toString();
            C18960nH.A0F("FbnsServiceDelegate", string);
            A0A(this, str, stringExtra2, stringExtra, string, Collections.emptyMap());
            return;
        }
        String action2 = intent.getAction();
        if ("com.facebook.rti.fbns.intent.REGISTER".equals(action2)) {
            A0i(c0q1, C0RG.A02);
            A07(intent, this);
        } else if ("com.facebook.rti.fbns.intent.REGISTER_RETRY".equals(action2)) {
            A0i(c0q1, C0RG.A03);
            String stringExtra3 = intent.getStringExtra("pkg_name");
            String stringExtra4 = intent.getStringExtra("appid");
            A08(this, stringExtra3, stringExtra4);
            A0A(this, "reg_retry_legacy", stringExtra3, stringExtra4, null, AnonymousClass001.A0w());
        } else {
            if (!"com.facebook.rti.fbns.intent.UNREGISTER".equals(action2)) {
                C18960nH.A0E("FbnsServiceDelegate", "service/doIntent/unrecognized_action");
                return;
            }
            A0i(c0q1, C0RG.A04);
            final String stringExtra5 = intent.getStringExtra("pkg_name");
            C16H c16h = this.A07;
            C11M.A00(stringExtra5);
            C11T c11tA00 = AbstractC07930Cw.A00(c16h.A00, c16h.A01, C0RG.A1G);
            C24750yX.A0G(stringExtra5, 0);
            String string2 = ((C07920Cv) c11tA00).getString(stringExtra5, "");
            if (!TextUtils.isEmpty(string2)) {
                try {
                    C16D c16dA00 = C16D.A00(string2);
                    if (!c16dA00.A04) {
                        c16dA00.A04 = true;
                        C16H.A00(c11tA00, c16dA00, stringExtra5);
                    }
                } catch (JSONException e) {
                    C18960nH.A0Q("RegistrationState", e, "Parse failed");
                }
            }
            A06(A03(C0RG.A00, stringExtra5, "unregistered", null, null));
            this.A07.A03(new InterfaceC266415z() { // from class: X.160
                @Override // p000X.InterfaceC266415z
                public final void BpN(String str2) {
                    FbnsServiceDelegate.A0A(this.A00, "unreg_called", stringExtra5, str2, null, Collections.emptyMap());
                }
            }, stringExtra5);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Context applicationContext = ((AbstractC09830Mx) this).A01.getApplicationContext();
        C24750yX.A0C(applicationContext);
        C0G4.A01(applicationContext, arrayListA0t, arrayListA0t2);
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        A0r(arrayListA0t3);
        C255811u c255811u = super.A05;
        c255811u.A0K = C255811u.A02(arrayListA0t);
        c255811u.A0H = C255811u.A02(arrayListA0t2);
        c255811u.A0J = C255811u.A02(arrayListA0t3);
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0i(C0Q1 c0q1, Integer num) {
        A0C("start", AbstractC254811k.A00(num), c0q1.A03);
        super.A0i(c0q1, num);
    }

    public void A0p(C11E c11e, C257312j c257312j, String str, String str2) {
        C11L c11l = c257312j.A01;
        C11L c11l2 = c257312j.A03;
        String string = c11e.toString();
        long j = c257312j.A00;
        C11L c11lA01 = c11l2.A04() ? C11L.A01(Long.valueOf(System.currentTimeMillis() - AnonymousClass001.A07(c11l2.A03()))) : C072009u.A00;
        String str3 = c257312j.A06;
        this.A03.Bes(AbstractC10760Rg.A0Z("Error: Fail to deliver notifId = ", str));
        if (c11lA01.A04()) {
            this.A08.A01("fbns_e2e_latency", new String[]{"discard", AbstractC09830Mx.A02(this), str2}, AnonymousClass001.A07(c11lA01.A03()));
        }
        this.A08.A01("fbns_latency", new String[]{"discard", AbstractC09830Mx.A02(this), str2}, j);
        HashMap mapA0w = AnonymousClass001.A0w();
        C11L.A02(c11l, mapA0w);
        mapA0w.put("src", str3);
        A0B(this, "discard", str, str2, string, mapA0w, j);
    }

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A0H = mapA0w;
        mapA0w.put("com.instagram.android", 30);
        mapA0w.put("com.facebook.lite", 100);
        mapA0w.put("com.oculus.horizon", 10);
        final int i = 0;
        A0F = new ArrayList(i) { // from class: X.0kL

            /* renamed from: $t */
            public final int f7$t;

            {
                this.f7$t = i;
                if (i == 0) {
                    add(new SubscribeTopic("/fbns_msg", 1));
                } else {
                    add(new SubscribeTopic("/fbns_reg_resp", 1));
                    addAll(FbnsServiceDelegate.A0F);
                }
            }
        };
        final int i2 = 1;
        A0G = new ArrayList(i2) { // from class: X.0kL

            /* renamed from: $t */
            public final int f7$t;

            {
                this.f7$t = i2;
                if (i2 == 0) {
                    add(new SubscribeTopic("/fbns_msg", 1));
                } else {
                    add(new SubscribeTopic("/fbns_reg_resp", 1));
                    addAll(FbnsServiceDelegate.A0F);
                }
            }
        };
    }

    public FbnsServiceDelegate(AbstractServiceC24500xv abstractServiceC24500xv) {
        super(abstractServiceC24500xv);
        this.A0D = AnonymousClass001.A0S();
        this.A0A = AnonymousClass001.A0w();
        C265015k c265015k = new C265015k();
        this.A0C = c265015k;
        C265115l c265115l = new C265115l();
        c265115l.A00 = c265015k;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = c265115l;
    }

    public static Intent A03(Integer num, String str, String str2, String str3, String str4) {
        int iIntValue = num.intValue();
        Intent intentA08 = AnonymousClass001.A08(iIntValue != 1 ? iIntValue != 2 ? "com.facebook.rti.fbns.intent.RECEIVE" : "com.facebook.rti.fbns.intent.RECEIVE_VR" : "com.facebook.rti.fbns.intent.RECEIVE_RTC");
        intentA08.setPackage(str);
        intentA08.addCategory(str);
        intentA08.putExtra("receive_type", str2);
        if (str3 != null) {
            intentA08.putExtra("data", str3);
        }
        if (str4 != null) {
            intentA08.putExtra("pim", str4);
        }
        return intentA08;
    }

    public static String A05(String str) {
        return C0G4.A02(str) ? ((C07890Cs) AbstractC07800Ch.A00).A04 : FbnsService.class.getName();
    }

    private void A06(Intent intent) {
        final String str = intent.getPackage();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C072109v c072109v = this.A00;
        AnonymousClass116 anonymousClass116A01 = ((C07890Cs) AbstractC07800Ch.A00).A01(intent, c072109v);
        if (!str.equals(AbstractC09830Mx.A02(this)) && !anonymousClass116A01.BcX()) {
            this.A07.A03(new InterfaceC266415z() { // from class: X.161
                @Override // p000X.InterfaceC266415z
                public final void BpN(String str2) {
                    FbnsServiceDelegate.A0A(this.A00, "invalid_receiver", str, str2, null, Collections.emptyMap());
                    C18960nH.A0F("FbnsServiceDelegate", "service/sendFBNSBroadcast/invalid_receiver");
                }
            }, str);
        } else {
            c072109v.A02(intent);
            AbstractC072209w.A01(intent, c072109v, str);
        }
    }

    public static void A08(final FbnsServiceDelegate fbnsServiceDelegate, final String str, final String str2) throws JSONException, UnsupportedEncodingException {
        String str3;
        String str4;
        final HashMap mapA0w = AnonymousClass001.A0w();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            str3 = "reg_fail";
            str4 = "invalid input";
        } else {
            try {
                C15t c15t = fbnsServiceDelegate.A05;
                C07920Cv c07920Cv = (C07920Cv) c15t.A04;
                C24750yX.A0G(str, 0);
                long j = c07920Cv.getLong(str, 120000L);
                Intent intentA08 = AnonymousClass001.A08("com.facebook.rti.fbns.intent.REGISTER_RETRY");
                intentA08.putExtra("pkg_name", str);
                intentA08.putExtra("appid", str2);
                c15t.A02.A02(intentA08);
                C072409y c072409y = new C072409y();
                Context context = c15t.A01;
                c072409y.A0D(intentA08, context.getClassLoader());
                c072409y.A0A();
                c072409y.A08 = c15t.A08;
                PendingIntent pendingIntentA03 = c072409y.A03(context, 0, 134217728);
                c15t.A0A.put(str, pendingIntentA03);
                c15t.A06.A06(context, c15t.A00, 2, SystemClock.elapsedRealtime() + j, pendingIntentA03);
                long j2 = j * 2;
                if (j2 > 86400000) {
                    j2 = 86400000;
                }
                C11S c11sAQE = c15t.A04.AQE();
                c11sAQE.CkC(str, j2);
                c11sAQE.AGz();
            } catch (Exception e) {
                C18960nH.A0Q("FbnsServiceDelegate", e, "service/register_retry/schedule_failed");
                A0A(fbnsServiceDelegate, "reg_retry_schedule_fail", str, str2, e.getMessage(), mapA0w);
            }
            C16H c16h = fbnsServiceDelegate.A07;
            C11M.A00(str);
            C11M.A00(str2);
            C16D c16d = new C16D();
            c16d.A02 = str;
            c16d.A01 = str2;
            c16d.A00 = AnonymousClass002.A06();
            C16H.A00(AbstractC07930Cw.A00(c16h.A00, c16h.A01, C0RG.A1G), c16d, str);
            Context applicationContext = ((AbstractC09830Mx) fbnsServiceDelegate).A01.getApplicationContext();
            C24750yX.A0C(applicationContext);
            if (C11I.A00(applicationContext)) {
                ((MqttPushServiceDelegate) fbnsServiceDelegate).A0C.A0S.BKD();
                throw null;
            }
            try {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.putOpt("pkg_name", str);
                jSONObjectA15.putOpt("appid", str2);
                String string = jSONObjectA15.toString();
                AnonymousClass132 anonymousClass132 = new AnonymousClass132() { // from class: X.163
                    @Override // p000X.AnonymousClass132
                    public void C4Y(C14V c14v) {
                        FbnsServiceDelegate fbnsServiceDelegate2 = FbnsServiceDelegate.A0E;
                        FbnsServiceDelegate.A0A(this.A00, "reg_sent_fail", str, str2, c14v.toString(), mapA0w);
                    }

                    @Override // p000X.AnonymousClass132
                    public void CXd(long j3) {
                        FbnsServiceDelegate.A0A(this.A00, "reg_sent_success", str, str2, null, mapA0w);
                    }
                };
                try {
                    try {
                    } catch (UnsupportedEncodingException unused) {
                        throw AnonymousClass001.A0T("UTF-8 not supported");
                    }
                } catch (C14W unused2) {
                }
                if (((MqttPushServiceDelegate) fbnsServiceDelegate).A09.A07(anonymousClass132, C0RG.A01, "/fbns_reg_req", string.getBytes("UTF-8")) != -1) {
                    return;
                }
                str3 = "reg_fail";
                str4 = "mqtt not connected";
            } catch (JSONException e2) {
                C18960nH.A0Q("FbnsServiceDelegate", e2, "service/register/serialize_exception");
                A0A(fbnsServiceDelegate, "reg_fail", str, str2, "serialization exception: unknown client", mapA0w);
                return;
            }
        }
        A0A(fbnsServiceDelegate, str3, str, str2, str4, mapA0w);
    }

    @Override // p000X.AbstractC09830Mx
    public void A0K(Intent intent) {
        A0C("rebind", intent.getAction(), intent.getStringExtra("caller"));
        super.A0K(intent);
    }

    @Override // p000X.AbstractC09830Mx
    public boolean A0L(Intent intent) {
        A0C("unbind", intent.getAction(), intent.getStringExtra("caller"));
        return ((AbstractC09830Mx) this).A01.A09(intent);
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate, com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate
    public void A0O() {
        super.A0O();
        if (A0E == this) {
            A0E = null;
        }
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public C0Q1 A0T(Intent intent, int i, int i2) {
        return super.A0T(intent, i, i2);
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public Future A0W(C14T c14t) {
        A0C("stop", c14t.toString(), null);
        return super.A0W(c14t);
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0Z() {
        super.A0Z();
        super.A05.A0I = "S";
    }

    public C11L A0o(String str, String str2) {
        C11L c11lA01;
        AnonymousClass166 anonymousClass166A04 = A04(str2);
        synchronized (AnonymousClass166.A02) {
            C257312j c257312j = (C257312j) anonymousClass166A04.A00.remove(str);
            c11lA01 = c257312j != null ? C11L.A01(c257312j) : C072009u.A00;
        }
        return c11lA01;
    }

    public void A0q(C11L c11l, String str, String str2, String str3, String str4, String str5) {
        if (!TextUtils.isEmpty(str4)) {
            this.A03.Bes(str4);
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        C11L.A02(c11l, mapA0w);
        mapA0w.put("src", str5);
        A0B(this, "fail", str3, str, str2, mapA0w, 0L);
    }

    @Override // com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate, p000X.AbstractC09830Mx
    public void A0J() {
        super.A0J();
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0j(C0C8 c0c8) {
    }

    /* JADX WARN: Removed duplicated region for block: B:390:0x04ac A[Catch: JSONException -> 0x066b, TryCatch #8 {JSONException -> 0x066b, blocks: (B:251:0x001f, B:253:0x0027, B:255:0x002f, B:257:0x0037, B:261:0x006b, B:270:0x00b1, B:272:0x00b9, B:274:0x00d5, B:276:0x0115, B:278:0x012f, B:280:0x0141, B:281:0x0153, B:282:0x015a, B:285:0x016b, B:295:0x01d6, B:296:0x01db, B:289:0x018d, B:291:0x01b0, B:292:0x01b8, B:294:0x01c9, B:262:0x0086, B:264:0x008e, B:267:0x00a3, B:299:0x01ef, B:301:0x0232, B:303:0x0238, B:304:0x0244, B:313:0x0268, B:314:0x026a, B:316:0x027a, B:317:0x0286, B:319:0x028e, B:320:0x029a, B:322:0x02a2, B:324:0x02a8, B:325:0x02ac, B:327:0x02b4, B:333:0x02cb, B:336:0x02e4, B:337:0x02f2, B:340:0x02fc, B:341:0x0321, B:344:0x032b, B:350:0x0344, B:343:0x0326, B:339:0x02f7, B:353:0x0352, B:356:0x035c, B:357:0x036d, B:359:0x0384, B:360:0x038f, B:362:0x03c6, B:364:0x03d3, B:366:0x03eb, B:367:0x03f6, B:369:0x0405, B:371:0x040d, B:451:0x0660, B:372:0x0410, B:374:0x041a, B:376:0x042f, B:377:0x045a, B:379:0x046a, B:380:0x0471, B:382:0x0477, B:383:0x047e, B:385:0x0486, B:386:0x049b, B:387:0x049f, B:388:0x04a4, B:390:0x04ac, B:391:0x04c3, B:392:0x04e1, B:394:0x04e5, B:395:0x04f3, B:397:0x04fd, B:398:0x0515, B:399:0x051f, B:400:0x0522, B:402:0x0534, B:404:0x053e, B:405:0x0546, B:406:0x0557, B:412:0x0582, B:440:0x061c, B:442:0x062c, B:443:0x0631, B:445:0x0637, B:447:0x0644, B:416:0x0587, B:419:0x058d, B:421:0x0592, B:426:0x05a9, B:428:0x05c5, B:429:0x05cb, B:437:0x05f0, B:439:0x05f6, B:455:0x066a, B:425:0x05a1, B:418:0x0589, B:450:0x0656, B:449:0x0654, B:311:0x0262, B:312:0x0265, B:430:0x05cc, B:432:0x05d4, B:434:0x05e8, B:435:0x05ec, B:436:0x05ef), top: B:482:0x001f, inners: #0, #1, #4, #5, #6, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x04e1 A[Catch: JSONException -> 0x066b, TryCatch #8 {JSONException -> 0x066b, blocks: (B:251:0x001f, B:253:0x0027, B:255:0x002f, B:257:0x0037, B:261:0x006b, B:270:0x00b1, B:272:0x00b9, B:274:0x00d5, B:276:0x0115, B:278:0x012f, B:280:0x0141, B:281:0x0153, B:282:0x015a, B:285:0x016b, B:295:0x01d6, B:296:0x01db, B:289:0x018d, B:291:0x01b0, B:292:0x01b8, B:294:0x01c9, B:262:0x0086, B:264:0x008e, B:267:0x00a3, B:299:0x01ef, B:301:0x0232, B:303:0x0238, B:304:0x0244, B:313:0x0268, B:314:0x026a, B:316:0x027a, B:317:0x0286, B:319:0x028e, B:320:0x029a, B:322:0x02a2, B:324:0x02a8, B:325:0x02ac, B:327:0x02b4, B:333:0x02cb, B:336:0x02e4, B:337:0x02f2, B:340:0x02fc, B:341:0x0321, B:344:0x032b, B:350:0x0344, B:343:0x0326, B:339:0x02f7, B:353:0x0352, B:356:0x035c, B:357:0x036d, B:359:0x0384, B:360:0x038f, B:362:0x03c6, B:364:0x03d3, B:366:0x03eb, B:367:0x03f6, B:369:0x0405, B:371:0x040d, B:451:0x0660, B:372:0x0410, B:374:0x041a, B:376:0x042f, B:377:0x045a, B:379:0x046a, B:380:0x0471, B:382:0x0477, B:383:0x047e, B:385:0x0486, B:386:0x049b, B:387:0x049f, B:388:0x04a4, B:390:0x04ac, B:391:0x04c3, B:392:0x04e1, B:394:0x04e5, B:395:0x04f3, B:397:0x04fd, B:398:0x0515, B:399:0x051f, B:400:0x0522, B:402:0x0534, B:404:0x053e, B:405:0x0546, B:406:0x0557, B:412:0x0582, B:440:0x061c, B:442:0x062c, B:443:0x0631, B:445:0x0637, B:447:0x0644, B:416:0x0587, B:419:0x058d, B:421:0x0592, B:426:0x05a9, B:428:0x05c5, B:429:0x05cb, B:437:0x05f0, B:439:0x05f6, B:455:0x066a, B:425:0x05a1, B:418:0x0589, B:450:0x0656, B:449:0x0654, B:311:0x0262, B:312:0x0265, B:430:0x05cc, B:432:0x05d4, B:434:0x05e8, B:435:0x05ec, B:436:0x05ef), top: B:482:0x001f, inners: #0, #1, #4, #5, #6, #7, #9 }] */
    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0h(C254511h c254511h, Long l, String str, byte[] bArr, int i, long j) throws Throwable {
        String str2;
        C11L c11lA01;
        Integer num;
        C11L c11lA012;
        C11L c11lA013;
        C0Cy c0Cy;
        Throwable th;
        C11L c11lA00;
        C11E c11eA00;
        C11L c11lA014;
        C257312j c257312j;
        String strA0Z;
        C0Cy c0Cy2;
        String str3;
        Map mapEmptyMap;
        String str4;
        String str5;
        try {
        } catch (JSONException e) {
            e = e;
            str2 = null;
        }
        if (bArr == null) {
            C18960nH.A0N("FbnsServiceDelegate", "receive/publish/empty_payload; topic=%s", str);
            return;
        }
        try {
            str2 = new String(bArr, "UTF-8");
            try {
                if (!"/fbns_msg".equals(str) && !"/fbns_msg_hp".equals(str)) {
                    if ("/fbns_reg_resp".equals(str)) {
                        C265715r c265715r = new C265715r();
                        JSONObject jSONObject = new JSONObject(str2);
                        c265715r.A01 = jSONObject.optString("pkg_name");
                        c265715r.A02 = jSONObject.optString("token");
                        String strOptString = jSONObject.optString("error");
                        c265715r.A00 = strOptString;
                        boolean zIsEmpty = TextUtils.isEmpty(strOptString);
                        boolean zIsEmpty2 = TextUtils.isEmpty(c265715r.A01);
                        if (!zIsEmpty) {
                            if (zIsEmpty2) {
                                C18960nH.A0E("FbnsServiceDelegate", "service/register/response/empty_package");
                            } else {
                                C16H c16h = this.A07;
                                String str6 = c265715r.A01;
                                C11M.A00(str6);
                                C11T c11tA00 = AbstractC07930Cw.A00(c16h.A00, c16h.A01, C0RG.A1G);
                                C24750yX.A0G(str6, 0);
                                String string = ((C07920Cv) c11tA00).getString(str6, "");
                                if (TextUtils.isEmpty(string)) {
                                    C18960nH.A0E("RegistrationState", "Missing entry");
                                } else {
                                    try {
                                        C16D c16dA00 = C16D.A00(string);
                                        c16dA00.A03 = "";
                                        c16dA00.A00 = AnonymousClass002.A06();
                                        C16H.A00(c11tA00, c16dA00, str6);
                                    } catch (JSONException e2) {
                                        C18960nH.A0Q("RegistrationState", e2, "Parse failed");
                                        C18960nH.A0E("RegistrationState", "Missing entry");
                                    }
                                }
                            }
                            A0A(this, "resp_fail", c265715r.A01, "", c265715r.A00, Collections.emptyMap());
                            return;
                        }
                        if (zIsEmpty2) {
                            C18960nH.A0E("FbnsServiceDelegate", "service/register/response/invalid");
                            this.A08.A00("resp_fail", "invalid_package_name");
                            A0A(this, "resp_fail", "", null, "server response with invalid package name", Collections.emptyMap());
                            return;
                        }
                        if (TextUtils.isEmpty(c265715r.A02)) {
                            C18960nH.A0E("FbnsServiceDelegate", "service/register/response/empty_token");
                            this.A08.A00("resp_fail", "empty_token");
                            A0A(this, "resp_fail", c265715r.A01, null, "server response with invalid token", Collections.emptyMap());
                            return;
                        }
                        C16H c16h2 = this.A07;
                        String str7 = c265715r.A01;
                        String str8 = c265715r.A02;
                        C11M.A00(str7);
                        C11M.A00(str8);
                        C11S c11sAQE = AbstractC07930Cw.A00(c16h2.A00, c16h2.A01, C0RG.A0N).AQE();
                        c11sAQE.Co5("auto_reg_retry");
                        c11sAQE.AGz();
                        C11T c11tA002 = AbstractC07930Cw.A00(c16h2.A00, c16h2.A01, C0RG.A1G);
                        C24750yX.A0G(str7, 0);
                        String string2 = ((C07920Cv) c11tA002).getString(str7, "");
                        if (TextUtils.isEmpty(string2)) {
                            C18960nH.A0E("RegistrationState", "Missing entry");
                            C18960nH.A0E("FbnsServiceDelegate", "service/register/response/cache_update_failed");
                            A0A(this, "cache_update_fail", c265715r.A01, null, null, Collections.emptyMap());
                            return;
                        }
                        try {
                            C16D c16dA002 = C16D.A00(string2);
                            c16dA002.A03 = str8;
                            c16dA002.A00 = AnonymousClass002.A06();
                            if (!C16H.A00(c11tA002, c16dA002, str7)) {
                                C18960nH.A0E("FbnsServiceDelegate", "service/register/response/cache_update_failed");
                                str3 = c265715r.A01;
                                mapEmptyMap = Collections.emptyMap();
                                str4 = null;
                                str5 = "cache_update_fail";
                            } else {
                                A09(this, c265715r.A01, c265715r.A02, XplatRemoteAsset.UNKNOWN);
                                str3 = c265715r.A01;
                                mapEmptyMap = Collections.emptyMap();
                                str4 = null;
                                str5 = "resp_success";
                            }
                            A0A(this, str5, str3, str4, str4, mapEmptyMap);
                            return;
                        } catch (JSONException e3) {
                            C18960nH.A0Q("RegistrationState", e3, "Parse failed");
                            C18960nH.A0E("RegistrationState", "Missing entry");
                            C18960nH.A0E("FbnsServiceDelegate", "service/register/response/cache_update_failed");
                            A0A(this, "cache_update_fail", c265715r.A01, null, null, Collections.emptyMap());
                            return;
                        }
                    }
                    if (!"/pp".equals(str)) {
                        C18960nH.A0N("FbnsServiceDelegate", "receive/publish/wrong_topic; topic=%s", str);
                        C16L c16l = this.A08;
                        Integer num2 = C0RG.A01;
                        c16l.A00(num2.intValue() != 0 ? "UNEXPECTED_TOPIC" : "JSON_PARSE_ERROR", str);
                        this.A02.A00(num2, str);
                        return;
                    }
                    return;
                }
                C11L c11lA015 = C072009u.A00;
                JSONObject jSONObject2 = new JSONObject(str2);
                String strOptString2 = jSONObject2.optString("pim");
                String strOptString3 = jSONObject2.optString("token");
                jSONObject2.optString("ck");
                String strOptString4 = jSONObject2.optString("pn");
                String strOptString5 = jSONObject2.optString("cp");
                String strOptString6 = jSONObject2.optString("fbpushnotif");
                String strOptString7 = jSONObject2.optString("nid");
                jSONObject2.optString("bu");
                if (jSONObject2.has(OG9.__redex_internal_original_name) && !jSONObject2.isNull(OG9.__redex_internal_original_name)) {
                    c11lA01 = C11L.A01(Boolean.valueOf(jSONObject2.getBoolean(OG9.__redex_internal_original_name)));
                } else {
                    c11lA01 = c11lA015;
                }
                long jOptLong = jSONObject2.optLong("qt");
                String strOptString8 = jSONObject2.optString("j");
                boolean zOptBoolean = false;
                int iOptInt = jSONObject2.optInt("at", 0);
                if (iOptInt != 1) {
                    if (iOptInt == 2) {
                        num = C0RG.A0C;
                    } else {
                        num = C0RG.A00;
                    }
                } else {
                    num = C0RG.A01;
                }
                String strOptString9 = jSONObject2.optString(MDp.__redex_internal_original_name, "MQTT");
                if (jSONObject2.has("mt")) {
                    c11lA012 = C11L.A01(Long.valueOf(jSONObject2.getLong("mt")));
                } else {
                    c11lA012 = c11lA015;
                }
                if (jSONObject2.has("ttl")) {
                    c11lA013 = C11L.A01(Long.valueOf(jSONObject2.getLong("ttl")));
                } else {
                    c11lA013 = c11lA015;
                }
                if (jSONObject2.has("st") && !jSONObject2.isNull("st")) {
                    zOptBoolean = jSONObject2.optBoolean("st");
                }
                C16B c16b = this.A06;
                if (!c11lA01.A04()) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    C0Q7[] c0q7Arr = C0Q7.A00;
                    String str9 = strOptString4;
                    if (strOptString4 == null) {
                        str9 = "";
                    }
                    String strA0k = AbstractC10760Rg.A0k("LOG_SR", "/", str9);
                    AtomicInteger atomicInteger = new AtomicInteger(0);
                    C07920Cv c07920Cv = (C07920Cv) c16b.A00;
                    C24750yX.A0G(strA0k, 0);
                    boolean zContains = c07920Cv.contains(strA0k);
                    C11T c11t = c16b.A00;
                    if (!zContains) {
                        strA0k = "LOG_SR";
                    }
                    atomicInteger.set(((C07920Cv) c11t).getInt(strA0k, 0));
                    countDownLatch.countDown();
                    try {
                        AnonymousClass002.A0I(countDownLatch);
                    } catch (InterruptedException e4) {
                        C18960nH.A0H("NotificationLifecycleEventsSampler", "Waiting for sampleRate was interrupted", e4);
                    }
                    int i2 = atomicInteger.get();
                    CountDownLatch countDownLatch2 = new CountDownLatch(1);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    C11T c11t2 = c16b.A00;
                    String str10 = C0Q7.A02.mPrefKey;
                    C24750yX.A0G(str10, 0);
                    atomicBoolean.set(((C07920Cv) c11t2).getBoolean(str10, false));
                    countDownLatch2.countDown();
                    try {
                        AnonymousClass002.A0I(countDownLatch2);
                    } catch (InterruptedException e5) {
                        C18960nH.A0H("NotificationLifecycleEventsSampler", "Waiting for isEmployee was interrupted", e5);
                    }
                    boolean z = atomicBoolean.get();
                    boolean z2 = true;
                    boolean z3 = new Random().nextInt(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS) < i2;
                    if (!z && !z3) {
                        z2 = false;
                    }
                    c11lA01 = C11L.A01(Boolean.valueOf(z2));
                }
                if (jOptLong != 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - jOptLong;
                    j = jCurrentTimeMillis >= 0 ? jCurrentTimeMillis : 0L;
                    this.A08.A01("fbns_e2e_latency", new String[]{"receive", AbstractC09830Mx.A02(this), strOptString4}, j);
                }
                this.A03.Bes(AbstractC10760Rg.A0x("===Received Notif: target = ", strOptString4, "; notifId = ", strOptString7));
                HashMap mapA0w = AnonymousClass001.A0w();
                boolean zA04 = c11lA01.A04();
                if (zA04) {
                    mapA0w.put(OG9.__redex_internal_original_name, String.valueOf(c11lA01.A03()));
                }
                mapA0w.put("src", strOptString9);
                mapA0w.put("hash", String.valueOf(AbstractC10760Rg.A0k(strOptString6, strOptString4, strOptString3).hashCode()));
                A0B(this, "receive", strOptString7, strOptString4, null, mapA0w, j);
                AnonymousClass166 anonymousClass166A04 = A04(strOptString4);
                if (!TextUtils.isEmpty(strOptString7)) {
                    Pair pair = new Pair(strOptString7, strOptString4);
                    LinkedList linkedList = anonymousClass166A04.A01;
                    if (linkedList.contains(pair)) {
                        C11L.A01(Long.valueOf(jOptLong));
                        this.A03.Bes(AbstractC10760Rg.A0Z("Duplicated Notif: notifId = ", strOptString7));
                        HashMap mapA0w2 = AnonymousClass001.A0w();
                        if (zA04) {
                            mapA0w2.put(OG9.__redex_internal_original_name, String.valueOf(c11lA01.A03()));
                        }
                        mapA0w2.put("src", strOptString9);
                        A0B(this, "duplicate", strOptString7, strOptString4, null, mapA0w2, 0L);
                        return;
                    }
                    if (linkedList.size() > 100) {
                        C18960nH.A0F("FbnsServiceDelegate", "Limit reached: Ignore notification. Missing limitSize() call?");
                    } else {
                        linkedList.add(pair);
                    }
                }
                LinkedList linkedList2 = anonymousClass166A04.A01;
                if (linkedList2.size() > 100) {
                    C18960nH.A0O("FbnsServiceDelegate", "notifications %d size limit reached", 100);
                    Pair pair2 = (Pair) linkedList2.removeFirst();
                    if (pair2 != null) {
                        this.A04.A06(new C11E(C0Cy.DATA_EXPIRED, C11L.A01("Oldest")), (String) pair2.first, (String) pair2.second);
                        this.A08.A01("notifications_store_limit_reached", new String[]{AbstractC09830Mx.A02(this), strOptString4}, 1L);
                    }
                }
                Intent intentA03 = A03(num, strOptString4, "message", strOptString6, strOptString2);
                if (!TextUtils.isEmpty(strOptString3)) {
                    intentA03.putExtra("token", strOptString3);
                }
                if (!TextUtils.isEmpty(strOptString5)) {
                    intentA03.putExtra("collapse_key", strOptString5);
                }
                C265615q c265615q = this.A04;
                if (TextUtils.isEmpty(strOptString7)) {
                    c265615q.A00.A0q(c11lA01, "", "null pnid", null, null, strOptString9);
                    c0Cy = C0Cy.DATA_INVALID;
                    strA0Z = "Missing pnid";
                } else {
                    String str11 = intentA03.getPackage();
                    if (TextUtils.isEmpty(str11)) {
                        strA0Z = AbstractC10760Rg.A0Z("Error: invalid receiver = ", str11);
                        c265615q.A00.A0q(c11lA01, "", "invalid dpn", strOptString7, strA0Z, strOptString9);
                        c0Cy = C0Cy.PACKAGE_INVALID;
                    } else {
                        try {
                            ((C07890Cs) AbstractC07800Ch.A00).A01(intentA03, c265615q.A05).DKJ();
                            intentA03.putExtra("extra_notification_sender", c265615q.A04.getPackageName());
                            intentA03.putExtra("extra_notification_id", strOptString7);
                            if (!zOptBoolean) {
                                try {
                                    C259713h c259713hA02 = c265615q.A02(str11);
                                    if (jOptLong != 0) {
                                        c11lA015 = C11L.A01(Long.valueOf(jOptLong));
                                    }
                                    c259713hA02.A03(intentA03, c11lA01, c11lA015, c11lA012, c11lA013, strOptString7, strOptString8, strOptString9);
                                    C259713h c259713hA022 = c265615q.A02(str11);
                                    synchronized (c259713hA022) {
                                        LinkedHashSet linkedHashSet = c259713hA022.A03;
                                        if (linkedHashSet.size() > c259713hA022.A00) {
                                            Iterator it = linkedHashSet.iterator();
                                            if (it.hasNext()) {
                                                String strA0h = AnonymousClass001.A0h(it);
                                                it.remove();
                                                C259713h.A00(c259713hA022, strA0h);
                                                C11S c11sAQE2 = c259713hA022.A01.AQE();
                                                c11sAQE2.Co5(strA0h);
                                                C259713h.A01(c11sAQE2, c259713hA022);
                                            }
                                        }
                                    }
                                } catch (IllegalStateException e6) {
                                    c0Cy = C0Cy.DATA_INVALID;
                                    th = e6;
                                    c11lA00 = C11L.A00(th.getMessage());
                                    c11eA00 = new C11E(c0Cy, c11lA00);
                                    c0Cy2 = c11eA00.A00;
                                    if (!c0Cy2.A01()) {
                                    }
                                    C11L.A01(Long.valueOf(jOptLong));
                                    ConcurrentMap concurrentMap = super.A05.A0D;
                                    concurrentMap.putIfAbsent(strOptString4, new AtomicLong());
                                    ((AtomicLong) concurrentMap.get(strOptString4)).incrementAndGet();
                                    return;
                                }
                            } else {
                                FbnsServiceDelegate fbnsServiceDelegate = c265615q.A00;
                                String strA0b = strOptString7;
                                if (str11 != null) {
                                    strA0b = AbstractC10760Rg.A0b(strOptString7, str11, '_');
                                }
                                if (jOptLong == 0) {
                                    c11lA014 = c11lA015;
                                } else {
                                    c11lA014 = C11L.A01(Long.valueOf(jOptLong));
                                }
                                C257312j c257312j2 = new C257312j();
                                c257312j2.A00 = 0L;
                                c257312j2.A01 = c11lA01;
                                c257312j2.A03 = c11lA014;
                                c257312j2.A06 = strOptString9;
                                c257312j2.A02 = c11lA012;
                                c257312j2.A05 = strOptString7;
                                c257312j2.A04 = str11;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                AnonymousClass166 anonymousClass166A042 = fbnsServiceDelegate.A04(str11);
                                synchronized (AnonymousClass166.A02) {
                                    LinkedHashMap linkedHashMap = anonymousClass166A042.A00;
                                    if (linkedHashMap.size() >= 100 && (c257312j = (C257312j) linkedHashMap.remove(linkedHashMap.keySet().iterator().next())) != null) {
                                        c11lA015 = C11L.A01(c257312j);
                                    }
                                    linkedHashMap.put(strA0b, c257312j2);
                                }
                                if (c11lA015.A04()) {
                                    fbnsServiceDelegate.A0p(new C11E(C0Cy.DATA_EXPIRED, C11L.A01("Oldest in non-persistent cache")), (C257312j) c11lA015.A03(), ((C257312j) c11lA015.A03()).A05, ((C257312j) c11lA015.A03()).A04);
                                }
                            }
                            c11eA00 = C265615q.A00(intentA03, c11lA01, c265615q, strOptString9);
                            C0Cy c0Cy3 = c11eA00.A00;
                            if (c0Cy3.A00()) {
                                c265615q.A06(c11eA00, strOptString7, str11);
                            } else if (!c0Cy3.A01()) {
                                C11L.A01(Long.valueOf(jOptLong));
                                C16L c16l2 = c265615q.A00.A08;
                                if (c16l2 != null) {
                                    c16l2.A01("notifications", new String[]{"intermittent_fail", str11}, 1L);
                                }
                            }
                        } catch (C11F e7) {
                            c0Cy = e7.mResult;
                            th = e7;
                        }
                        c0Cy2 = c11eA00.A00;
                        if (!c0Cy2.A01()) {
                            String strName = c0Cy2.name();
                            A0q(c11lA01, strOptString4, strName, strOptString7, AbstractC10760Rg.A0x("Error: Delivery helper failed notifId = ", strOptString7, "; reason = ", strName), strOptString9);
                        } else {
                            C16L c16l3 = this.A08;
                            if (c16l3 != null) {
                                c16l3.A01("notifications", new String[]{"broadcast_sent", strOptString4}, 1L);
                            }
                        }
                        C11L.A01(Long.valueOf(jOptLong));
                        ConcurrentMap concurrentMap2 = super.A05.A0D;
                        concurrentMap2.putIfAbsent(strOptString4, new AtomicLong());
                        ((AtomicLong) concurrentMap2.get(strOptString4)).incrementAndGet();
                        return;
                    }
                }
                c11lA00 = C11L.A01(strA0Z);
                c11eA00 = new C11E(c0Cy, c11lA00);
                c0Cy2 = c11eA00.A00;
                if (!c0Cy2.A01()) {
                }
                C11L.A01(Long.valueOf(jOptLong));
                ConcurrentMap concurrentMap22 = super.A05.A0D;
                concurrentMap22.putIfAbsent(strOptString4, new AtomicLong());
                ((AtomicLong) concurrentMap22.get(strOptString4)).incrementAndGet();
                return;
            } catch (JSONException e8) {
                e = e8;
            }
            e = e8;
        } catch (UnsupportedEncodingException unused) {
            throw AnonymousClass001.A0T("UTF-8 not supported");
        }
        C18960nH.A0K("FbnsServiceDelegate", "receive/publish/payload_exception; topic=%s", e, str);
        C16L c16l4 = this.A08;
        Integer num3 = C0RG.A00;
        c16l4.A00(num3.intValue() != 0 ? "UNEXPECTED_TOPIC" : "JSON_PARSE_ERROR", str);
        this.A02.A00(num3, str);
        this.A03.Bes(AbstractC10760Rg.A0Z("Error: invalid payload = ", str2));
    }
}
