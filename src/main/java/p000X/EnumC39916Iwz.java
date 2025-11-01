package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39916Iwz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39916Iwz[] A01;
    public static final EnumC39916Iwz A02;
    public static final EnumC39916Iwz A03;
    public static final EnumC39916Iwz A04;
    public EnumC39945IxS active;
    public EnumC39945IxS inactive;

    static {
        EnumC39945IxS enumC39945IxS = EnumC39945IxS.A02;
        EnumC39945IxS enumC39945IxS2 = EnumC39945IxS.A06;
        EnumC39916Iwz enumC39916Iwz = new EnumC39916Iwz(enumC39945IxS, enumC39945IxS2, "PRIMARY", 0);
        A02 = enumC39916Iwz;
        EnumC39916Iwz enumC39916Iwz2 = new EnumC39916Iwz(EnumC39945IxS.A03, enumC39945IxS2, "PRIMARY_DEEMPHASIZED", 1);
        A03 = enumC39916Iwz2;
        EnumC39916Iwz enumC39916Iwz3 = new EnumC39916Iwz(EnumC39945IxS.A05, EnumC39945IxS.A08, "PRIMARY_ON_MEDIA", 2);
        A04 = enumC39916Iwz3;
        EnumC39916Iwz[] enumC39916IwzArr = {enumC39916Iwz, enumC39916Iwz2, enumC39916Iwz3, new EnumC39916Iwz(EnumC39945IxS.A04, EnumC39945IxS.A07, "PRIMARY_ON_COLOR", 3)};
        A01 = enumC39916IwzArr;
        A00 = AbstractC269016z.A00(enumC39916IwzArr);
    }

    public EnumC39916Iwz(EnumC39945IxS enumC39945IxS, EnumC39945IxS enumC39945IxS2, String str, int i) {
        this.active = enumC39945IxS;
        this.inactive = enumC39945IxS2;
    }

    public static EnumC39916Iwz valueOf(String str) {
        return (EnumC39916Iwz) Enum.valueOf(EnumC39916Iwz.class, str);
    }

    public static EnumC39916Iwz[] values() {
        return (EnumC39916Iwz[]) A01.clone();
    }
}
