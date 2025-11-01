package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLU[] A01;
    public static final FLU A02;
    public static final FLU A03;
    public static final FLU A04;
    public static final FLU A05;
    public static final FLU A06;
    public final String text;

    static {
        FLU flu = new FLU("SHOW_MUTE_DIALOG", 0, "MUTE");
        A06 = flu;
        FLU flu2 = new FLU("SHOW_GROUP_MEMBERS", 1, "SHOW_GROUP_MEMBERS");
        A05 = flu2;
        FLU flu3 = new FLU("LEAVE_AND_REPORT", 2, "LEAVE_AND_REPORT");
        A04 = flu3;
        FLU flu4 = new FLU("CHANGE_ADMIN", 3, "CHANGE_ADMIN");
        A02 = flu4;
        FLU flu5 = new FLU("CHOOSE_ADMIN_VIA_CONTEXTUAL_PROFILE", 4, "CHOOSE_ADMIN_VIA_CONTEXTUAL_PROFILE");
        A03 = flu5;
        FLU[] fluArr = {flu, flu2, flu3, flu4, flu5, new FLU(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 5, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)};
        A01 = fluArr;
        A00 = AbstractC269016z.A00(fluArr);
    }

    public FLU(String str, int i, String str2) {
        this.text = str2;
    }

    public static FLU valueOf(String str) {
        return (FLU) Enum.valueOf(FLU.class, str);
    }

    public static FLU[] values() {
        return (FLU[]) A01.clone();
    }
}
