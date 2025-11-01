package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class LEA {
    public static final LEA[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ LEA[] A02;
    public static final LEA A03;
    public static final LEA A04;
    public final String value;

    static {
        LEA lea = new LEA("SAME_SIZE", 0, "same_size");
        A03 = lea;
        LEA lea2 = new LEA("TOP_ROUNDED", 1, "top_rounded");
        A04 = lea2;
        LEA[] leaArr = {lea, lea2};
        A02 = leaArr;
        C268916y c268916yA00 = AbstractC269016z.A00(leaArr);
        A01 = c268916yA00;
        A00 = (LEA[]) c268916yA00.toArray(new LEA[0]);
    }

    public LEA(String str, int i, String str2) {
        this.value = str2;
    }

    public static LEA valueOf(String str) {
        return (LEA) Enum.valueOf(LEA.class, str);
    }

    public static LEA[] values() {
        return (LEA[]) A02.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
