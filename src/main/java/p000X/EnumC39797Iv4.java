package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iv4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39797Iv4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39797Iv4[] A01;
    public static final EnumC39797Iv4 A02;
    public static final EnumC39797Iv4 A03;
    public static final EnumC39797Iv4 A04;
    public static final EnumC39797Iv4 A05;

    static {
        EnumC39797Iv4 enumC39797Iv4 = new EnumC39797Iv4("FEATURED_ART", 0);
        A02 = enumC39797Iv4;
        EnumC39797Iv4 enumC39797Iv42 = new EnumC39797Iv4("POSTCAPTURE_ART", 1);
        A03 = enumC39797Iv42;
        EnumC39797Iv4 enumC39797Iv43 = new EnumC39797Iv4("TALK", 2);
        A05 = enumC39797Iv43;
        EnumC39797Iv4 enumC39797Iv44 = new EnumC39797Iv4("SELFIE_STICKER", 3);
        A04 = enumC39797Iv44;
        EnumC39797Iv4[] enumC39797Iv4Arr = {enumC39797Iv4, enumC39797Iv42, enumC39797Iv43, enumC39797Iv44};
        A01 = enumC39797Iv4Arr;
        A00 = AbstractC269016z.A00(enumC39797Iv4Arr);
    }

    public EnumC39797Iv4(String str, int i) {
    }

    public static EnumC39797Iv4 valueOf(String str) {
        return (EnumC39797Iv4) Enum.valueOf(EnumC39797Iv4.class, str);
    }

    public static EnumC39797Iv4[] values() {
        return (EnumC39797Iv4[]) A01.clone();
    }
}
