package p000X;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.26G, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C26G implements Executor {
    public static final /* synthetic */ C26G[] A00;
    public static final C26G A01;

    static {
        C26G c26g = new C26G();
        A01 = c26g;
        A00 = new C26G[]{c26g};
    }

    public static C26G valueOf(String str) {
        return (C26G) Enum.valueOf(C26G.class, str);
    }

    public static C26G[] values() {
        return (C26G[]) A00.clone();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            C18960nH.A0S(AnonymousClass000.A00(171), th, "Unhandled exception");
            throw th;
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        return "MoreFBExecutors.DirectExecutor";
    }
}
