package p000X;

import java.util.concurrent.ThreadFactory;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RYI implements ThreadFactory {
    public int A00;
    public String A01;

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.A01;
        int i = this.A00;
        C55187Rc9 c55187Rc9 = new C55187Rc9(runnable, str);
        c55187Rc9.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55187Rc9;
    }
}
