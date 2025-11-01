package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25880CIa {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25880CIa[] A01;
    public static final EnumC25880CIa A02;
    public static final EnumC25880CIa A03;

    static {
        EnumC25880CIa enumC25880CIa = new EnumC25880CIa("ONLY_THUMBNAIL", 0);
        A03 = enumC25880CIa;
        EnumC25880CIa enumC25880CIa2 = new EnumC25880CIa("ONLY_IMAGE", 1);
        A02 = enumC25880CIa2;
        EnumC25880CIa[] enumC25880CIaArr = {enumC25880CIa, enumC25880CIa2, new EnumC25880CIa("THUMBNAIL_AND_IMAGE", 2)};
        A01 = enumC25880CIaArr;
        A00 = AbstractC269016z.A00(enumC25880CIaArr);
    }

    public EnumC25880CIa(String str, int i) {
    }

    public static EnumC25880CIa valueOf(String str) {
        return (EnumC25880CIa) Enum.valueOf(EnumC25880CIa.class, str);
    }

    public static EnumC25880CIa[] values() {
        return (EnumC25880CIa[]) A01.clone();
    }
}
