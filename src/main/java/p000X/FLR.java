package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLR[] A01;
    public static final FLR A02;
    public static final FLR A03;
    public static final FLR A04;
    public static final FLR A05;
    public final String type;

    static {
        FLR flr = new FLR("PROACTIVE_WARNING", 0, "RapidReportingMessengerProactiveWarningInterstitialUnit");
        A04 = flr;
        FLR flr2 = new FLR("REDUCED_REVIEW_CAPACITY", 1, "RapidReportingMessengerReducedReviewCapacityInterstitialUnit");
        A05 = flr2;
        FLR flr3 = new FLR("MESSAGE", 2, "RapidReportingMessageUnit");
        A03 = flr3;
        FLR flr4 = new FLR("FRX_ACTION", 3, "FRXSRActionsUnit");
        A02 = flr4;
        FLR[] flrArr = {flr, flr2, flr3, flr4, new FLR("FREE_TEXT", 4, "RapidReportingFreeTextUnit")};
        A01 = flrArr;
        A00 = AbstractC269016z.A00(flrArr);
    }

    public FLR(String str, int i, String str2) {
        this.type = str2;
    }

    public static FLR valueOf(String str) {
        return (FLR) Enum.valueOf(FLR.class, str);
    }

    public static FLR[] values() {
        return (FLR[]) A01.clone();
    }
}
