package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.SystemClock;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.base.Preconditions;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.OAn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50049OAn implements Runnable {
    public static final String __redex_internal_original_name = "BugReportWriter$runFutures$18";
    public final /* synthetic */ NP9 A00;
    public final /* synthetic */ File A01;

    public RunnableC50049OAn(NP9 np9, File file) {
        this.A00 = np9;
        this.A01 = file;
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x023e: IF  (r8 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:87:0x0248, block:B:83:0x023e */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6 A[Catch: IOException -> 0x0207, all -> 0x023d, TryCatch #7 {IOException -> 0x0207, blocks: (B:5:0x0021, B:7:0x0029, B:8:0x002f, B:26:0x008d, B:27:0x0090, B:29:0x00a6, B:31:0x00b9, B:32:0x00fa, B:34:0x0100, B:36:0x0110, B:37:0x011a, B:39:0x0129, B:40:0x012f, B:41:0x0133, B:42:0x013b, B:44:0x0141, B:45:0x0179, B:46:0x0181, B:48:0x0187, B:49:0x01c5, B:51:0x01cb, B:52:0x01d3, B:53:0x01e5, B:54:0x01ef, B:21:0x0082, B:20:0x007f, B:25:0x0088, B:24:0x0085), top: B:102:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0141 A[Catch: JSONException -> 0x01ef, IOException -> 0x0207, all -> 0x023d, LOOP:2: B:42:0x013b->B:44:0x0141, LOOP_END, TryCatch #7 {IOException -> 0x0207, blocks: (B:5:0x0021, B:7:0x0029, B:8:0x002f, B:26:0x008d, B:27:0x0090, B:29:0x00a6, B:31:0x00b9, B:32:0x00fa, B:34:0x0100, B:36:0x0110, B:37:0x011a, B:39:0x0129, B:40:0x012f, B:41:0x0133, B:42:0x013b, B:44:0x0141, B:45:0x0179, B:46:0x0181, B:48:0x0187, B:49:0x01c5, B:51:0x01cb, B:52:0x01d3, B:53:0x01e5, B:54:0x01ef, B:21:0x0082, B:20:0x007f, B:25:0x0088, B:24:0x0085), top: B:102:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0187 A[Catch: JSONException -> 0x01ef, IOException -> 0x0207, all -> 0x023d, TryCatch #7 {IOException -> 0x0207, blocks: (B:5:0x0021, B:7:0x0029, B:8:0x002f, B:26:0x008d, B:27:0x0090, B:29:0x00a6, B:31:0x00b9, B:32:0x00fa, B:34:0x0100, B:36:0x0110, B:37:0x011a, B:39:0x0129, B:40:0x012f, B:41:0x0133, B:42:0x013b, B:44:0x0141, B:45:0x0179, B:46:0x0181, B:48:0x0187, B:49:0x01c5, B:51:0x01cb, B:52:0x01d3, B:53:0x01e5, B:54:0x01ef, B:21:0x0082, B:20:0x007f, B:25:0x0088, B:24:0x0085), top: B:102:0x0021 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        MQA mqaA00;
        BufferedWriter bufferedWriter;
        Writer writer;
        String str;
        StringBuilder sbA0k;
        OutputStream outputStream;
        ArrayList arrayListA0t;
        Iterator itA10;
        Iterator it;
        HttpURLConnection httpURLConnection;
        try {
            try {
                mqaA00 = NNX.A00(this.A01, "network_diagnostics.txt");
                try {
                    outputStream = mqaA00.A01;
                    bufferedWriter = new BufferedWriter(new PrintWriter(outputStream));
                } catch (IOException e) {
                    e = e;
                    bufferedWriter = null;
                } catch (Throwable th) {
                    th = th;
                    if (mqaA00 == null) {
                        throw th;
                    }
                    try {
                        mqaA00.A01.close();
                        throw th;
                    } catch (IOException e2) {
                        NHJ.A01("NetworkDiagnostics.Attachment.Close", "failed to close NetworkDiagnostics attachment", e2);
                        throw th;
                    }
                }
            } catch (IOException e3) {
                e = e3;
                mqaA00 = null;
                bufferedWriter = null;
            } catch (Throwable th2) {
                throw th2;
            }
            try {
                WeakReference weakReference = AbstractC47095McD.A00().A0E;
                Context context = weakReference != null ? (Context) weakReference.get() : null;
                HashMap mapA0w = AnonymousClass001.A0w();
                URL url = new URL(AbstractC22351AkC.A00(64));
                String host = url.getHost();
                String string = null;
                long jElapsedRealtime = -1;
                int responseCode = -1;
                try {
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                } catch (IOException e4) {
                    e = e4;
                } catch (Throwable th3) {
                    throw th3;
                }
                try {
                    httpURLConnection.setConnectTimeout(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                    httpURLConnection.setReadTimeout(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    C0F9.A02(httpURLConnection, -584464808);
                    jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    responseCode = httpURLConnection.getResponseCode();
                    C0F9.A00(httpURLConnection, -1838002473).close();
                    httpURLConnection.disconnect();
                } catch (IOException e5) {
                    e = e5;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    string = e.toString();
                    C46835MSa c46835MSa = new C46835MSa();
                    c46835MSa.A00 = responseCode;
                    c46835MSa.A01 = jElapsedRealtime;
                    c46835MSa.A02 = string;
                    mapA0w.put(host, c46835MSa);
                    arrayListA0t = AnonymousClass001.A0t();
                    if (context != null) {
                    }
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    itA10 = AnonymousClass001.A10(mapA0w);
                    while (itA10.hasNext()) {
                    }
                    JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                    it = arrayListA0t.iterator();
                    while (it.hasNext()) {
                    }
                    jSONObjectA15.put("allNetworkInfo", jSONArrayA12);
                    jSONObjectA15.put("probeResults", jSONObjectA152);
                    ECJ.A1E(bufferedWriter, jSONObjectA15);
                    bufferedWriter.close();
                    outputStream.close();
                } catch (Throwable th4) {
                    if (httpURLConnection == null) {
                        throw th4;
                    }
                    httpURLConnection.disconnect();
                    throw th4;
                }
                C46835MSa c46835MSa2 = new C46835MSa();
                c46835MSa2.A00 = responseCode;
                c46835MSa2.A01 = jElapsedRealtime;
                c46835MSa2.A02 = string;
                mapA0w.put(host, c46835MSa2);
                arrayListA0t = AnonymousClass001.A0t();
                if (context != null) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                    Preconditions.checkNotNull(connectivityManager);
                    for (Network network : connectivityManager.getAllNetworks()) {
                        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
                        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                        C48186MvY c48186MvY = new C48186MvY();
                        c48186MvY.A05 = AnonymousClass001.A0x();
                        c48186MvY.A04 = networkInfo.getTypeName();
                        c48186MvY.A03 = networkInfo.getSubtypeName();
                        c48186MvY.A02 = networkInfo.getDetailedState().toString();
                        c48186MvY.A06 = networkCapabilities.hasCapability(17);
                        c48186MvY.A07 = networkCapabilities.hasCapability(16);
                        Map map = C48186MvY.A08;
                        Iterator itA0v = C18O.A0v(map);
                        while (itA0v.hasNext()) {
                            Integer num = (Integer) itA0v.next();
                            if (networkCapabilities.hasTransport(num.intValue())) {
                                c48186MvY.A05.add(map.get(num));
                            }
                        }
                        c48186MvY.A00 = networkCapabilities.getLinkDownstreamBandwidthKbps();
                        c48186MvY.A01 = networkCapabilities.getLinkUpstreamBandwidthKbps();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(c48186MvY);
                    }
                }
                JSONObject jSONObjectA153 = AnonymousClass001.A15();
                try {
                    JSONObject jSONObjectA1522 = AnonymousClass001.A15();
                    itA10 = AnonymousClass001.A10(mapA0w);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        JSONObject jSONObjectA154 = AnonymousClass001.A15();
                        jSONObjectA154.put("responseCode", ((C46835MSa) entryA13.getValue()).A00);
                        jSONObjectA154.put("totalRequestTimeMs", ((C46835MSa) entryA13.getValue()).A01);
                        jSONObjectA154.put("error", ((C46835MSa) entryA13.getValue()).A02);
                        jSONObjectA1522.put(AnonymousClass001.A0j(entryA13), jSONObjectA154);
                    }
                    JSONArray jSONArrayA122 = AbstractC44810L6p.A12();
                    it = arrayListA0t.iterator();
                    while (it.hasNext()) {
                        C48186MvY c48186MvY2 = (C48186MvY) it.next();
                        JSONObject jSONObjectA155 = AnonymousClass001.A15();
                        jSONObjectA155.put("captivePortalDetected", c48186MvY2.A06);
                        jSONObjectA155.put("connectivityValidated", c48186MvY2.A07);
                        jSONObjectA155.put("detailedState", c48186MvY2.A02);
                        jSONObjectA155.put("firstHopDownstreamBandwidthKbps", c48186MvY2.A00);
                        jSONObjectA155.put("firstHopUpstreamBandwidthKbps", c48186MvY2.A01);
                        jSONObjectA155.put("subTypeName", c48186MvY2.A03);
                        JSONArray jSONArrayA123 = AbstractC44810L6p.A12();
                        Iterator it2 = c48186MvY2.A05.iterator();
                        while (it2.hasNext()) {
                            jSONArrayA123.put(it2.next());
                        }
                        jSONObjectA155.put("transports", jSONArrayA123);
                        jSONObjectA155.put("typeName", c48186MvY2.A04);
                        jSONArrayA122.put(jSONObjectA155);
                    }
                    jSONObjectA153.put("allNetworkInfo", jSONArrayA122);
                    jSONObjectA153.put("probeResults", jSONObjectA1522);
                } catch (JSONException unused) {
                }
                ECJ.A1E(bufferedWriter, jSONObjectA153);
                try {
                    bufferedWriter.close();
                } catch (IOException e6) {
                    NHJ.A01("NetworkDiagnostics.Close", "failed to close NetworkDiagnostics attachment writer", e6);
                }
                try {
                    outputStream.close();
                } catch (IOException e7) {
                    e = e7;
                    sbA0k = AnonymousClass001.A0k();
                    str = NP9.A0P;
                    NHJ.A02(C18P.A0n(str, "NetworkDiagnostics.Attachment.Close", sbA0k), "failed to close NetworkDiagnostics attachment", e);
                }
            } catch (IOException e8) {
                e = e8;
                str = NP9.A0P;
                NHJ.A02(AbstractC10760Rg.A0Z(str, "NetworkDiagnostics.Generate"), "failed to generate NetworkDiagnostics attachment", e);
                if (bufferedWriter != null) {
                    try {
                        bufferedWriter.close();
                    } catch (IOException e9) {
                        NHJ.A00(str, "NetworkDiagnostics.Close", "failed to close NetworkDiagnostics attachment writer", e9);
                    }
                }
                if (mqaA00 != null) {
                    try {
                        mqaA00.A01.close();
                    } catch (IOException e10) {
                        e = e10;
                        sbA0k = AnonymousClass001.A0k();
                        NHJ.A02(C18P.A0n(str, "NetworkDiagnostics.Attachment.Close", sbA0k), "failed to close NetworkDiagnostics attachment", e);
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e11) {
                    NHJ.A01("NetworkDiagnostics.Close", "failed to close NetworkDiagnostics attachment writer", e11);
                }
            }
        }
    }
}
