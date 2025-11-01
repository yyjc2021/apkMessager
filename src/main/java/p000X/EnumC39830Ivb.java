package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39830Ivb {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39830Ivb[] A01;
    public static final EnumC39830Ivb A02;
    public static final EnumC39830Ivb A03;
    public static final EnumC39830Ivb A04;
    public static final EnumC39830Ivb A05;
    public static final EnumC39830Ivb A06;
    public static final EnumC39830Ivb A07;
    public static final EnumC39830Ivb A08;

    static {
        EnumC39830Ivb enumC39830Ivb = new EnumC39830Ivb("ON_SURFACE", 0);
        A07 = enumC39830Ivb;
        EnumC39830Ivb enumC39830Ivb2 = new EnumC39830Ivb("ON_COLOR", 1);
        A02 = enumC39830Ivb2;
        EnumC39830Ivb enumC39830Ivb3 = new EnumC39830Ivb("ON_MEDIA", 2);
        A03 = enumC39830Ivb3;
        EnumC39830Ivb enumC39830Ivb4 = new EnumC39830Ivb("ON_OVERLAY", 3);
        A04 = enumC39830Ivb4;
        EnumC39830Ivb enumC39830Ivb5 = new EnumC39830Ivb("ON_OVERLAY_LIGHT", 4);
        A06 = enumC39830Ivb5;
        EnumC39830Ivb enumC39830Ivb6 = new EnumC39830Ivb("ON_OVERLAY_EXTRA_LIGHT", 5);
        A05 = enumC39830Ivb6;
        EnumC39830Ivb enumC39830Ivb7 = new EnumC39830Ivb("ON_USER_GENERATED_CONTENT", 6);
        A08 = enumC39830Ivb7;
        EnumC39830Ivb[] enumC39830IvbArr = {enumC39830Ivb, enumC39830Ivb2, enumC39830Ivb3, enumC39830Ivb4, enumC39830Ivb5, enumC39830Ivb6, enumC39830Ivb7};
        A01 = enumC39830IvbArr;
        A00 = AbstractC269016z.A00(enumC39830IvbArr);
    }

    public EnumC39830Ivb(String str, int i) {
    }

    public static EnumC39830Ivb valueOf(String str) {
        return (EnumC39830Ivb) Enum.valueOf(EnumC39830Ivb.class, str);
    }

    public static EnumC39830Ivb[] values() {
        return (EnumC39830Ivb[]) A01.clone();
    }
}
