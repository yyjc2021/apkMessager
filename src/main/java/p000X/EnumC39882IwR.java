package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39882IwR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39882IwR[] A01;
    public static final EnumC39882IwR A02;
    public static final EnumC39882IwR A03;
    public static final EnumC39882IwR A04;
    public static final EnumC39882IwR A05;
    public final EnumC40027Iyr themeSize;

    static {
        EnumC39882IwR enumC39882IwR = new EnumC39882IwR(EnumC40027Iyr.A0i, "SIZE_24", 0);
        A02 = enumC39882IwR;
        EnumC39882IwR enumC39882IwR2 = new EnumC39882IwR(EnumC40027Iyr.A0h, "SIZE_32", 1);
        A03 = enumC39882IwR2;
        EnumC39882IwR enumC39882IwR3 = new EnumC39882IwR(EnumC40027Iyr.A0f, "SIZE_36", 2);
        A04 = enumC39882IwR3;
        EnumC39882IwR enumC39882IwR4 = new EnumC39882IwR(EnumC40027Iyr.A0e, "SIZE_40", 3);
        A05 = enumC39882IwR4;
        EnumC39882IwR[] enumC39882IwRArr = {enumC39882IwR, enumC39882IwR2, enumC39882IwR3, enumC39882IwR4};
        A01 = enumC39882IwRArr;
        A00 = AbstractC269016z.A00(enumC39882IwRArr);
    }

    public EnumC39882IwR(EnumC40027Iyr enumC40027Iyr, String str, int i) {
        this.themeSize = enumC40027Iyr;
    }

    public static EnumC39882IwR valueOf(String str) {
        return (EnumC39882IwR) Enum.valueOf(EnumC39882IwR.class, str);
    }

    public static EnumC39882IwR[] values() {
        return (EnumC39882IwR[]) A01.clone();
    }
}
