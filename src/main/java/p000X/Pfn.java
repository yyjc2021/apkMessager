package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pfn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pfn[] A01;
    public static final Pfn A02;
    public static final Pfn A03;
    public static final Pfn A04;
    public static final Pfn A05;
    public static final Pfn A06;
    public static final Pfn A07;
    public static final Pfn A08;
    public static final Pfn A09;
    public static final Pfn A0A;
    public static final Pfn A0B;
    public static final Pfn A0C;
    public static final Pfn A0D;
    public final long ram;

    static {
        Pfn pfn = new Pfn(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, 0L);
        A0B = pfn;
        Pfn pfn2 = new Pfn("ZERO_TO_0_75", 1, 750000000L);
        A0D = pfn2;
        Pfn pfn3 = new Pfn("ZERO_75_TO_1", 2, 1000000000L);
        A0C = pfn3;
        Pfn pfn4 = new Pfn("ONE_TO_1_5", 3, 1500000000L);
        A05 = pfn4;
        Pfn pfn5 = new Pfn("ONE_5_TO_2", 4, 2000000000L);
        A04 = pfn5;
        Pfn pfn6 = new Pfn("TWO_TO_3", 5, 3000000000L);
        A0A = pfn6;
        Pfn pfn7 = new Pfn("THREE_TO_4", 6, 4000000000L);
        A08 = pfn7;
        Pfn pfn8 = new Pfn("FOUR_TO_6", 7, 6000000000L);
        A03 = pfn8;
        Pfn pfn9 = new Pfn("SIX_TO_8", 8, 8000000000L);
        A07 = pfn9;
        Pfn pfn10 = new Pfn("EIGHT_TO_12", 9, 12000000000L);
        A02 = pfn10;
        Pfn pfn11 = new Pfn("TWELVE_TO_16", 10, 16000000000L);
        A09 = pfn11;
        Pfn pfn12 = new Pfn("SIXTEEN_PLUS", 11, pfn11.ram + 1);
        A06 = pfn12;
        Pfn[] pfnArr = {pfn, pfn2, pfn3, pfn4, pfn5, pfn6, pfn7, pfn8, pfn9, pfn10, pfn11, pfn12};
        A01 = pfnArr;
        A00 = AbstractC269016z.A00(pfnArr);
    }

    public Pfn(String str, int i, long j) {
        this.ram = j;
    }

    public static Pfn valueOf(String str) {
        return (Pfn) Enum.valueOf(Pfn.class, str);
    }

    public static Pfn[] values() {
        return (Pfn[]) A01.clone();
    }
}
