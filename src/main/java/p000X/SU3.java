package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SU3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SU3[] A01;
    public static final SU3 A02;
    public static final SU3 A03;

    static {
        SU3 su3 = new SU3("REGULAR", 0);
        A03 = su3;
        SU3 su32 = new SU3("LARGE", 1);
        A02 = su32;
        SU3[] su3Arr = {su3, su32};
        A01 = su3Arr;
        A00 = AbstractC269016z.A00(su3Arr);
    }

    public SU3(String str, int i) {
    }

    public static SU3 valueOf(String str) {
        return (SU3) Enum.valueOf(SU3.class, str);
    }

    public static SU3[] values() {
        return (SU3[]) A01.clone();
    }
}
