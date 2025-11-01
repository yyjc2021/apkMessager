package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MGd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46576MGd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46576MGd[] A01;
    public static final EnumC46576MGd A02;
    public static final EnumC46576MGd A03;
    public static final EnumC46576MGd A04;
    public static final EnumC46576MGd A05;
    public static final EnumC46576MGd A06;
    public static final EnumC46576MGd A07;
    public static final EnumC46576MGd A08;
    public static final EnumC46576MGd A09;

    static {
        EnumC46576MGd enumC46576MGd = new EnumC46576MGd("UNKNOWN__DO_NOT_USE", 0);
        A09 = enumC46576MGd;
        EnumC46576MGd enumC46576MGd2 = new EnumC46576MGd("FULL_SCREEN", 1);
        A03 = enumC46576MGd2;
        EnumC46576MGd enumC46576MGd3 = new EnumC46576MGd("FULL_SHEET", 2);
        A04 = enumC46576MGd3;
        EnumC46576MGd enumC46576MGd4 = new EnumC46576MGd("HALF_SHEET", 3);
        A05 = enumC46576MGd4;
        EnumC46576MGd enumC46576MGd5 = new EnumC46576MGd("PEEK", 4);
        A07 = enumC46576MGd5;
        EnumC46576MGd enumC46576MGd6 = new EnumC46576MGd("DISMISSED", 5);
        A02 = enumC46576MGd6;
        EnumC46576MGd enumC46576MGd7 = new EnumC46576MGd("TRANSIENT", 6);
        A08 = enumC46576MGd7;
        EnumC46576MGd enumC46576MGd8 = new EnumC46576MGd("MINIMIZED", 7);
        A06 = enumC46576MGd8;
        EnumC46576MGd[] enumC46576MGdArr = {enumC46576MGd, enumC46576MGd2, enumC46576MGd3, enumC46576MGd4, enumC46576MGd5, enumC46576MGd6, enumC46576MGd7, enumC46576MGd8};
        A01 = enumC46576MGdArr;
        A00 = AbstractC269016z.A00(enumC46576MGdArr);
    }

    public EnumC46576MGd(String str, int i) {
    }

    public static EnumC46576MGd valueOf(String str) {
        return (EnumC46576MGd) Enum.valueOf(EnumC46576MGd.class, str);
    }

    public static EnumC46576MGd[] values() {
        return (EnumC46576MGd[]) A01.clone();
    }
}
