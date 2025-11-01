package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* renamed from: X.9Zg */
/* loaded from: classes5.dex */
public final class EnumC198499Zg extends Enum implements InterfaceC50449OTe {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC198499Zg[] A01;
    public static final EnumC198499Zg A02;
    public static final EnumC198499Zg A03;
    public static final EnumC198499Zg A04;
    public static final EnumC198499Zg A05;

    static {
        EnumC198499Zg enumC198499Zg = new EnumC198499Zg("IN_APP_URL", 0);
        A03 = enumC198499Zg;
        EnumC198499Zg enumC198499Zg2 = new EnumC198499Zg("JSON_CHECKOUT", 1);
        A04 = enumC198499Zg2;
        EnumC198499Zg enumC198499Zg3 = new EnumC198499Zg("INFORMATIONAL_MESSAGE_BOTTOM_SHEET", 2);
        A02 = enumC198499Zg3;
        EnumC198499Zg enumC198499Zg4 = new EnumC198499Zg(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 3);
        A05 = enumC198499Zg4;
        EnumC198499Zg[] enumC198499ZgArr = {enumC198499Zg, enumC198499Zg2, enumC198499Zg3, enumC198499Zg4};
        A01 = enumC198499ZgArr;
        A00 = AbstractC269016z.A00(enumC198499ZgArr);
    }

    public EnumC198499Zg(String str, int i) {
        super(str, i);
    }

    public static EnumC198499Zg valueOf(String str) {
        return (EnumC198499Zg) Enum.valueOf(EnumC198499Zg.class, str);
    }

    public static EnumC198499Zg[] values() {
        return (EnumC198499Zg[]) A01.clone();
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return AbstractC76803hP.A0I(name());
    }

    @Override // java.lang.Enum
    public String toString() {
        return name();
    }
}
