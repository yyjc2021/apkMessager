package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;

/* renamed from: X.0uL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC22980uL {
    public static String A00;
    public static String A01;
    public static String A02;
    public static ExecutorService A03;
    public static boolean A04;

    @NeverInline
    public static void A00(String str, Map map) {
        if (A04) {
            A01(str, map);
        }
    }

    public static void A01(final String str, final Map map) {
        ExecutorService executorService;
        if (!A04 || (executorService = A03) == null) {
            return;
        }
        try {
            executorService.execute(new Runnable() { // from class: X.0uK
                public static final String __redex_internal_original_name = "LacrimaAvailabilityPing$1";

                @Override // java.lang.Runnable
                public void run() {
                    String string;
                    HttpsURLConnection httpsURLConnection;
                    int i = 0;
                    do {
                        String str2 = str;
                        Map map2 = map;
                        HttpsURLConnection httpsURLConnection2 = null;
                        try {
                            StringBuilder sbA0o = AnonymousClass001.A0o("user_id=0&report_type=debug_ping&debug_ping_ver=");
                            sbA0o.append(10);
                            String str3 = AbstractC22980uL.A00;
                            if (str3 != null) {
                                sbA0o.append("&session_id=");
                                sbA0o.append(URLEncoder.encode(str3, "UTF-8"));
                            }
                            String str4 = AbstractC22980uL.A01;
                            if (str4 != null) {
                                sbA0o.append("&app_id=");
                                sbA0o.append(str4);
                            }
                            sbA0o.append("&extra_data[checkpoint]=");
                            sbA0o.append(URLEncoder.encode(str2, "UTF-8"));
                            String str5 = AbstractC22980uL.A02;
                            if (str5 != null) {
                                sbA0o.append("&extra_data[process]=");
                                sbA0o.append(URLEncoder.encode(str5, "UTF-8"));
                            }
                            int i2 = AbstractC23020uP.A00;
                            if (i2 >= 0) {
                                sbA0o.append("&extra_data[mode]=");
                                sbA0o.append(i2);
                            }
                            int i3 = AbstractC23020uP.A02;
                            if (i3 > 0) {
                                sbA0o.append("&extra_data[uf_mode]=");
                                sbA0o.append(i3);
                            }
                            int i4 = AbstractC23020uP.A01;
                            if (i4 >= 0) {
                                sbA0o.append("&extra_data[max_upload_attempt]=");
                                sbA0o.append(i4);
                            }
                            if (map2 != null) {
                                Iterator itA12 = AnonymousClass001.A12(map2);
                                while (itA12.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    sbA0o.append("&extra_data[");
                                    sbA0o.append(URLEncoder.encode(AnonymousClass001.A0j(entryA13), "UTF-8"));
                                    sbA0o.append("]=");
                                    sbA0o.append(URLEncoder.encode(AnonymousClass001.A0i(entryA13), "UTF-8"));
                                }
                            }
                            string = sbA0o.toString();
                            httpsURLConnection = (HttpsURLConnection) new URL("https://b-www.facebook.com/mobile/extra_data_collector/").openConnection();
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            C24510xx c24510xx = new C24510xx();
                            SSLContext sSLContext = SSLContext.getInstance("TLS");
                            sSLContext.init(null, c24510xx.A00, null);
                            byte[] bArrA0J = AnonymousClass002.A0J(string, httpsURLConnection, sSLContext);
                            C0F9.A02(httpsURLConnection, 803474198);
                            C0FB c0fbA01 = C0F9.A01(httpsURLConnection, -494451217);
                            try {
                                c0fbA01.write(bArrA0J);
                                c0fbA01.close();
                                boolean z = httpsURLConnection.getResponseCode() == 200;
                                try {
                                    httpsURLConnection.disconnect();
                                } catch (Throwable th2) {
                                    th2.printStackTrace();
                                }
                                if (z) {
                                    return;
                                }
                            } catch (Throwable th3) {
                                try {
                                    c0fbA01.close();
                                } catch (Throwable th4) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                                }
                                throw th3;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            httpsURLConnection2 = httpsURLConnection;
                            try {
                                th.printStackTrace();
                                if (httpsURLConnection2 != null) {
                                    httpsURLConnection2.disconnect();
                                }
                                i++;
                            } catch (Throwable th6) {
                                if (httpsURLConnection2 != null) {
                                    try {
                                        httpsURLConnection2.disconnect();
                                        throw th6;
                                    } catch (Throwable th7) {
                                        th7.printStackTrace();
                                        throw th6;
                                    }
                                }
                                throw th6;
                            }
                        }
                        i++;
                    } while (i < 3);
                }
            });
        } catch (Throwable unused) {
        }
    }
}
