package p000X;

import android.graphics.Rect;
import android.view.View;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class RKW implements Runnable {
    public static final String __redex_internal_original_name = "MapLogger$MapVisibilityRunnable";
    public WeakReference A00;

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Integer num;
        long j;
        String str;
        R1X r1x = (R1X) this.A00.get();
        if (r1x != null) {
            C53370QEf c53370QEf = r1x.A09;
            View view = r1x.A03;
            if (view.getGlobalVisibleRect(c53370QEf.A00) && view.isShown()) {
                long jHeight = r2.height() * r2.width();
                long height = view.getHeight() * view.getWidth();
                boolean zA1T = C18O.A1T((height > 0L ? 1 : (height == 0L ? 0 : -1)));
                boolean zA1S = C18O.A1S(((jHeight * 100) > (height * 25.0f) ? 1 : ((jHeight * 100) == (height * 25.0f) ? 0 : -1)));
                if (zA1T && zA1S) {
                    Rect rect = c53370QEf.A00;
                    view.getGlobalVisibleRect(rect);
                    int iWidth = rect.width();
                    view.getHitRect(rect);
                    float fWidth = (iWidth / rect.width()) * 100.0f;
                    if (Float.isNaN(fWidth)) {
                        fWidth = 0.0f;
                    }
                    if (fWidth < 20.0f) {
                        view.getGlobalVisibleRect(rect);
                        int iHeight = rect.height();
                        view.getHitRect(rect);
                        float fHeight = (iHeight / rect.height()) * 100.0f;
                        if (Float.isNaN(fHeight) || fHeight < 20.0f) {
                        }
                    }
                    num = C0RG.A01;
                }
            } else {
                num = C0RG.A0C;
            }
            if (r1x.A0D != num) {
                Integer num2 = C0RG.A01;
                C52442PnS c52442PnS = r1x.A0B;
                UserFlowLogger userFlowLogger = c52442PnS.A01;
                if (num == num2) {
                    if (userFlowLogger != null) {
                        j = c52442PnS.A00;
                        str = "map_visible";
                        userFlowLogger.flowMarkPoint(j, str);
                    }
                    r1x.A0D = num;
                } else {
                    if (userFlowLogger != null) {
                        j = c52442PnS.A00;
                        str = "map_invisible";
                        userFlowLogger.flowMarkPoint(j, str);
                    }
                    r1x.A0D = num;
                }
            }
            r1x.A02.postDelayed(r1x.A07, 500L);
        }
    }
}
