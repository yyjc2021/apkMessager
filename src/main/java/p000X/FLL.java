package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLL {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLL[] A01;
    public static final FLL A02;
    public static final FLL A03;
    public static final FLL A04;
    public final String string;

    static {
        FLL fll = new FLL("XMA", 0, "xma");
        A04 = fll;
        FLL fll2 = new FLL("PROFILE", 1, "profile");
        A02 = fll2;
        FLL fll3 = new FLL(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 2, XplatRemoteAsset.UNKNOWN);
        A03 = fll3;
        FLL[] fllArr = {fll, fll2, fll3, new FLL("BOTTOM_SHEET", 3, "bottom_sheet")};
        A01 = fllArr;
        A00 = AbstractC269016z.A00(fllArr);
    }

    public FLL(String str, int i, String str2) {
        this.string = str2;
    }

    public static FLL valueOf(String str) {
        return (FLL) Enum.valueOf(FLL.class, str);
    }

    public static FLL[] values() {
        return (FLL[]) A01.clone();
    }
}
