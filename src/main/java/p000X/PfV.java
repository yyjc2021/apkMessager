package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PfV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PfV[] A01;
    public static final PfV A02;
    public static final PfV A03;
    public static final PfV A04;
    public static final PfV A05;
    public static final PfV A06;
    public final long ram;

    static {
        PfV pfV = new PfV(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, 0L);
        A06 = pfV;
        PfV pfV2 = new PfV("LOW", 1, 2000000000L);
        A04 = pfV2;
        PfV pfV3 = new PfV("MID", 2, 4000000000L);
        A05 = pfV3;
        PfV pfV4 = new PfV("HIGH", 3, 6000000000L);
        A03 = pfV4;
        PfV pfV5 = new PfV("FLAGSHIP", 4, pfV4.ram + 1);
        A02 = pfV5;
        PfV[] pfVArr = {pfV, pfV2, pfV3, pfV4, pfV5};
        A01 = pfVArr;
        A00 = AbstractC269016z.A00(pfVArr);
    }

    public PfV(String str, int i, long j) {
        this.ram = j;
    }

    public static PfV valueOf(String str) {
        return (PfV) Enum.valueOf(PfV.class, str);
    }

    public static PfV[] values() {
        return (PfV[]) A01.clone();
    }
}
