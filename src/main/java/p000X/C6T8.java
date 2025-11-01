package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6T8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6T8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C6T8[] A01;
    public static final C6T8 A02;
    public static final C6T8 A03;

    static {
        C6T8 c6t8 = new C6T8("PINNED_MESSAGES", 0);
        A03 = c6t8;
        C6T8 c6t82 = new C6T8("DEFAULT", 1);
        A02 = c6t82;
        C6T8[] c6t8Arr = {c6t8, c6t82};
        A01 = c6t8Arr;
        A00 = AbstractC269016z.A00(c6t8Arr);
    }

    public C6T8(String str, int i) {
    }

    public static C6T8 valueOf(String str) {
        return (C6T8) Enum.valueOf(C6T8.class, str);
    }

    public static C6T8[] values() {
        return (C6T8[]) A01.clone();
    }
}
