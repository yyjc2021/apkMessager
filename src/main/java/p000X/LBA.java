package p000X;

import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class LBA implements Executor {

    /* renamed from: $t */
    public final int f2683$t;

    public LBA(int i) {
        this.f2683$t = i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f2683$t) {
            case 0:
            case 2:
            case 3:
                runnable.run();
                break;
            case 1:
                AnonymousClass001.A09().post(runnable);
                break;
        }
    }
}
