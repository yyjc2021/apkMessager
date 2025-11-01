package p000X;

import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public final class SYZ extends Enum implements Executor {
    public static final /* synthetic */ SYZ[] A00;
    public static final SYZ A01;

    static {
        SYZ syz = new SYZ();
        A01 = syz;
        A00 = new SYZ[]{syz};
    }

    public SYZ() {
        super("INSTANCE", 0);
    }

    public static SYZ[] values() {
        return (SYZ[]) A00.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        TM7.A00().A00.post(runnable);
    }
}
