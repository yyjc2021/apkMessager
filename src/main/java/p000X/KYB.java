package p000X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.facebook.messaging.metrics.ViewMOSCalculator;
import dalvik.annotation.optimization.NeverInline;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes8.dex */
public final class KYB implements Runnable {
    public static final String __redex_internal_original_name = "Fb4aImageAnalyzer$analyze$future$1";
    public final /* synthetic */ Rect A00;
    public final /* synthetic */ C54Z A01;
    public final /* synthetic */ C4LQ A02;
    public final /* synthetic */ C5M4 A03;

    @NeverInline
    public KYB(Rect rect, C54Z c54z, C4LQ c4lq, C5M4 c5m4) {
        this.A02 = c4lq;
        this.A00 = rect;
        this.A03 = c5m4;
        this.A01 = c54z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iWidth;
        int iHeight;
        C111725Lp c111725Lp;
        C1076953w c1076953w;
        Map map;
        Object obj;
        C4LQ c4lq = this.A02;
        if (c4lq instanceof C2D5) {
            Rect rect = this.A00;
            if (rect != null) {
                iWidth = rect.width();
                iHeight = rect.height();
            } else {
                iWidth = 0;
                iHeight = 0;
            }
            C2D5 c2d5 = (C2D5) c4lq;
            Bitmap bitmap = c2d5.A04;
            C24750yX.A0C(bitmap);
            String string = null;
            try {
                c111725Lp = this.A01.A06;
            } catch (ClassCastException unused) {
            }
            if (c111725Lp != null) {
                Object obj2 = c111725Lp.A07;
                if ((obj2 instanceof C1076953w) && (c1076953w = (C1076953w) obj2) != null && (map = c1076953w.A02) != null && (obj = map.get(AbstractC93724aA.A00(1697))) != null) {
                    string = obj.toString();
                    if (string == null) {
                    }
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
                    bitmap.copyPixelsToBuffer(byteBufferAllocate);
                    byte[] bArrArray = byteBufferAllocate.array();
                    C40425JDu c40425JDu = ViewMOSCalculator.Companion;
                    C24750yX.A0F(bArrArray);
                    ViewMOSCalculator.calculateViewMOS(bArrArray, c2d5.AsR().getSizeInBytes(), c2d5.AsR().getWidth(), c2d5.AsR().getHeight(), iWidth, iHeight, string, true);
                }
            }
            string = "";
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
            bitmap.copyPixelsToBuffer(byteBufferAllocate2);
            byte[] bArrArray2 = byteBufferAllocate2.array();
            C40425JDu c40425JDu2 = ViewMOSCalculator.Companion;
            C24750yX.A0F(bArrArray2);
            ViewMOSCalculator.calculateViewMOS(bArrArray2, c2d5.AsR().getSizeInBytes(), c2d5.AsR().getWidth(), c2d5.AsR().getHeight(), iWidth, iHeight, string, true);
        }
    }
}
