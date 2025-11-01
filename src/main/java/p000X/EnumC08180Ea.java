package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.0Ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC08180Ea {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC08180Ea[] A01;
    public static final EnumC08180Ea A02;
    public static final EnumC08180Ea A03;
    public static final EnumC08180Ea A04;
    public static final EnumC08180Ea A05;
    public final String abi;

    static {
        EnumC08180Ea enumC08180Ea = new EnumC08180Ea("X86", 0, "x86");
        A04 = enumC08180Ea;
        EnumC08180Ea enumC08180Ea2 = new EnumC08180Ea("ARMV7", 1, "armeabi-v7a");
        A03 = enumC08180Ea2;
        EnumC08180Ea enumC08180Ea3 = new EnumC08180Ea("X86_64", 2, "x86_64");
        A05 = enumC08180Ea3;
        EnumC08180Ea enumC08180Ea4 = new EnumC08180Ea("ARM64", 3, "arm64-v8a");
        A02 = enumC08180Ea4;
        EnumC08180Ea[] enumC08180EaArr = {enumC08180Ea, enumC08180Ea2, enumC08180Ea3, enumC08180Ea4};
        A01 = enumC08180EaArr;
        A00 = AbstractC269016z.A00(enumC08180EaArr);
    }

    public static EnumC08180Ea valueOf(String str) {
        return (EnumC08180Ea) Enum.valueOf(EnumC08180Ea.class, str);
    }

    public static EnumC08180Ea[] values() {
        return (EnumC08180Ea[]) A01.clone();
    }

    public EnumC08180Ea(String str, int i, String str2) {
        this.abi = str2;
    }
}
