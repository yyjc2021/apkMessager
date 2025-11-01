package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25954CLa {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25954CLa[] A01;
    public static final EnumC25954CLa A02;
    public static final EnumC25954CLa A03;
    public static final EnumC25954CLa A04;
    public static final EnumC25954CLa A05;
    public final CJS screenType;
    public final int variant;

    static {
        EnumC25954CLa enumC25954CLa = new EnumC25954CLa(CJS.A04, "NotEligible", 0, 0);
        A02 = enumC25954CLa;
        CJS cjs = CJS.A03;
        EnumC25954CLa enumC25954CLa2 = new EnumC25954CLa(cjs, "Variant1NonEducationalQuickRelease", 1, 1);
        A03 = enumC25954CLa2;
        EnumC25954CLa enumC25954CLa3 = new EnumC25954CLa(cjs, "Variant2NonEducational", 2, 2);
        A04 = enumC25954CLa3;
        CJS cjs2 = CJS.A02;
        EnumC25954CLa enumC25954CLa4 = new EnumC25954CLa(cjs2, "Variant3EducationalQuickRelease", 3, 3);
        A05 = enumC25954CLa4;
        EnumC25954CLa[] enumC25954CLaArr = {enumC25954CLa, enumC25954CLa2, enumC25954CLa3, enumC25954CLa4, new EnumC25954CLa(cjs2, "Variant4Educational", 4, 4)};
        A01 = enumC25954CLaArr;
        A00 = AbstractC269016z.A00(enumC25954CLaArr);
    }

    public EnumC25954CLa(CJS cjs, String str, int i, int i2) {
        this.variant = i2;
        this.screenType = cjs;
    }

    public static EnumC25954CLa valueOf(String str) {
        return (EnumC25954CLa) Enum.valueOf(EnumC25954CLa.class, str);
    }

    public static EnumC25954CLa[] values() {
        return (EnumC25954CLa[]) A01.clone();
    }
}
