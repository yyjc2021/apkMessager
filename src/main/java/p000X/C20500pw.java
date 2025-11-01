package p000X;

import android.app.Application;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.facebook.acra.util.InputStreamField;
import com.facebook.common.build.BuildConstants;
import com.facebook.errorreporting.field.ReportFieldBase;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: X.0pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20500pw {
    public static String A03 = "0";
    public static String A04 = "0";
    public static String A05 = "0";
    public static Application A06;
    public static C20500pw A07;
    public static File A08;
    public static Callable A09;
    public static Callable A0A;
    public static Callable A0B;
    public static boolean A0C;
    public static final Object A0D = AnonymousClass001.A0S();
    public C0GV A00;
    public String A01;
    public Executor A02;

    public synchronized void A06(final String str, final Map map) {
        Executor executorA00;
        int i = AbstractC20300pb.A00;
        if (i == 7) {
            if ("android_large_soft_error".equals(str)) {
                if (C20570q8.A00 == null) {
                    synchronized (C20570q8.class) {
                        executorA00 = C20570q8.A00;
                        if (executorA00 == null) {
                            C20570q8.A00 = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC20560q7("softErrorSender", 15));
                            executorA00 = C20570q8.A00;
                        }
                    }
                } else {
                    executorA00 = C20570q8.A00;
                }
            }
            executorA00.execute(new AbstractRunnableC20480pu() { // from class: X.0pv
                public static final String __redex_internal_original_name = "DirectReportInternal$2";

                @Override // java.lang.Runnable
                public void run() throws IOException {
                    String strA00;
                    try {
                        C20500pw c20500pw = this.A00;
                        C0GV c0gv = c20500pw.A00;
                        if (c0gv == null) {
                            List list = C0GV.A04;
                            c0gv = new C0GV(C0C4.A04(c20500pw.A01), new C0GW(), null, false);
                            c20500pw.A00 = c0gv;
                        }
                        Application application = C20500pw.A06;
                        if (application == null || c0gv.ADf(application)) {
                            String str2 = str;
                            Map map2 = map;
                            Properties properties = new Properties();
                            properties.putAll(map2);
                            properties.put(AbstractC19630oQ.A7P.name, str2);
                            C20500pw.A01();
                            try {
                                File file = C20500pw.A08;
                                HashMap mapA03 = AbstractC19550oF.A03();
                                if (mapA03.containsKey("ig.ig_server_rev_hash")) {
                                    properties.put(AbstractC19630oQ.A6U.name, mapA03.get("ig.ig_server_rev_hash"));
                                }
                                if (mapA03.containsKey("fb.report_source")) {
                                    properties.put(AbstractC19630oQ.A9g.name, mapA03.get("fb.report_source"));
                                    if (mapA03.containsKey("fb.testing.build_target")) {
                                        properties.put(AbstractC19630oQ.A7m.name, mapA03.get("fb.testing.build_target"));
                                    }
                                    if (file != null && (strA00 = AbstractC19550oF.A00(file)) != null) {
                                        properties.put(AbstractC19630oQ.A9i.name, strA00);
                                    }
                                }
                            } catch (IOException e) {
                                AbstractC23000uN.A00().C3q("DirectReportSource", e, null);
                                C18960nH.A0R("lacrima", e, "Failed to read report source ref");
                            }
                            HashMap mapA0w = AnonymousClass001.A0w();
                            c20500pw.A00.A00(new C0GT(properties), mapA0w, 1);
                            Iterator itA11 = AnonymousClass001.A11(mapA0w);
                            while (itA11.hasNext()) {
                                ((InputStreamField) itA11.next()).mInputStream.close();
                            }
                        }
                    } catch (Exception e2) {
                        AbstractC23000uN.A00().C3q("DirectSend", e2, null);
                        C18960nH.A0H("lacrima", "Failed to send direct report", e2);
                    }
                }
            });
        } else if (i == 4 && "android_large_soft_error".equals(str)) {
        }
        executorA00 = this.A02;
        if (executorA00 == null) {
            executorA00 = C20570q8.A00();
            this.A02 = executorA00;
        }
        executorA00.execute(new AbstractRunnableC20480pu() { // from class: X.0pv
            public static final String __redex_internal_original_name = "DirectReportInternal$2";

            @Override // java.lang.Runnable
            public void run() throws IOException {
                String strA00;
                try {
                    C20500pw c20500pw = this.A00;
                    C0GV c0gv = c20500pw.A00;
                    if (c0gv == null) {
                        List list = C0GV.A04;
                        c0gv = new C0GV(C0C4.A04(c20500pw.A01), new C0GW(), null, false);
                        c20500pw.A00 = c0gv;
                    }
                    Application application = C20500pw.A06;
                    if (application == null || c0gv.ADf(application)) {
                        String str2 = str;
                        Map map2 = map;
                        Properties properties = new Properties();
                        properties.putAll(map2);
                        properties.put(AbstractC19630oQ.A7P.name, str2);
                        C20500pw.A01();
                        try {
                            File file = C20500pw.A08;
                            HashMap mapA03 = AbstractC19550oF.A03();
                            if (mapA03.containsKey("ig.ig_server_rev_hash")) {
                                properties.put(AbstractC19630oQ.A6U.name, mapA03.get("ig.ig_server_rev_hash"));
                            }
                            if (mapA03.containsKey("fb.report_source")) {
                                properties.put(AbstractC19630oQ.A9g.name, mapA03.get("fb.report_source"));
                                if (mapA03.containsKey("fb.testing.build_target")) {
                                    properties.put(AbstractC19630oQ.A7m.name, mapA03.get("fb.testing.build_target"));
                                }
                                if (file != null && (strA00 = AbstractC19550oF.A00(file)) != null) {
                                    properties.put(AbstractC19630oQ.A9i.name, strA00);
                                }
                            }
                        } catch (IOException e) {
                            AbstractC23000uN.A00().C3q("DirectReportSource", e, null);
                            C18960nH.A0R("lacrima", e, "Failed to read report source ref");
                        }
                        HashMap mapA0w = AnonymousClass001.A0w();
                        c20500pw.A00.A00(new C0GT(properties), mapA0w, 1);
                        Iterator itA11 = AnonymousClass001.A11(mapA0w);
                        while (itA11.hasNext()) {
                            ((InputStreamField) itA11.next()).mInputStream.close();
                        }
                    }
                } catch (Exception e2) {
                    AbstractC23000uN.A00().C3q("DirectSend", e2, null);
                    C18960nH.A0H("lacrima", "Failed to send direct report", e2);
                }
            }
        });
    }

    public static C20500pw A00() {
        C20500pw c20500pw;
        synchronized (A0D) {
            c20500pw = A07;
            if (c20500pw == null) {
                String string = AbstractC23410v2.A00("mobile", "reliability_event_log_upload").toString();
                c20500pw = new C20500pw();
                c20500pw.A01 = string;
                c20500pw.A00 = null;
                A07 = c20500pw;
            }
        }
        return c20500pw;
    }

    public static void A01() {
        synchronized (A0D) {
            if (!A0C) {
                try {
                    Callable callable = A09;
                    if (callable != null) {
                        String str = (String) callable.call();
                        if (str == null) {
                            str = A04;
                        }
                        A04 = str;
                    }
                    Callable callable2 = A0B;
                    if (callable2 != null) {
                        String str2 = (String) callable2.call();
                        if (str2 == null) {
                            str2 = A05;
                        }
                        A05 = str2;
                    }
                    Callable callable3 = A0A;
                    if (callable3 != null) {
                        A08 = (File) callable3.call();
                    }
                } catch (Exception e) {
                    AbstractC23000uN.A00().C3q("DirectInitSelf", e, null);
                    C18960nH.A0H("lacrima", "Error lazy initializing DirectReportInternal", e);
                }
                A0C = true;
            }
        }
    }

    public static void A02(ReportFieldBase reportFieldBase, String str, Map map) {
        synchronized (A0D) {
            if (TextUtils.isEmpty(str)) {
                map.remove(reportFieldBase.name);
            } else if (TextUtils.isEmpty((CharSequence) map.get(reportFieldBase.name))) {
                map.put(reportFieldBase.name, str);
            }
        }
    }

    public static void A04(String str, String str2, Map map) {
        A02(AbstractC19630oQ.A5J, "soft_error", map);
        A02(AbstractC19630oQ.A4k, "i", map);
        A02(AbstractC19630oQ.AA2, str, map);
        A02(AbstractC19630oQ.AA3, str2, map);
        synchronized (A0D) {
            if (TextUtils.isEmpty((CharSequence) map.get("cause"))) {
                A02(AbstractC19630oQ.A5K, C0EL.A01(new RuntimeException(AbstractC10760Rg.A0k(str, " | ", str2), null)), map);
            }
        }
    }

    public static void A05(Map map) {
        ReportFieldString reportFieldString = AbstractC19630oQ.A7K;
        C17S c17s = new C17S(0);
        synchronized (A0D) {
            A02(reportFieldString, (String) c17s.get(), map);
        }
    }

    public static void A03(String str, String str2, String str3, String str4, Map map) {
        ReportFieldString reportFieldString;
        A01();
        if (AbstractC23020uP.A04) {
            A02(AbstractC19630oQ.A0D, Boolean.toString(true), map);
        }
        long jA06 = AnonymousClass001.A06();
        C19610oM c19610oM = AbstractC19630oQ.A3P;
        String string = Long.toString(jA06);
        A02(c19610oM, string, map);
        A02(AbstractC19630oQ.A1g, string, map);
        if (!DirectReports.A00 ? str != null : !TextUtils.isEmpty(str)) {
            C18960nH.A0F("lacrima", "User Id missing. Direct reports use 0 as user id.");
            A02(AbstractC19630oQ.AAZ, ConstantsKt.CAMERA_ID_FRONT, map);
        } else {
            A02(AbstractC19630oQ.AAZ, str, map);
        }
        if (str2 != null) {
            reportFieldString = AbstractC19630oQ.A3s;
        } else {
            C18960nH.A0F("lacrima", "ACTOR_ID missing. Direct reports use 0 as id.");
            reportFieldString = AbstractC19630oQ.A3s;
            str2 = "-6";
        }
        A02(reportFieldString, str2, map);
        if (str3 != null) {
            A02(AbstractC19630oQ.A3o, str3, map);
        } else {
            C18960nH.A0F("lacrima", "ACTING_ACCOUNT_ID missing. Direct reports use 0 as id.");
            A02(AbstractC19630oQ.A3o, ConstantsKt.CAMERA_ID_FRONT, map);
        }
        A02(AbstractC19630oQ.A5v, "lacrima_direct_report", map);
        A02(AbstractC19630oQ.A4u, "lacrima_direct_report", map);
        A02(AbstractC19630oQ.A9m, "lacrima_direct_report", map);
        A02(AbstractC19630oQ.A3c, Long.toString(C20280pZ.A01()), map);
        A02(AbstractC19630oQ.A1t, Long.toString(C20280pZ.A00()), map);
        A02(AbstractC19630oQ.A4i, "r", map);
        A02(AbstractC19630oQ.A30, Long.toString(BuildConstants.A01()), map);
        synchronized (A0D) {
            A02(AbstractC19630oQ.A4T, A03, map);
            if (DirectReports.A00 && "".equals(A04)) {
                A04 = ConstantsKt.CAMERA_ID_FRONT;
            }
            A02(AbstractC19630oQ.A5i, A04, map);
            A02(AbstractC19630oQ.A4p, A05, map);
            Application application = A06;
            if (application != null) {
                String packageName = application.getPackageName();
                if (str4 == null) {
                    str4 = "";
                }
                A02(AbstractC19630oQ.A4Y, AbstractC10760Rg.A0Z(packageName, "".equals(str4) ? "" : AbstractC10760Rg.A0Z(":", str4)), map);
                ReportFieldString reportFieldString2 = AbstractC19630oQ.AAM;
                ApplicationInfo applicationInfo = A06.getApplicationInfo();
                A02(reportFieldString2, applicationInfo == null ? "n/a" : Integer.toString(applicationInfo.targetSdkVersion), map);
            }
        }
        A02(AbstractC19630oQ.A0F, Boolean.toString(BuildConstants.A03()), map);
        A02(AbstractC19630oQ.A2j, Long.toString(Process.myPid()), map);
        A02(AbstractC19630oQ.A0U, Boolean.toString(BuildConstants.A04()), map);
        A02(AbstractC19630oQ.A5k, Build.MODEL, map);
        A02(AbstractC19630oQ.A5l, Build.DEVICE, map);
        A02(AbstractC19630oQ.A5g, Build.BRAND, map);
        A02(AbstractC19630oQ.A5n, Build.VERSION.RELEASE, map);
        A02(AbstractC19630oQ.A5q, "true", map);
        if (Build.VERSION.SDK_INT >= 30) {
            JSONObject jSONObjectA00 = C0GF.A00();
            if (jSONObjectA00.length() > 0) {
                A02(AbstractC19630oQ.A9u, jSONObjectA00.toString(), map);
            }
        }
        ReportFieldString reportFieldString3 = AbstractC19630oQ.A9d;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(Math.random());
        sbA0k.append("-");
        sbA0k.append(System.currentTimeMillis());
        A02(reportFieldString3, sbA0k.toString(), map);
        long jA01 = BuildConstants.A01();
        C19610oM c19610oM2 = AbstractC19630oQ.A1d;
        String string2 = Long.toString(jA01);
        A02(c19610oM2, string2, map);
        A02(AbstractC19630oQ.A2T, string2, map);
        A02(AbstractC19630oQ.A7l, BuildConfig.VERSION_NAME, map);
        A02(AbstractC19630oQ.A0A, Boolean.toString(true), map);
    }
}
