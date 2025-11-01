package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8EX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8EX {
    public static final C8EX[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ C8EX[] A02;
    public static final C8EX A03;
    public static final C8EX A04;
    public final int value;

    static {
        C8EX c8ex = new C8EX("PROD", 0, 0);
        A03 = c8ex;
        C8EX c8ex2 = new C8EX("PROD_AND_DEV", 1, 1);
        A04 = c8ex2;
        C8EX[] c8exArr = {c8ex, c8ex2, new C8EX("PROD_DEV_AND_AWAITING_DELETION", 2, 2)};
        A02 = c8exArr;
        A01 = AbstractC269016z.A00(c8exArr);
        A00 = values();
    }

    public C8EX(String str, int i, int i2) {
        this.value = i2;
    }

    public static C8EX valueOf(String str) {
        return (C8EX) Enum.valueOf(C8EX.class, str);
    }

    public static C8EX[] values() {
        return (C8EX[]) A02.clone();
    }
}
