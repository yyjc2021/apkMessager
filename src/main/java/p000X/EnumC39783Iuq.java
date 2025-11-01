package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* renamed from: X.Iuq */
/* loaded from: classes8.dex */
public final class EnumC39783Iuq extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39783Iuq[] A01;
    public static final EnumC39783Iuq A02;
    public static final EnumC39783Iuq A03;
    public static final EnumC39783Iuq A04;

    static {
        EnumC39783Iuq enumC39783Iuq = new EnumC39783Iuq(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A04 = enumC39783Iuq;
        EnumC39783Iuq enumC39783Iuq2 = new EnumC39783Iuq("CREATED", 1);
        A02 = enumC39783Iuq2;
        EnumC39783Iuq enumC39783Iuq3 = new EnumC39783Iuq("NOT_CREATED", 2);
        A03 = enumC39783Iuq3;
        EnumC39783Iuq[] enumC39783IuqArr = {enumC39783Iuq, enumC39783Iuq2, enumC39783Iuq3};
        A01 = enumC39783IuqArr;
        A00 = AbstractC269016z.A00(enumC39783IuqArr);
    }

    public EnumC39783Iuq(String str, int i) {
        super(str, i);
    }

    public static EnumC39783Iuq valueOf(String str) {
        return (EnumC39783Iuq) Enum.valueOf(EnumC39783Iuq.class, str);
    }

    public static EnumC39783Iuq[] values() {
        return (EnumC39783Iuq[]) A01.clone();
    }
}
