package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RNU implements Runnable {
    public static final String __redex_internal_original_name = "ServiceListenerWrapper$flushRunnable$1";
    public final /* synthetic */ C7Z1 A00;

    public RNU(C7Z1 c7z1) {
        this.A00 = c7z1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        P5H p5h;
        try {
            C7Z1 c7z1 = this.A00;
            List list = c7z1.A04;
            if (!list.isEmpty()) {
                synchronized (list) {
                    p5h = new P5H(EnumC132206Jy.A05);
                    p5h.mCacheInstrumentationEvents = AnonymousClass001.A0v(list);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    list.clear();
                }
                c7z1.A02.A00(p5h);
            }
            C7Z1.A00(c7z1);
        } catch (Throwable th) {
            C7Z1.A00(this.A00);
            throw th;
        }
    }
}
