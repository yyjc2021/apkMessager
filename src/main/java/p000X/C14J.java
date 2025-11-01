package p000X;

import com.facebook.systrace.Systrace;
import java.io.IOException;

/* renamed from: X.14J, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C14J {
    public static volatile boolean A00;

    public static long A00(long j) throws IOException {
        if ((1 & AbstractC23620vY.A02) != 0 && !A00) {
            A00 = true;
            Systrace.A08("fburl.com/fbsystrace");
            Systrace.A08("USE fbsystrace");
            Systrace.A08("DO NOT USE systrace");
        } else if (A00 && (1 & AbstractC23620vY.A02) == 0) {
            A00 = false;
        }
        return j - System.nanoTime();
    }
}
