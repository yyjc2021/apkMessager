package p000X;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.3ym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C85613ym {
    public static C85623yn A04;
    public static String A05;
    public static final AtomicInteger A06 = new AtomicInteger();
    public final int A00;
    public final FbNetworkManager A01;
    public final QuickPerformanceLogger A02;
    public final String A03;

    public C85613ym(QuickPerformanceLogger quickPerformanceLogger, Boolean bool, String str, String str2, String str3) {
        FbNetworkManager fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
        this.A01 = fbNetworkManager;
        this.A02 = quickPerformanceLogger;
        String string = AbstractC066106z.A00().toString();
        this.A03 = string;
        int iIncrementAndGet = A06.incrementAndGet();
        this.A00 = iIncrementAndGet;
        A04 = new C85623yn();
        String strA0G = fbNetworkManager.A0G();
        strA0G = AbstractC57752iI.A00(strA0G, "WIFI/") ? null : strA0G;
        AbstractC85643yp.A00(quickPerformanceLogger, new C85633yo(string, true), TimeUnit.NANOSECONDS, 238949517, iIncrementAndGet, -1L, true);
        MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(238949517, iIncrementAndGet);
        markerEditorWithMarker.annotate("reason", str);
        markerEditorWithMarker.annotate("carrier_id_before", str2);
        markerEditorWithMarker.annotate("eligibility_hash_before", str3);
        markerEditorWithMarker.annotate("dialtone_state_before", bool.booleanValue());
        markerEditorWithMarker.annotate("prev_network_details", A05);
        markerEditorWithMarker.annotate("start_network_details", strA0G);
        markerEditorWithMarker.markerEditingCompleted();
        A05 = strA0G;
    }

    public void A00() {
        if (A04.A00(32)) {
            this.A02.withMarker(238949517, this.A00).pointEditor("fetch_zero_token_zero_rating_disabled").pointEditingCompleted().markerEditingCompleted();
        }
    }

    public void A01() {
        if (A04.A00(16)) {
            this.A02.withMarker(238949517, this.A00).pointEditor("no_network").markerEditingCompleted();
        }
    }

    public void A02(boolean z, String str) {
        this.A02.withMarker(238949517, this.A00).pointEditor("fetch_zero_token").addPointData("reason", str).addPointData("fromUnknownState", z).pointEditingCompleted().markerEditingCompleted();
    }
}
