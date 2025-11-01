package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iun, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39780Iun {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39780Iun[] A01;
    public static final EnumC39780Iun A02;
    public static final EnumC39780Iun A03;
    public static final EnumC39780Iun A04;

    static {
        EnumC39780Iun enumC39780Iun = new EnumC39780Iun("ImageOnly", 0);
        A03 = enumC39780Iun;
        EnumC39780Iun enumC39780Iun2 = new EnumC39780Iun("VideoOnly", 1);
        A04 = enumC39780Iun2;
        EnumC39780Iun enumC39780Iun3 = new EnumC39780Iun("ImageAndVideo", 2);
        A02 = enumC39780Iun3;
        EnumC39780Iun[] enumC39780IunArr = {enumC39780Iun, enumC39780Iun2, enumC39780Iun3};
        A01 = enumC39780IunArr;
        A00 = AbstractC269016z.A00(enumC39780IunArr);
    }

    public EnumC39780Iun(String str, int i) {
    }

    public static EnumC39780Iun valueOf(String str) {
        return (EnumC39780Iun) Enum.valueOf(EnumC39780Iun.class, str);
    }

    public static EnumC39780Iun[] values() {
        return (EnumC39780Iun[]) A01.clone();
    }
}
