package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGX[] A01;
    public static final MGX A02;
    public static final MGX A03;
    public static final MGX A04;
    public static final MGX A05;
    public static final MGX A06;
    public static final MGX A07;

    static {
        MGX mgx = new MGX("NOT_A_JSON_OBJECT", 0);
        A03 = mgx;
        MGX mgx2 = new MGX("NO_PRF_FIELD", 1);
        A04 = mgx2;
        MGX mgx3 = new MGX("PRF_NOT_ENABLED", 2);
        A05 = mgx3;
        MGX mgx4 = new MGX("FIRST_EVAL_MISSING", 3);
        A02 = mgx4;
        MGX mgx5 = new MGX("WRONG_ENCODING", 4);
        A06 = mgx5;
        MGX mgx6 = new MGX("WRONG_RESULT_LENGTH", 5);
        A07 = mgx6;
        MGX[] mgxArr = {mgx, mgx2, mgx3, mgx4, mgx5, mgx6};
        A01 = mgxArr;
        A00 = AbstractC269016z.A00(mgxArr);
    }

    public MGX(String str, int i) {
    }

    public static MGX valueOf(String str) {
        return (MGX) Enum.valueOf(MGX.class, str);
    }

    public static MGX[] values() {
        return (MGX[]) A01.clone();
    }
}
