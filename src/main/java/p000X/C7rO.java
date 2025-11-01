package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.7rO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7rO implements AnonymousClass088 {
    public static final /* synthetic */ C7rO[] A00;
    public static final C7rO A01;
    public final String mValue = "thread_open";

    static {
        C7rO c7rO = new C7rO();
        A01 = c7rO;
        A00 = new C7rO[]{c7rO};
    }

    public static C7rO valueOf(String str) {
        return (C7rO) Enum.valueOf(C7rO.class, str);
    }

    public static C7rO[] values() {
        return (C7rO[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
