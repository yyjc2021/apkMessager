package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4wi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC105184wi {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC105184wi[] A01;
    public static final EnumC105184wi A02;
    public static final EnumC105184wi A03;
    public static final EnumC105184wi A04;
    public static final EnumC105184wi A05;

    static {
        EnumC105184wi enumC105184wi = new EnumC105184wi("DeviceNotOnboarded", 0);
        A02 = enumC105184wi;
        EnumC105184wi enumC105184wi2 = new EnumC105184wi("RequestNotExist", 1);
        A05 = enumC105184wi2;
        EnumC105184wi enumC105184wi3 = new EnumC105184wi("RequestExpired", 2);
        A04 = enumC105184wi3;
        EnumC105184wi enumC105184wi4 = new EnumC105184wi("FeatureDisabled", 3);
        A03 = enumC105184wi4;
        EnumC105184wi[] enumC105184wiArr = {enumC105184wi, enumC105184wi2, enumC105184wi3, enumC105184wi4};
        A01 = enumC105184wiArr;
        A00 = AbstractC269016z.A00(enumC105184wiArr);
    }

    public EnumC105184wi(String str, int i) {
    }

    public static EnumC105184wi valueOf(String str) {
        return (EnumC105184wi) Enum.valueOf(EnumC105184wi.class, str);
    }

    public static EnumC105184wi[] values() {
        return (EnumC105184wi[]) A01.clone();
    }
}
