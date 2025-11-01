package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39749IuI {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39749IuI[] A01;
    public static final EnumC39749IuI A02;
    public static final EnumC39749IuI A03;

    static {
        EnumC39749IuI enumC39749IuI = new EnumC39749IuI("VideoGenReachedLimitC50", 0);
        A02 = enumC39749IuI;
        EnumC39749IuI enumC39749IuI2 = new EnumC39749IuI("VideoGenXVideoLeft", 1);
        A03 = enumC39749IuI2;
        EnumC39749IuI[] enumC39749IuIArr = {enumC39749IuI, enumC39749IuI2, new EnumC39749IuI("Unknown", 2)};
        A01 = enumC39749IuIArr;
        A00 = AbstractC269016z.A00(enumC39749IuIArr);
    }

    public EnumC39749IuI(String str, int i) {
    }

    public static EnumC39749IuI valueOf(String str) {
        return (EnumC39749IuI) Enum.valueOf(EnumC39749IuI.class, str);
    }

    public static EnumC39749IuI[] values() {
        return (EnumC39749IuI[]) A01.clone();
    }
}
