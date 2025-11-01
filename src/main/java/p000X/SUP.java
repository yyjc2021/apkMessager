package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SUP {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SUP[] A01;
    public static final SUP A02;
    public static final SUP A03;
    public static final SUP A04;
    public static final SUP A05;
    public static final SUP A06;
    public static final SUP A07;

    static {
        SUP sup = new SUP("START_RECORDING", 0);
        A06 = sup;
        SUP sup2 = new SUP("RESUME_RECORDING", 1);
        A04 = sup2;
        SUP sup3 = new SUP("STOP_RECORDING", 2);
        A07 = sup3;
        SUP sup4 = new SUP("FINISH_RECORDING", 3);
        A03 = sup4;
        SUP sup5 = new SUP("CANCEL_RECORDING", 4);
        A02 = sup5;
        SUP sup6 = new SUP("SEND_RECORDING", 5);
        A05 = sup6;
        SUP[] supArr = {sup, sup2, sup3, sup4, sup5, sup6};
        A01 = supArr;
        A00 = AbstractC269016z.A00(supArr);
    }

    public SUP(String str, int i) {
    }

    public static SUP valueOf(String str) {
        return (SUP) Enum.valueOf(SUP.class, str);
    }

    public static SUP[] values() {
        return (SUP[]) A01.clone();
    }
}
