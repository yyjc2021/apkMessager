package p000X;

import com.google.common.collect.ImmutableMap;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLS {
    public static final ImmutableMap A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ FLS[] A02;
    public static final FLS A03;
    public static final FLS A04;
    public static final FLS A05;
    public final String DBSerialValue;

    static {
        FLS fls = new FLS("SHARE", 0, "share");
        A05 = fls;
        FLS fls2 = new FLS("PAYMENT", 1, "payment");
        A04 = fls2;
        FLS fls3 = new FLS("ACT_SHARE", 2, "act_share");
        A03 = fls3;
        FLS[] flsArr = {fls, fls2, fls3};
        A02 = flsArr;
        C268916y<FLS> c268916yA00 = AbstractC269016z.A00(flsArr);
        A01 = c268916yA00;
        ImmutableMap.Builder builderA15 = ECF.A15();
        for (FLS fls4 : c268916yA00) {
            builderA15.put(fls4.DBSerialValue, fls4);
        }
        A00 = builderA15.build();
    }

    public FLS(String str, int i, String str2) {
        this.DBSerialValue = str2;
    }

    public static FLS valueOf(String str) {
        return (FLS) Enum.valueOf(FLS.class, str);
    }

    public static FLS[] values() {
        return (FLS[]) A02.clone();
    }
}
