package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5oN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC121795oN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC121795oN[] A01;
    public static final EnumC121795oN A02;
    public static final EnumC121795oN A03;
    public static final EnumC121795oN A04;
    public static final EnumC121795oN A05;
    public static final EnumC121795oN A06;
    public static final EnumC121795oN A07;
    public static final EnumC121795oN A08;

    static {
        EnumC121795oN enumC121795oN = new EnumC121795oN("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A07 = enumC121795oN;
        EnumC121795oN enumC121795oN2 = new EnumC121795oN("MESSENGER_DESTINATION", 1);
        A02 = enumC121795oN2;
        EnumC121795oN enumC121795oN3 = new EnumC121795oN("NEKO", 2);
        A04 = enumC121795oN3;
        EnumC121795oN enumC121795oN4 = new EnumC121795oN("PHOTO", 3);
        A06 = enumC121795oN4;
        EnumC121795oN enumC121795oN5 = new EnumC121795oN("MULTI_PHOTO", 4);
        A03 = enumC121795oN5;
        EnumC121795oN enumC121795oN6 = new EnumC121795oN("NO_CTA", 5);
        A05 = enumC121795oN6;
        EnumC121795oN enumC121795oN7 = new EnumC121795oN("VERIFIED_PAGE", 6);
        A08 = enumC121795oN7;
        EnumC121795oN[] enumC121795oNArr = {enumC121795oN, enumC121795oN2, enumC121795oN3, enumC121795oN4, enumC121795oN5, enumC121795oN6, enumC121795oN7};
        A01 = enumC121795oNArr;
        A00 = AbstractC269016z.A00(enumC121795oNArr);
    }

    public EnumC121795oN(String str, int i) {
    }

    public static EnumC121795oN valueOf(String str) {
        return (EnumC121795oN) Enum.valueOf(EnumC121795oN.class, str);
    }

    public static EnumC121795oN[] values() {
        return (EnumC121795oN[]) A01.clone();
    }
}
