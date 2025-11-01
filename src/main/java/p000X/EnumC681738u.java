package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.38u */
/* loaded from: classes2.dex */
public final class EnumC681738u extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC681738u[] A01;
    public static final EnumC681738u A02;
    public static final EnumC681738u A03;
    public static final EnumC681738u A04;
    public static final EnumC681738u A05;
    public static final EnumC681738u A06;
    public static final EnumC681738u A07;
    public static final EnumC681738u A08;
    public static final EnumC681738u A09;
    public static final EnumC681738u A0A;
    public static final EnumC681738u A0B;
    public static final EnumC681738u A0C;
    public static final EnumC681738u A0D;
    public final String value;

    static {
        EnumC681738u enumC681738u = new EnumC681738u("RECENTS", 0, "RECENTS");
        A0A = enumC681738u;
        EnumC681738u enumC681738u2 = new EnumC681738u("POPULAR", 1, "POPULAR");
        A09 = enumC681738u2;
        EnumC681738u enumC681738u3 = new EnumC681738u("SMILEYS_AND_PEOPLE", 2, "SMILEYS_AND_PEOPLE");
        A0B = enumC681738u3;
        EnumC681738u enumC681738u4 = new EnumC681738u("ANIMALS_AND_NATURE", 3, "ANIMALS_AND_NATURE");
        A03 = enumC681738u4;
        EnumC681738u enumC681738u5 = new EnumC681738u("FOOD_AND_DRINK", 4, "FOOD_AND_DRINK");
        A06 = enumC681738u5;
        EnumC681738u enumC681738u6 = new EnumC681738u("TRAVEL_AND_PLACES", 5, "TRAVEL_AND_PLACES");
        A0D = enumC681738u6;
        EnumC681738u enumC681738u7 = new EnumC681738u("ACTIVITIES", 6, "ACTIVITIES");
        A02 = enumC681738u7;
        EnumC681738u enumC681738u8 = new EnumC681738u("OBJECTS", 7, "OBJECTS");
        A07 = enumC681738u8;
        EnumC681738u enumC681738u9 = new EnumC681738u("SYMBOLS", 8, "SYMBOLS");
        A0C = enumC681738u9;
        EnumC681738u enumC681738u10 = new EnumC681738u("FLAGS", 9, "FLAGS");
        A05 = enumC681738u10;
        EnumC681738u enumC681738u11 = new EnumC681738u("OTHER", 10, "OTHER");
        A08 = enumC681738u11;
        EnumC681738u enumC681738u12 = new EnumC681738u("FACEBOOK_REACTIONS", 11, "FACEBOOK_REACTIONS");
        A04 = enumC681738u12;
        EnumC681738u[] enumC681738uArr = {enumC681738u, enumC681738u2, enumC681738u3, enumC681738u4, enumC681738u5, enumC681738u6, enumC681738u7, enumC681738u8, enumC681738u9, enumC681738u10, enumC681738u11, enumC681738u12};
        A01 = enumC681738uArr;
        A00 = AbstractC269016z.A00(enumC681738uArr);
    }

    public EnumC681738u(String str, int i, String str2) {
        super(str, i);
        this.value = str2;
    }

    public static EnumC681738u valueOf(String str) {
        return (EnumC681738u) Enum.valueOf(EnumC681738u.class, str);
    }

    public static EnumC681738u[] values() {
        return (EnumC681738u[]) A01.clone();
    }
}
