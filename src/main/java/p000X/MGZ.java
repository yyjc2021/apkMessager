package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGZ[] A01;
    public static final MGZ A02;
    public static final MGZ A03;
    public static final MGZ A04;
    public static final MGZ A05;
    public static final MGZ A06;
    public static final MGZ A07;

    static {
        MGZ mgz = new MGZ("FILE_VALID", 0);
        A07 = mgz;
        MGZ mgz2 = new MGZ("FILE_MISSING", 1);
        A03 = mgz2;
        MGZ mgz3 = new MGZ("FILE_EMPTY", 2);
        A02 = mgz3;
        MGZ mgz4 = new MGZ("FILE_TOO_BIG", 3);
        A06 = mgz4;
        MGZ mgz5 = new MGZ("FILE_NOT_GENERATED", 4);
        A04 = mgz5;
        MGZ mgz6 = new MGZ("FILE_SKIPPED", 5);
        A05 = mgz6;
        MGZ[] mgzArr = {mgz, mgz2, mgz3, mgz4, mgz5, mgz6, new MGZ("FILE_FAILED", 6)};
        A01 = mgzArr;
        A00 = AbstractC269016z.A00(mgzArr);
    }

    public MGZ(String str, int i) {
    }

    public static MGZ valueOf(String str) {
        return (MGZ) Enum.valueOf(MGZ.class, str);
    }

    public static MGZ[] values() {
        return (MGZ[]) A01.clone();
    }
}
