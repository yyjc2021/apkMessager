package p000X;

import android.os.SystemClock;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.3W5, reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3W5 implements Runnable {
    public static final String __redex_internal_original_name = "zzi";
    public /* synthetic */ long A00;
    public /* synthetic */ C72493Uu A01;
    public /* synthetic */ List A02;
    public /* synthetic */ List A03;
    public /* synthetic */ List A04;

    @Override // java.lang.Runnable
    public final void run() {
        C72493Uu c72493Uu = this.A01;
        long j = this.A00;
        List list = this.A02;
        List list2 = this.A03;
        List list3 = this.A04;
        int i = 0;
        long jMin = 0;
        do {
            jMin = Math.min(j, jMin + (j / 3));
            C72493Uu.A02(c72493Uu, null, Long.valueOf(jMin), Long.valueOf(j), null, null, 2, 0);
            SystemClock.sleep(C72493Uu.A0F);
            int i2 = ((C37H) ((C3LD) c72493Uu.A0E.get())).A01;
            if (i2 == 9 || i2 == 7 || i2 == 6) {
                return;
            } else {
                i++;
            }
        } while (i < 3);
        Executor executor = c72493Uu.A0C;
        C3W4 c3w4 = new C3W4();
        c3w4.A01 = c72493Uu;
        c3w4.A02 = list;
        c3w4.A03 = list2;
        c3w4.A04 = list3;
        c3w4.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        executor.execute(c3w4);
    }
}
