package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* renamed from: X.CJp */
/* loaded from: classes6.dex */
public final class EnumC25917CJp extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25917CJp[] A01;
    public static final EnumC25917CJp A02;
    public static final EnumC25917CJp A03;
    public static final EnumC25917CJp A04;
    public static final EnumC25917CJp A05;

    static {
        EnumC25917CJp enumC25917CJp = new EnumC25917CJp(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A05 = enumC25917CJp;
        EnumC25917CJp enumC25917CJp2 = new EnumC25917CJp("INCOMING_REQUEST", 1);
        A04 = enumC25917CJp2;
        EnumC25917CJp enumC25917CJp3 = new EnumC25917CJp("ACCEPTED", 2);
        A02 = enumC25917CJp3;
        EnumC25917CJp enumC25917CJp4 = new EnumC25917CJp("DELETED", 3);
        A03 = enumC25917CJp4;
        EnumC25917CJp[] enumC25917CJpArr = {enumC25917CJp, enumC25917CJp2, enumC25917CJp3, enumC25917CJp4};
        A01 = enumC25917CJpArr;
        A00 = AbstractC269016z.A00(enumC25917CJpArr);
    }

    public EnumC25917CJp(String str, int i) {
        super(str, i);
    }

    public static EnumC25917CJp valueOf(String str) {
        return (EnumC25917CJp) Enum.valueOf(EnumC25917CJp.class, str);
    }

    public static EnumC25917CJp[] values() {
        return (EnumC25917CJp[]) A01.clone();
    }
}
