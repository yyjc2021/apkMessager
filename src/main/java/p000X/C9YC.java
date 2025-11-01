package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YC[] A01;
    public static final C9YC A02;
    public static final C9YC A03;
    public static final C9YC A04;

    static {
        C9YC c9yc = new C9YC("Variant1UserConsented", 0);
        A02 = c9yc;
        C9YC c9yc2 = new C9YC("Variant2PinHardBlockReleasedImpressionLimitReached", 1);
        A03 = c9yc2;
        C9YC c9yc3 = new C9YC("Variant2PinHardBlockReleasedTimeWindowExceeded", 2);
        A04 = c9yc3;
        C9YC[] c9ycArr = {c9yc, c9yc2, c9yc3};
        A01 = c9ycArr;
        A00 = AbstractC269016z.A00(c9ycArr);
    }

    public C9YC(String str, int i) {
    }

    public static C9YC valueOf(String str) {
        return (C9YC) Enum.valueOf(C9YC.class, str);
    }

    public static C9YC[] values() {
        return (C9YC[]) A01.clone();
    }
}
