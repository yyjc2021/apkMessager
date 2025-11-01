package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* renamed from: X.Iuv */
/* loaded from: classes8.dex */
public final class EnumC39788Iuv extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39788Iuv[] A01;
    public static final EnumC39788Iuv A02;
    public static final EnumC39788Iuv A03;
    public static final EnumC39788Iuv A04;

    static {
        EnumC39788Iuv enumC39788Iuv = new EnumC39788Iuv(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A03 = enumC39788Iuv;
        EnumC39788Iuv enumC39788Iuv2 = new EnumC39788Iuv("GLASSES", 1);
        A02 = enumC39788Iuv2;
        EnumC39788Iuv enumC39788Iuv3 = new EnumC39788Iuv("WRIST", 2);
        A04 = enumC39788Iuv3;
        EnumC39788Iuv[] enumC39788IuvArr = {enumC39788Iuv, enumC39788Iuv2, enumC39788Iuv3};
        A01 = enumC39788IuvArr;
        A00 = AbstractC269016z.A00(enumC39788IuvArr);
    }

    public EnumC39788Iuv(String str, int i) {
        super(str, i);
    }

    public static EnumC39788Iuv valueOf(String str) {
        return (EnumC39788Iuv) Enum.valueOf(EnumC39788Iuv.class, str);
    }

    public static EnumC39788Iuv[] values() {
        return (EnumC39788Iuv[]) A01.clone();
    }
}
