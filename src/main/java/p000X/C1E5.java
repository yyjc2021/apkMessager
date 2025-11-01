package p000X;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1E5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1E5 implements Executor {
    public static final /* synthetic */ C1E5[] A00;
    public static final C1E5 A01;

    static {
        C1E5 c1e5 = new C1E5();
        A01 = c1e5;
        A00 = new C1E5[]{c1e5};
    }

    public static C1E5 valueOf(String name) {
        return (C1E5) Enum.valueOf(C1E5.class, name);
    }

    public static C1E5[] values() {
        return (C1E5[]) A00.clone();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        command.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
