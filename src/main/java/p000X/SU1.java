package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SU1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SU1[] A01;
    public static final SU1 A02;
    public static final SU1 A03;

    static {
        SU1 su1 = new SU1("Regular", 0);
        A03 = su1;
        SU1 su12 = new SU1("Destructive", 1);
        A02 = su12;
        SU1[] su1Arr = {su1, su12};
        A01 = su1Arr;
        A00 = AbstractC269016z.A00(su1Arr);
    }

    public SU1(String str, int i) {
    }

    public static SU1 valueOf(String str) {
        return (SU1) Enum.valueOf(SU1.class, str);
    }

    public static SU1[] values() {
        return (SU1[]) A01.clone();
    }
}
