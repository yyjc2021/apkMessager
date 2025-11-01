package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SU9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SU9[] A01;
    public static final SU9 A02;
    public static final SU9 A03;

    static {
        SU9 su9 = new SU9("CLOCKWISE", 0);
        A02 = su9;
        SU9 su92 = new SU9("COUNTER_CLOCKWISE", 1);
        A03 = su92;
        SU9[] su9Arr = {su9, su92};
        A01 = su9Arr;
        A00 = AbstractC269016z.A00(su9Arr);
    }

    public SU9(String str, int i) {
    }

    public static SU9 valueOf(String str) {
        return (SU9) Enum.valueOf(SU9.class, str);
    }

    public static SU9[] values() {
        return (SU9[]) A01.clone();
    }
}
