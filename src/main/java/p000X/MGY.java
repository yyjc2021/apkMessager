package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGY[] A01;
    public static final MGY A02;
    public static final MGY A03;
    public static final MGY A04;
    public static final MGY A05;
    public static final MGY A06;
    public static final MGY A07;

    static {
        MGY mgy = new MGY(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A07 = mgy;
        MGY mgy2 = new MGY("FAILING", 1);
        A03 = mgy2;
        MGY mgy3 = new MGY("POOR", 2);
        A06 = mgy3;
        MGY mgy4 = new MGY("MODERATE", 3);
        A05 = mgy4;
        MGY mgy5 = new MGY("GOOD", 4);
        A04 = mgy5;
        MGY mgy6 = new MGY("EXCELLENT", 5);
        A02 = mgy6;
        MGY[] mgyArr = {mgy, mgy2, mgy3, mgy4, mgy5, mgy6};
        A01 = mgyArr;
        A00 = AbstractC269016z.A00(mgyArr);
    }

    public MGY(String str, int i) {
    }

    public static MGY valueOf(String str) {
        return (MGY) Enum.valueOf(MGY.class, str);
    }

    public static MGY[] values() {
        return (MGY[]) A01.clone();
    }
}
