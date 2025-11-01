package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SUM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SUM[] A01;
    public static final SUM A02;
    public static final SUM A03;
    public static final SUM A04;
    public static final SUM A05;
    public static final SUM A06;
    public static final SUM A07;

    static {
        SUM sum = new SUM("ShutDown", 0);
        A06 = sum;
        SUM sum2 = new SUM("ShuttingDown", 1);
        A07 = sum2;
        SUM sum3 = new SUM("Inactive", 2);
        A03 = sum3;
        SUM sum4 = new SUM("InactivePendingWork", 3);
        A04 = sum4;
        SUM sum5 = new SUM("Idle", 4);
        A02 = sum5;
        SUM sum6 = new SUM("PendingWork", 5);
        A05 = sum6;
        SUM[] sumArr = {sum, sum2, sum3, sum4, sum5, sum6};
        A01 = sumArr;
        A00 = AbstractC269016z.A00(sumArr);
    }

    public SUM(String str, int i) {
    }

    public static SUM valueOf(String str) {
        return (SUM) Enum.valueOf(SUM.class, str);
    }

    public static SUM[] values() {
        return (SUM[]) A01.clone();
    }
}
