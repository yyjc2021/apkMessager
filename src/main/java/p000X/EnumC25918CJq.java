package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* renamed from: X.CJq */
/* loaded from: classes6.dex */
public final class EnumC25918CJq extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25918CJq[] A01;
    public static final EnumC25918CJq A02;
    public static final EnumC25918CJq A03;
    public static final EnumC25918CJq A04;
    public static final EnumC25918CJq A05;

    static {
        EnumC25918CJq enumC25918CJq = new EnumC25918CJq(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A05 = enumC25918CJq;
        EnumC25918CJq enumC25918CJq2 = new EnumC25918CJq("OUTGOING_REQUEST", 1);
        A03 = enumC25918CJq2;
        EnumC25918CJq enumC25918CJq3 = new EnumC25918CJq("CAN_REQUEST", 2);
        A02 = enumC25918CJq3;
        EnumC25918CJq enumC25918CJq4 = new EnumC25918CJq("REMOVED", 3);
        A04 = enumC25918CJq4;
        EnumC25918CJq[] enumC25918CJqArr = {enumC25918CJq, enumC25918CJq2, enumC25918CJq3, enumC25918CJq4};
        A01 = enumC25918CJqArr;
        A00 = AbstractC269016z.A00(enumC25918CJqArr);
    }

    public EnumC25918CJq(String str, int i) {
        super(str, i);
    }

    public static EnumC25918CJq valueOf(String str) {
        return (EnumC25918CJq) Enum.valueOf(EnumC25918CJq.class, str);
    }

    public static EnumC25918CJq[] values() {
        return (EnumC25918CJq[]) A01.clone();
    }
}
