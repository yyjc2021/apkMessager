package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9Y9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Y9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9Y9[] A01;
    public static final C9Y9 A02;
    public static final C9Y9 A03;
    public static final C9Y9 A04;

    static {
        C9Y9 c9y9 = new C9Y9("EFFECTS", 0);
        A02 = c9y9;
        C9Y9 c9y92 = new C9Y9("FILTERS", 1);
        A03 = c9y92;
        C9Y9 c9y93 = new C9Y9("TOUCH_UP", 2);
        A04 = c9y93;
        C9Y9[] c9y9Arr = {c9y9, c9y92, c9y93};
        A01 = c9y9Arr;
        A00 = AbstractC269016z.A00(c9y9Arr);
    }

    public C9Y9(String str, int i) {
    }

    public static C9Y9 valueOf(String str) {
        return (C9Y9) Enum.valueOf(C9Y9.class, str);
    }

    public static C9Y9[] values() {
        return (C9Y9[]) A01.clone();
    }
}
