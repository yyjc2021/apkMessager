package p000X;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5KV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5KV implements Executor {
    public static final /* synthetic */ C5KV[] A00;
    public static final C5KV A01;

    static {
        C5KV c5kv = new C5KV();
        A01 = c5kv;
        A00 = new C5KV[]{c5kv};
    }

    public static C5KV valueOf(String str) {
        return (C5KV) Enum.valueOf(C5KV.class, str);
    }

    public static C5KV[] values() {
        return (C5KV[]) A00.clone();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        runnable.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return AnonymousClass000.A00(171);
    }
}
