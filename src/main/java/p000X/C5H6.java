package p000X;

import android.text.TextUtils;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.5H6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5H6 {
    public static final AtomicInteger A05 = new AtomicInteger();
    public final int A00;
    public final QuickPerformanceLogger A01;
    public final C85623yn A02;
    public final String A03;
    public final String A04;

    public C5H6(QuickPerformanceLogger quickPerformanceLogger, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2) {
        int iIncrementAndGet = A05.incrementAndGet();
        this.A00 = iIncrementAndGet;
        this.A02 = new C85623yn();
        this.A01 = quickPerformanceLogger;
        this.A03 = str3;
        this.A04 = str4;
        if (str7 != null) {
            AbstractC85643yp.A00(quickPerformanceLogger, new C85633yo(str7, false), TimeUnit.NANOSECONDS, 238960560, iIncrementAndGet, -1L, true);
        } else {
            quickPerformanceLogger.markerStart(238960560, iIncrementAndGet, true);
        }
        MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(238960560, iIncrementAndGet);
        markerEditorWithMarker.annotate("reason", str);
        markerEditorWithMarker.annotate("from_unknown_state", z2);
        markerEditorWithMarker.annotate("carrier_id_before", str2);
        markerEditorWithMarker.annotate("product_alias_before", str6);
        markerEditorWithMarker.annotate("free_eligibility_hash_before", str3);
        markerEditorWithMarker.annotate("paid_eligibility_hash_before", str4);
        markerEditorWithMarker.annotate("dialtone_state_before", bool.booleanValue());
        markerEditorWithMarker.annotate("dual_token", z);
        markerEditorWithMarker.annotate("token_type", str5);
        markerEditorWithMarker.markerEditingCompleted();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C5H6 c5h6, Boolean bool, String str, String str2, String str3, String str4, short s) {
        boolean z;
        boolean z2;
        if (c5h6.A02.A00(1)) {
            if (TextUtils.isEmpty(str2)) {
                z = TextUtils.isEmpty(str3) ? false : true;
            }
            if (str2.equals(c5h6.A03)) {
                z2 = str3.equals(c5h6.A04) ? false : true;
            }
            QuickPerformanceLogger quickPerformanceLogger = c5h6.A01;
            int i = c5h6.A00;
            MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(238960560, i);
            markerEditorWithMarker.annotate("carrier_id_after", str);
            markerEditorWithMarker.annotate("eligibility_changed", z && z2);
            markerEditorWithMarker.annotate("free_eligibility_hash_after", str2);
            markerEditorWithMarker.annotate("paid_eligibility_hash_after", str3);
            markerEditorWithMarker.annotate("dialtone_state_after", bool.booleanValue());
            markerEditorWithMarker.annotate("product_alias_after", str4);
            markerEditorWithMarker.markerEditingCompleted();
            quickPerformanceLogger.markerEnd(238960560, i, s);
        }
    }

    public void A01() {
        if (this.A02.A01(8)) {
            this.A01.markerPoint(238960560, this.A00, "fetch_zero_token_already_fetching_token");
        }
        this.A01.markerEnd(238960560, this.A00, (short) 4);
    }

    public void A02() {
        if (this.A02.A01(4)) {
            this.A01.markerPoint(238960560, this.A00, AbstractC76793hO.A00(490));
        }
        this.A01.markerEnd(238960560, this.A00, (short) 4);
    }

    public void A03(boolean z, long j) {
        if (this.A02.A00(16)) {
            MarkerEditor markerEditorWithMarker = this.A01.withMarker(238960560, this.A00);
            markerEditorWithMarker.annotate("graphql", z);
            markerEditorWithMarker.annotate("token_age_ms", j);
            markerEditorWithMarker.point("fetch_zero_token");
            markerEditorWithMarker.markerEditingCompleted();
        }
    }
}
