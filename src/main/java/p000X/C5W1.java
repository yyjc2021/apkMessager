package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5W1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5W1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C5W1[] A01;
    public static final C5W1 A02;
    public static final C5W1 A03;
    public static final C5W1 A04;
    public static final C5W1 A05;

    static {
        C5W1 c5w1 = new C5W1("RECEIVED", 0);
        A05 = c5w1;
        C5W1 c5w12 = new C5W1("PRE_PROCESSED", 1);
        A04 = c5w12;
        C5W1 c5w13 = new C5W1("POST_PROCESSED", 2);
        A02 = c5w13;
        C5W1 c5w14 = new C5W1("POST_PROCESSED_UNCHANGED", 3);
        A03 = c5w14;
        C5W1[] c5w1Arr = {c5w1, c5w12, c5w13, c5w14};
        A01 = c5w1Arr;
        A00 = AbstractC269016z.A00(c5w1Arr);
    }

    public C5W1(String str, int i) {
    }

    public static C5W1 valueOf(String str) {
        return (C5W1) Enum.valueOf(C5W1.class, str);
    }

    public static C5W1[] values() {
        return (C5W1[]) A01.clone();
    }
}
