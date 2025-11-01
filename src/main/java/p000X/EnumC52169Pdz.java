package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.Pdz */
/* loaded from: classes10.dex */
public final class EnumC52169Pdz extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52169Pdz[] A01;
    public static final EnumC52169Pdz A02;
    public static final EnumC52169Pdz A03;
    public static final EnumC52169Pdz A04;

    static {
        EnumC52169Pdz enumC52169Pdz = new EnumC52169Pdz("NONE", 0);
        A04 = enumC52169Pdz;
        EnumC52169Pdz enumC52169Pdz2 = new EnumC52169Pdz("FIT", 1);
        A03 = enumC52169Pdz2;
        EnumC52169Pdz enumC52169Pdz3 = new EnumC52169Pdz("CROP", 2);
        A02 = enumC52169Pdz3;
        EnumC52169Pdz[] enumC52169PdzArr = {enumC52169Pdz, enumC52169Pdz2, enumC52169Pdz3};
        A01 = enumC52169PdzArr;
        A00 = AbstractC269016z.A00(enumC52169PdzArr);
    }

    public EnumC52169Pdz(String str, int i) {
        super(str, i);
    }

    public static EnumC52169Pdz valueOf(String str) {
        return (EnumC52169Pdz) Enum.valueOf(EnumC52169Pdz.class, str);
    }

    public static EnumC52169Pdz[] values() {
        return (EnumC52169Pdz[]) A01.clone();
    }
}
