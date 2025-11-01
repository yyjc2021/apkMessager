package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9Y7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Y7 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9Y7[] A01;
    public static final C9Y7 A02;
    public static final C9Y7 A03;

    static {
        C9Y7 c9y7 = new C9Y7("GRID", 0);
        A03 = c9y7;
        C9Y7 c9y72 = new C9Y7("CAROUSEL", 1);
        A02 = c9y72;
        C9Y7[] c9y7Arr = {c9y7, c9y72};
        A01 = c9y7Arr;
        A00 = AbstractC269016z.A00(c9y7Arr);
    }

    public C9Y7(String str, int i) {
    }

    public static C9Y7 valueOf(String str) {
        return (C9Y7) Enum.valueOf(C9Y7.class, str);
    }

    public static C9Y7[] values() {
        return (C9Y7[]) A01.clone();
    }
}
