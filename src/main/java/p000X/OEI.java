package p000X;

import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OEI implements Runnable {
    public static final String __redex_internal_original_name = "FacebookVoltronDownloader$startDownloadInner$1";
    public final /* synthetic */ C3L3 A00;
    public final /* synthetic */ NGX A01;
    public final /* synthetic */ C60312oR A02;

    public OEI(C3L3 c3l3, NGX ngx, C60312oR c60312oR) {
        this.A02 = c60312oR;
        this.A00 = c3l3;
        this.A01 = ngx;
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x00c7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Exception {
        String str;
        Object objA0S;
        String str2;
        NotificationManager notificationManager;
        C60312oR c60312oR = this.A02;
        C3L3 c3l3 = this.A00;
        NGX ngx = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c3l3, ngx);
        for (M21 m21 : ngx.A05) {
            m21.A06(ngx.A03, ngx.A01);
        }
        Set set = c3l3.A02;
        if (set.isEmpty()) {
            ngx.A04(null, 3);
            return;
        }
        try {
            C60322oT c60322oT = c60312oR.A01;
            if (c60322oT != null) {
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c60322oT.A00;
                int i = c3l3.A00;
                lightweightQuickPerformanceLogger.markerPoint(11345739, i, "on_start_get_metadata");
                lightweightQuickPerformanceLogger.markerAnnotate(11345739, i, "use_case", c3l3.A01.name());
                lightweightQuickPerformanceLogger.markerAnnotate(11345739, i, "modules", AbstractC44811L6q.A1b(set, 0));
            }
            C48062Msw c48062Msw = new C48062Msw(ngx, c60312oR);
            C60172oC c60172oC = c60312oR.A03;
            try {
                FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A05(65552));
                HashSet hashSetA0x = AnonymousClass001.A0x();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    String strA02 = c60172oC.A04.A02(strA0h);
                    if (strA02 == null) {
                        throw C18O.A0W("Module hash is null for module: ", strA0h);
                    }
                    hashSetA0x.add(strA02);
                }
                CallerContext callerContextA06 = CallerContext.A06(C60172oC.class);
                C272118f.A01(148130);
                C1UK c1uk = (C1UK) C273418w.A0D(c60172oC.A01);
                C24750yX.A0G(fbUserSessionA08, zA0Q ? 1 : 0);
                C49440NoJ c49440NoJ = new C49440NoJ();
                c49440NoJ.A00 = fbUserSessionA08;
                c49440NoJ.A01 = c48062Msw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C48292Myj c48292Myj = new C48292Myj();
                c48292Myj.A00 = hashSetA0x;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1uk.A06(callerContextA06, c49440NoJ, c48292Myj);
                List<AnonymousClass106> list = c48062Msw.A00;
                C60322oT c60322oT2 = c60312oR.A01;
                if (c60322oT2 != null) {
                    if (list != null) {
                        boolean z = list.isEmpty() ? false : true;
                        c60322oT2.A00.markerPoint(11345739, c3l3.A00, "on_complete_get_metadata", String.valueOf(z));
                    }
                }
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                boolean z2 = false;
                if (list != null) {
                    for (AnonymousClass106 anonymousClass106 : list) {
                        String str3 = anonymousClass106.A03;
                        if (!set.contains(str3)) {
                            C18960nH.A0P("FacebookVoltronDownloader", "DownloadableAppModuleMetadata for unrequested module: %s", anonymousClass106);
                        } else if (anonymousClass106.A00 != null) {
                            hashSetA0x2.add(str3);
                        }
                    }
                }
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    String strA0h2 = AnonymousClass001.A0h(it2);
                    if (!hashSetA0x2.contains(strA0h2)) {
                        C24750yX.A0G(strA0h2, 0);
                        RuntimeException runtimeExceptionA0T = AnonymousClass001.A0T("Failed to download module - no metadata found.");
                        C18960nH.A0N("DownloadStateHandler", "Server metadata not found for app module split %s. (Expected for local builds. See https://fburl.com/ms5kw160.)", strA0h2);
                        for (M21 m212 : ngx.A05) {
                            m212.A08(strA0h2);
                            m212.A09(strA0h2, 4);
                        }
                        NGX.A00(ngx, runtimeExceptionA0T, 4);
                        z2 = true;
                    }
                }
                if (list == null || list.isEmpty()) {
                    ngx.A04(AnonymousClass001.A0T("Failed to download module - no metadata found."), 4);
                    return;
                }
                for (AnonymousClass106 anonymousClass1062 : list) {
                    Map map = c60312oR.A08;
                    synchronized (map) {
                        try {
                            str = anonymousClass1062.A03;
                            objA0S = map.get(str);
                            if (objA0S == null) {
                                objA0S = AnonymousClass001.A0S();
                                map.put(str, objA0S);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    synchronized (objA0S) {
                        try {
                            C02B c02b = C02A.A03;
                            if (c02b.A00().A00(str) == C0RG.A0C || (str2 = anonymousClass1062.A00) == null || str2.length() == 0) {
                                c02b.A00().A00(str);
                                ngx.A02(anonymousClass1062, null, zA0Q ? 1 : 0);
                            } else {
                                try {
                                    C60322oT c60322oT3 = c60312oR.A01;
                                    if (c60322oT3 != null) {
                                        c60322oT3.A00.markerPoint(11345739, c3l3.A00, "on_start_download_module");
                                    }
                                    for (M21 m213 : ngx.A05) {
                                        m213.A08(anonymousClass1062.A03);
                                    }
                                    C08240Eg c08240Eg = c60312oR.A06;
                                    C24750yX.A0G(c08240Eg, 2);
                                    MT4 mt4 = new MT4();
                                    mt4.A00 = ngx;
                                    mt4.A02 = c08240Eg;
                                    mt4.A01 = anonymousClass1062;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    if (str2.length() == 0) {
                                        C18960nH.A0N("FacebookVoltronDownloader", "No download URI for %s", str);
                                        ngx.A02(anonymousClass1062, AnonymousClass001.A0T("Failed to download module - incomplete metadata."), 5);
                                    } else {
                                        Context context = c60312oR.A02;
                                        C24750yX.A0G(context, 0);
                                        CallerContext callerContextA062 = CallerContext.A06(C60172oC.class);
                                        O0Y o0y = new O0Y(mt4, c60172oC);
                                        ImmutableMap immutableMap = C112425Or.A06;
                                        C112425Or c112425Or = new C112425Or(C0C4.A04(str2), callerContextA062, RequestPriority.INTERACTIVE, o0y, RegularImmutableMap.A03);
                                        try {
                                            C60182oD c60182oD = c60172oC.A03;
                                            try {
                                                Notification.Builder builder = new Notification.Builder(context);
                                                builder.setContentTitle(context.getResources().getString(2132026965));
                                                builder.setContentText(context.getResources().getString(2132026964));
                                                builder.setSmallIcon(R.drawable.stat_sys_download);
                                                builder.setOngoing(zA0Q);
                                                builder.setPriority(-1);
                                                notificationManager = c60182oD.A00;
                                                notificationManager.notify(983563, builder.getNotification());
                                            } catch (RuntimeException unused) {
                                                notificationManager = c60182oD.A00;
                                                notificationManager.cancel(983563);
                                            }
                                            c60172oC.A02.A02(c112425Or);
                                            notificationManager.cancel(983563);
                                        } catch (Throwable th2) {
                                            c60172oC.A03.A00.cancel(983563);
                                            throw th2;
                                        }
                                    }
                                } catch (IOException e) {
                                    C18960nH.A0K("FacebookVoltronDownloader", "downloading module %s failed", e, str);
                                    ngx.A02(anonymousClass1062, e, 2);
                                }
                            }
                        } finally {
                        }
                    }
                }
                if (z2) {
                    ngx.A04(null, 2);
                    C18960nH.A0E("FacebookVoltronDownloader", "startDownload failed due to invalid modules");
                }
            } catch (Exception e2) {
                if (e2 instanceof IOException) {
                    c48062Msw.A01.A03((IOException) e2, 2, 0);
                    throw e2;
                }
                if (!(e2 instanceof C46688MLs)) {
                    throw AnonymousClass001.A0U(e2);
                }
                IOException iOException = new IOException(e2);
                c48062Msw.A01.A03(iOException, 2, 0);
                throw iOException;
            }
        } catch (IOException e3) {
            ngx.A04(e3, 2);
            C18960nH.A0H("FacebookVoltronDownloader", "startDownload failed", e3);
        }
    }
}
