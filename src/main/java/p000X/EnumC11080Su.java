package p000X;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.0Su, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC11080Su implements Executor {
    public static final /* synthetic */ EnumC11080Su[] A00;
    public static final EnumC11080Su A01;

    static {
        EnumC11080Su enumC11080Su = new EnumC11080Su();
        A01 = enumC11080Su;
        A00 = new EnumC11080Su[]{enumC11080Su};
    }

    public static EnumC11080Su valueOf(String str) {
        return (EnumC11080Su) Enum.valueOf(EnumC11080Su.class, str);
    }

    public static EnumC11080Su[] values() {
        return (EnumC11080Su[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "DirectExecutor";
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
