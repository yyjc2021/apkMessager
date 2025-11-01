package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;

/* renamed from: X.HZb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36570HZb implements Runnable {
    public static final String __redex_internal_original_name = "AppCompatDelegateImpl$2";
    public final /* synthetic */ HZ0 A00;

    public RunnableC36570HZb(HZ0 hz0) {
        this.A00 = hz0;
    }

    @Override // java.lang.Runnable
    public void run() {
        HZ0 hz0 = this.A00;
        if ((hz0.A01 & 1) != 0) {
            hz0.A0W(0);
        }
        if ((hz0.A01 & 4096) != 0) {
            hz0.A0W(MinidumpReader.MODULE_FULL_SIZE);
        }
        hz0.A0Y = false;
        hz0.A01 = 0;
    }
}
