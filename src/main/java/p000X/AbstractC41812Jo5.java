package p000X;

import android.os.Build;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Jo5 */
/* loaded from: classes8.dex */
public abstract class AbstractC41812Jo5 {
    public static final void A00(View view) {
        JCQ.A00(AbstractC93734aB.A0B(view), C0RG.A04, 1);
        view.performHapticFeedback(1, 1);
    }

    @NeverInline
    public static final void A01(View view, int i) {
        C24750yX.A0G(view, 0);
        JCQ.A00(AbstractC93734aB.A0B(view), C0RG.A04, i);
        view.performHapticFeedback(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(View view, Integer num) {
        int i;
        int i2 = 17;
        switch (AbstractC36436HSr.A0E(num, 1)) {
            case 0:
                i = Build.VERSION.SDK_INT;
                i2 = 21;
                if (i < 34) {
                    i2 = 1;
                    break;
                }
                break;
            case 1:
                i2 = 3;
                if (Build.VERSION.SDK_INT >= 34) {
                    i2 = 22;
                    break;
                }
                break;
            case 2:
            case 7:
            case 8:
            default:
                i = Build.VERSION.SDK_INT;
                i2 = 25;
                if (i < 34) {
                }
                break;
            case 3:
                i2 = 6;
                break;
            case 4:
            case 10:
                i2 = 16;
                if (Build.VERSION.SDK_INT < 30) {
                }
                break;
            case 5:
                i2 = 4;
                break;
            case 6:
                i2 = 0;
                break;
            case 9:
                if (Build.VERSION.SDK_INT < 30) {
                }
                break;
        }
        JCQ.A00(AbstractC93734aB.A0B(view), num, i2);
        view.performHapticFeedback(i2);
    }
}
