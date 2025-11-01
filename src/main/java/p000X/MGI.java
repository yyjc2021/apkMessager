package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* loaded from: classes9.dex */
public final class MGI extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGI[] A01;
    public static final MGI A02;
    public static final MGI A03;
    public static final MGI A04;
    public static final MGI A05;

    static {
        MGI mgi = new MGI("STICKER", 0);
        A03 = mgi;
        MGI mgi2 = new MGI("TEXT", 1);
        A04 = mgi2;
        MGI mgi3 = new MGI("DOODLE", 2);
        A02 = mgi3;
        MGI mgi4 = new MGI(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 3);
        A05 = mgi4;
        MGI[] mgiArr = {mgi, mgi2, mgi3, mgi4};
        A01 = mgiArr;
        A00 = AbstractC269016z.A00(mgiArr);
    }

    public MGI(String str, int i) {
        super(str, i);
    }

    public static MGI valueOf(String str) {
        return (MGI) Enum.valueOf(MGI.class, str);
    }

    public static MGI[] values() {
        return (MGI[]) A01.clone();
    }
}
