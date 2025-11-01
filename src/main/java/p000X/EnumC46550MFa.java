package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MFa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46550MFa {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46550MFa[] A01;
    public static final EnumC46550MFa A02;
    public static final EnumC46550MFa A03;

    static {
        EnumC46550MFa enumC46550MFa = new EnumC46550MFa("HIGH", 0);
        A02 = enumC46550MFa;
        EnumC46550MFa enumC46550MFa2 = new EnumC46550MFa("LOW", 1);
        A03 = enumC46550MFa2;
        EnumC46550MFa[] enumC46550MFaArr = {enumC46550MFa, enumC46550MFa2};
        A01 = enumC46550MFaArr;
        A00 = AbstractC269016z.A00(enumC46550MFaArr);
    }

    public EnumC46550MFa(String str, int i) {
    }

    public static EnumC46550MFa valueOf(String str) {
        return (EnumC46550MFa) Enum.valueOf(EnumC46550MFa.class, str);
    }

    public static EnumC46550MFa[] values() {
        return (EnumC46550MFa[]) A01.clone();
    }
}
