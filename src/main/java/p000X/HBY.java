package p000X;

import com.facebook.xanalytics.XAnalyticsNative;
import com.facebook.xanalytics.provider.NativeXAnalyticsProvider;

/* loaded from: classes7.dex */
public final class HBY implements Runnable {
    public static final String __redex_internal_original_name = "NativeXAnalyticsProvider$2";
    public final /* synthetic */ NativeXAnalyticsProvider A00;

    public HBY(NativeXAnalyticsProvider nativeXAnalyticsProvider) {
        this.A00 = nativeXAnalyticsProvider;
    }

    @Override // java.lang.Runnable
    public void run() {
        XAnalyticsNative xAnalyticsNative = this.A00.A03;
        xAnalyticsNative.flush();
        xAnalyticsNative.kickOffUpload();
    }
}
