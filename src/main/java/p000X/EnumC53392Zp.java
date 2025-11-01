package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2Zp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC53392Zp {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC53392Zp[] A01;
    public static final EnumC53392Zp A02;
    public static final EnumC53392Zp A03;
    public static final EnumC53392Zp A04;
    public static final EnumC53392Zp A05;

    static {
        EnumC53392Zp enumC53392Zp = new EnumC53392Zp("NONE", 0);
        A04 = enumC53392Zp;
        EnumC53392Zp enumC53392Zp2 = new EnumC53392Zp("SOLID", 1);
        A05 = enumC53392Zp2;
        EnumC53392Zp enumC53392Zp3 = new EnumC53392Zp("BRANDED_GRADIENT", 2);
        A02 = enumC53392Zp3;
        EnumC53392Zp enumC53392Zp4 = new EnumC53392Zp("INSTAGRAM_GRADIENT", 3);
        A03 = enumC53392Zp4;
        EnumC53392Zp[] enumC53392ZpArr = {enumC53392Zp, enumC53392Zp2, enumC53392Zp3, enumC53392Zp4};
        A01 = enumC53392ZpArr;
        A00 = AbstractC269016z.A00(enumC53392ZpArr);
    }

    public EnumC53392Zp(String str, int i) {
    }

    public static EnumC53392Zp valueOf(String str) {
        return (EnumC53392Zp) Enum.valueOf(EnumC53392Zp.class, str);
    }

    public static EnumC53392Zp[] values() {
        return (EnumC53392Zp[]) A01.clone();
    }
}
