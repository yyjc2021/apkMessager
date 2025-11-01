package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MFv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46568MFv {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46568MFv[] A01;
    public static final EnumC46568MFv A02;
    public static final EnumC46568MFv A03;
    public static final EnumC46568MFv A04;

    static {
        EnumC46568MFv enumC46568MFv = new EnumC46568MFv("REAL", 0);
        A04 = enumC46568MFv;
        EnumC46568MFv enumC46568MFv2 = new EnumC46568MFv("GAMING", 1);
        A02 = enumC46568MFv2;
        EnumC46568MFv enumC46568MFv3 = new EnumC46568MFv("HORIZON", 2);
        A03 = enumC46568MFv3;
        EnumC46568MFv[] enumC46568MFvArr = {enumC46568MFv, enumC46568MFv2, enumC46568MFv3};
        A01 = enumC46568MFvArr;
        A00 = AbstractC269016z.A00(enumC46568MFvArr);
    }

    public EnumC46568MFv(String str, int i) {
    }

    public static EnumC46568MFv valueOf(String str) {
        return (EnumC46568MFv) Enum.valueOf(EnumC46568MFv.class, str);
    }

    public static EnumC46568MFv[] values() {
        return (EnumC46568MFv[]) A01.clone();
    }
}
