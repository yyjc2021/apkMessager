package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class LEF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ LEF[] A01;
    public static final LEF A02;
    public static final LEF A03;
    public static final LEF A04;

    static {
        LEF lef = new LEF("PARALLEL_FETCH", 0);
        A03 = lef;
        LEF lef2 = new LEF("PREFETCH", 1);
        A04 = lef2;
        LEF lef3 = new LEF("FETCH", 2);
        A02 = lef3;
        LEF[] lefArr = {lef, lef2, lef3};
        A01 = lefArr;
        A00 = AbstractC269016z.A00(lefArr);
    }

    public LEF(String str, int i) {
    }

    @NeverInline
    public static LEF valueOf(String str) {
        return (LEF) Enum.valueOf(LEF.class, str);
    }

    public static LEF[] values() {
        return (LEF[]) A01.clone();
    }
}
