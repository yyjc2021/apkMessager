package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39744IuD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39744IuD[] A01;
    public static final EnumC39744IuD A02;
    public static final EnumC39744IuD A03;

    static {
        EnumC39744IuD enumC39744IuD = new EnumC39744IuD("EVEN_WIDTH", 0);
        A03 = enumC39744IuD;
        EnumC39744IuD enumC39744IuD2 = new EnumC39744IuD("CENTERED", 1);
        A02 = enumC39744IuD2;
        EnumC39744IuD[] enumC39744IuDArr = {enumC39744IuD, enumC39744IuD2};
        A01 = enumC39744IuDArr;
        A00 = AbstractC269016z.A00(enumC39744IuDArr);
    }

    public EnumC39744IuD(String str, int i) {
    }

    public static EnumC39744IuD valueOf(String str) {
        return (EnumC39744IuD) Enum.valueOf(EnumC39744IuD.class, str);
    }

    public static EnumC39744IuD[] values() {
        return (EnumC39744IuD[]) A01.clone();
    }
}
