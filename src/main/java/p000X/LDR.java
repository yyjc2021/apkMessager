package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class LDR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ LDR[] A01;
    public static final LDR A02;
    public static final LDR A03;
    public static final LDR A04;

    static {
        LDR ldr = new LDR("ENTER", 0);
        A02 = ldr;
        LDR ldr2 = new LDR("EXIT_FORWARD", 1);
        A04 = ldr2;
        LDR ldr3 = new LDR("EXIT_BACKWARD", 2);
        A03 = ldr3;
        LDR[] ldrArr = {ldr, ldr2, ldr3};
        A01 = ldrArr;
        A00 = AbstractC269016z.A00(ldrArr);
    }

    public LDR(String str, int i) {
    }

    public static LDR valueOf(String str) {
        return (LDR) Enum.valueOf(LDR.class, str);
    }

    public static LDR[] values() {
        return (LDR[]) A01.clone();
    }
}
