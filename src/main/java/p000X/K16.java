package p000X;

import android.view.FrameMetrics;
import android.view.Window;
import android.widget.ImageView;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.resources.p103ui.FbTextView;
import java.util.TreeSet;

/* loaded from: classes8.dex */
public final class K16 implements Window.OnFrameMetricsAvailableListener {
    public int A00;
    public int A01;
    public final /* synthetic */ C39229Ijy A02;

    public K16(C39229Ijy c39229Ijy) {
        this.A02 = c39229Ijy;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b9  */
    @Override // android.view.Window.OnFrameMetricsAvailableListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        C24750yX.A0G(frameMetrics, 1);
        C39229Ijy c39229Ijy = this.A02;
        if (c39229Ijy.A0O) {
            if (c39229Ijy.A06 != null) {
                char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '_', '.'};
                StringBuilder sbA0k = AnonymousClass001.A0k();
                for (long jCurrentTimeMillis = System.currentTimeMillis(); jCurrentTimeMillis > 0; jCurrentTimeMillis = (long) Math.floor(jCurrentTimeMillis / 64.0d)) {
                    sbA0k.append(cArr[(int) (jCurrentTimeMillis % 64)]);
                }
                C24750yX.A0C(sbA0k.toString());
                c39229Ijy.getHeight();
                c39229Ijy.getWidth();
            }
            ImageView imageView = c39229Ijy.A03;
            imageView.setVisibility(8);
            FbTextView fbTextView = c39229Ijy.A05;
            fbTextView.setVisibility(imageView.getVisibility() != 0 ? fbTextView.getVisibility() : 8);
        }
        this.A00++;
        float metric = new FrameMetrics(frameMetrics).getMetric(8) * 1.0E-6f;
        if (metric > 16.666666f) {
            int i2 = this.A01 + 1;
            this.A01 = i2;
            int i3 = this.A00;
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%.1fms %d/%d(%.1f%%)", Float.valueOf(metric), Integer.valueOf(i2), Integer.valueOf(i3), Float.valueOf((i2 * 100.0f) / i3));
            C24750yX.A0F(strLocaleSafe);
            C24750yX.A0G(strLocaleSafe, 1);
            if (c39229Ijy.A0N) {
                TreeSet treeSet = c39229Ijy.A0H;
                if (treeSet.isEmpty() || treeSet.contains("UI frame")) {
                    c39229Ijy.A0F.put("UI frame", strLocaleSafe);
                }
            }
            c39229Ijy.A0E();
        }
    }
}
