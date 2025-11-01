package p000X;

import android.os.Process;
import com.facebook.systrace.Systrace;

/* renamed from: X.0xi */
/* loaded from: classes.dex */
public abstract class AbstractC24410xi {
    public static final AbstractC24410xi $redex_init_class = null;

    static {
        AbstractC23620vY.A01(new C24450xn());
    }

    public static void A00() {
        if ((64 & AbstractC23620vY.A02) != 0) {
            Systrace.A0D("thread_name", Process.myTid(), Thread.currentThread().getName());
        }
    }
}
