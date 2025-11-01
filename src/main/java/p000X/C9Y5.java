package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9Y5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Y5 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9Y5[] A01;
    public static final C9Y5 A02;
    public static final C9Y5 A03;

    static {
        C9Y5 c9y5 = new C9Y5("REGULAR", 0);
        A02 = c9y5;
        C9Y5 c9y52 = new C9Y5("SMALL", 1);
        A03 = c9y52;
        C9Y5[] c9y5Arr = {c9y5, c9y52, new C9Y5("EXTRA_SMALL", 2)};
        A01 = c9y5Arr;
        A00 = AbstractC269016z.A00(c9y5Arr);
    }

    public C9Y5(String str, int i) {
    }

    public static C9Y5 valueOf(String str) {
        return (C9Y5) Enum.valueOf(C9Y5.class, str);
    }

    public static C9Y5[] values() {
        return (C9Y5[]) A01.clone();
    }
}
