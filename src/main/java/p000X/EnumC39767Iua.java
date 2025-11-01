package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.Iua */
/* loaded from: classes8.dex */
public final class EnumC39767Iua extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39767Iua[] A01;
    public static final EnumC39767Iua A02;
    public static final EnumC39767Iua A03;
    public static final EnumC39767Iua A04;

    static {
        EnumC39767Iua enumC39767Iua = new EnumC39767Iua("FULL_PICKER", 0);
        A03 = enumC39767Iua;
        EnumC39767Iua enumC39767Iua2 = new EnumC39767Iua("SINGLE_SECTION", 1);
        A04 = enumC39767Iua2;
        EnumC39767Iua enumC39767Iua3 = new EnumC39767Iua("FEATURED_SECTION", 2);
        A02 = enumC39767Iua3;
        EnumC39767Iua[] enumC39767IuaArr = {enumC39767Iua, enumC39767Iua2, enumC39767Iua3};
        A01 = enumC39767IuaArr;
        A00 = AbstractC269016z.A00(enumC39767IuaArr);
    }

    public EnumC39767Iua(String str, int i) {
        super(str, i);
    }

    public static EnumC39767Iua valueOf(String str) {
        return (EnumC39767Iua) Enum.valueOf(EnumC39767Iua.class, str);
    }

    public static EnumC39767Iua[] values() {
        return (EnumC39767Iua[]) A01.clone();
    }
}
