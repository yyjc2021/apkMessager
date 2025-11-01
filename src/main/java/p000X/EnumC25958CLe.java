package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25958CLe {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25958CLe[] A01;
    public static final EnumC25958CLe A02;
    public static final EnumC25958CLe A03;
    public static final EnumC25958CLe A04;
    public static final EnumC25958CLe A05;
    public static final EnumC25958CLe A06;
    public static final EnumC25958CLe A07;
    public final String finderKey;
    public final EnumC34131dQ iconName;

    static {
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5h;
        EnumC25958CLe enumC25958CLe = new EnumC25958CLe(enumC34131dQ, "ARMADILLO_MEDIA", "ARMADILLO_MEDIA", 0);
        A04 = enumC25958CLe;
        EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A4j;
        EnumC25958CLe enumC25958CLe2 = new EnumC25958CLe(enumC34131dQ2, "ARMADILLO_LINKS", "ARMADILLO_LINKS", 1);
        A03 = enumC25958CLe2;
        EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A2k;
        EnumC25958CLe enumC25958CLe3 = new EnumC25958CLe(enumC34131dQ3, "ARMADILLO_FILES", "ARMADILLO_FILES", 2);
        A02 = enumC25958CLe3;
        EnumC25958CLe enumC25958CLe4 = new EnumC25958CLe(enumC34131dQ, "MEDIA", "MEDIA", 3);
        A07 = enumC25958CLe4;
        EnumC25958CLe enumC25958CLe5 = new EnumC25958CLe(enumC34131dQ3, "FILES", "FILES", 4);
        A05 = enumC25958CLe5;
        EnumC25958CLe enumC25958CLe6 = new EnumC25958CLe(enumC34131dQ2, "LINKS", "LINKS", 5);
        A06 = enumC25958CLe6;
        EnumC25958CLe[] enumC25958CLeArr = {enumC25958CLe, enumC25958CLe2, enumC25958CLe3, enumC25958CLe4, enumC25958CLe5, enumC25958CLe6};
        A01 = enumC25958CLeArr;
        A00 = AbstractC269016z.A00(enumC25958CLeArr);
    }

    public EnumC25958CLe(EnumC34131dQ enumC34131dQ, String str, String str2, int i) {
        this.finderKey = str2;
        this.iconName = enumC34131dQ;
    }

    public static EnumC25958CLe valueOf(String str) {
        return (EnumC25958CLe) Enum.valueOf(EnumC25958CLe.class, str);
    }

    public static EnumC25958CLe[] values() {
        return (EnumC25958CLe[]) A01.clone();
    }
}
