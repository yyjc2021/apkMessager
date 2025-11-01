package p000X;

import android.view.FrameMetrics;
import android.view.Window;
import com.facebook.common.stringformat.StringFormatUtil;

/* loaded from: classes8.dex */
public final class K17 implements Window.OnFrameMetricsAvailableListener {
    public int A00;
    public int A01;
    public final /* synthetic */ C39158Ihb A02;

    public K17(C39158Ihb c39158Ihb) {
        this.A02 = c39158Ihb;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        C24750yX.A0G(frameMetrics, 1);
        this.A00++;
        FrameMetrics frameMetrics2 = new FrameMetrics(frameMetrics);
        this.A00++;
        float metric = frameMetrics2.getMetric(8) * 1.0E-6f;
        if (metric > 16.666666f) {
            int i2 = this.A01 + 1;
            this.A01 = i2;
            int i3 = this.A00;
            this.A02.A07.put("UI frame", StringFormatUtil.formatStrLocaleSafe("%.1fms %d/%d(%.1f%%)", Float.valueOf(metric), Integer.valueOf(i2), Integer.valueOf(i3), Float.valueOf((i2 * 100.0f) / i3)));
        }
    }
}
