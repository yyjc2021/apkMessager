package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4w2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC104934w2 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC104934w2[] A01;
    public static final EnumC104934w2 A02;
    public static final EnumC104934w2 A03;
    public static final EnumC104934w2 A04;
    public static final EnumC104934w2 A05;

    static {
        EnumC104934w2 enumC104934w2 = new EnumC104934w2("FeatureDisabled", 0);
        A04 = enumC104934w2;
        EnumC104934w2 enumC104934w22 = new EnumC104934w2("OsVersionNotSupported", 1);
        A05 = enumC104934w22;
        EnumC104934w2 enumC104934w23 = new EnumC104934w2("DeviceNotOnboarded", 2);
        A03 = enumC104934w23;
        EnumC104934w2 enumC104934w24 = new EnumC104934w2("AttemptedLinking", 3);
        A02 = enumC104934w24;
        EnumC104934w2[] enumC104934w2Arr = {enumC104934w2, enumC104934w22, enumC104934w23, enumC104934w24};
        A01 = enumC104934w2Arr;
        A00 = AbstractC269016z.A00(enumC104934w2Arr);
    }

    public EnumC104934w2(String str, int i) {
    }

    public static EnumC104934w2 valueOf(String str) {
        return (EnumC104934w2) Enum.valueOf(EnumC104934w2.class, str);
    }

    public static EnumC104934w2[] values() {
        return (EnumC104934w2[]) A01.clone();
    }
}
