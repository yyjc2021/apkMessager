package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.7p8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7p8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C7p8[] A01;
    public static final C7p8 A02;
    public static final C7p8 A03;
    public static final C7p8 A04;

    static {
        C7p8 c7p8 = new C7p8("UNINITIALIZED", 0);
        A04 = c7p8;
        C7p8 c7p82 = new C7p8("ENABLED", 1);
        A03 = c7p82;
        C7p8 c7p83 = new C7p8("DISABLED", 2);
        A02 = c7p83;
        C7p8[] c7p8Arr = {c7p8, c7p82, c7p83};
        A01 = c7p8Arr;
        A00 = AbstractC269016z.A00(c7p8Arr);
    }

    public C7p8(String str, int i) {
    }

    public static C7p8 valueOf(String str) {
        return (C7p8) Enum.valueOf(C7p8.class, str);
    }

    public static C7p8[] values() {
        return (C7p8[]) A01.clone();
    }
}
