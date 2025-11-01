package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1OG */
/* loaded from: classes2.dex */
public final class C1OG {
    public final C0Js A01 = (C0Js) C272118f.A01(65750);
    public final C0SJ A00 = new C0SJ(0);

    public static void A00(C1OG c1og) {
        long jNow = c1og.A01.now();
        C0SJ c0sj = c1og.A00;
        int size = c0sj.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            Number number = (Number) c0sj.A06(size);
            if (number != null && jNow - number.longValue() > 6000) {
                c0sj.A05(size);
            }
        }
    }

    @NeverInline
    public void A01(ThreadKey threadKey) {
        A00(this);
        if (threadKey != null) {
            this.A00.put(threadKey, Long.valueOf(this.A01.now()));
        }
    }
}
