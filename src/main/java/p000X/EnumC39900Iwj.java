package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39900Iwj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39900Iwj[] A01;
    public static final EnumC39900Iwj A02;
    public static final EnumC39900Iwj A03;
    public static final EnumC39900Iwj A04;
    public static final EnumC39900Iwj A05;
    public static final EnumC39900Iwj A06;
    public static final EnumC39900Iwj A07;
    public static final EnumC39900Iwj A08;
    public EnumC39848Ivt interactiveSurface;

    static {
        EnumC39900Iwj enumC39900Iwj = new EnumC39900Iwj(EnumC39848Ivt.A0I, "DEFAULT", 0);
        A03 = enumC39900Iwj;
        EnumC39900Iwj enumC39900Iwj2 = new EnumC39900Iwj(EnumC39848Ivt.A05, "FLAT", 1);
        A04 = enumC39900Iwj2;
        EnumC39900Iwj enumC39900Iwj3 = new EnumC39900Iwj(EnumC39848Ivt.A0F, "PRIMARY", 2);
        A08 = enumC39900Iwj3;
        EnumC39900Iwj enumC39900Iwj4 = new EnumC39900Iwj(EnumC39848Ivt.A03, "CREATION", 3);
        A02 = enumC39900Iwj4;
        EnumC39900Iwj enumC39900Iwj5 = new EnumC39900Iwj(EnumC39848Ivt.A09, "LINK", 4);
        A06 = enumC39900Iwj5;
        EnumC39900Iwj enumC39900Iwj6 = new EnumC39900Iwj(EnumC39848Ivt.A0E, "ONBOARDING", 5);
        A07 = enumC39900Iwj6;
        EnumC39900Iwj enumC39900Iwj7 = new EnumC39900Iwj(EnumC39848Ivt.A06, "FLAT_INVERSE", 6);
        A05 = enumC39900Iwj7;
        EnumC39900Iwj[] enumC39900IwjArr = {enumC39900Iwj, enumC39900Iwj2, enumC39900Iwj3, enumC39900Iwj4, enumC39900Iwj5, enumC39900Iwj6, enumC39900Iwj7, new EnumC39900Iwj(EnumC39848Ivt.A0C, "NAVIGATION", 7)};
        A01 = enumC39900IwjArr;
        A00 = AbstractC269016z.A00(enumC39900IwjArr);
    }

    public EnumC39900Iwj(EnumC39848Ivt enumC39848Ivt, String str, int i) {
        this.interactiveSurface = enumC39848Ivt;
    }

    public static EnumC39900Iwj valueOf(String str) {
        return (EnumC39900Iwj) Enum.valueOf(EnumC39900Iwj.class, str);
    }

    public static EnumC39900Iwj[] values() {
        return (EnumC39900Iwj[]) A01.clone();
    }
}
