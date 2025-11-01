package p000X;

import android.os.Process;
import java.lang.reflect.Field;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes9.dex */
public final class O73 implements Runnable {
    public static final String __redex_internal_original_name = "ThreadPoolExecutorWatchdog$1";
    public final /* synthetic */ OGN A00;

    public O73(OGN ogn) {
        this.A00 = ogn;
    }

    @Override // java.lang.Runnable
    public void run() {
        Field field;
        OGN ogn = this.A00;
        ogn.A04 = Thread.currentThread();
        ogn.A00 = Process.myTid();
        if (OGN.A0D) {
            ThreadPoolExecutor threadPoolExecutor = ogn.A07;
            try {
                if (OGN.A0B == null) {
                    Field declaredField = ThreadPoolExecutor.class.getDeclaredField("workers");
                    OGN.A0B = declaredField;
                    declaredField.setAccessible(true);
                }
                field = OGN.A0B;
            } catch (Throwable unused) {
            }
            Set set = field != null ? (Set) field.get(threadPoolExecutor) : null;
            ogn.A05 = set;
        }
    }
}
