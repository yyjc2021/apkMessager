package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39763IuW {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39763IuW[] A01;
    public static final EnumC39763IuW A02;
    public static final EnumC39763IuW A03;
    public static final EnumC39763IuW A04;

    static {
        EnumC39763IuW enumC39763IuW = new EnumC39763IuW("SMALL", 0);
        A04 = enumC39763IuW;
        EnumC39763IuW enumC39763IuW2 = new EnumC39763IuW("MEDIUM", 1);
        A03 = enumC39763IuW2;
        EnumC39763IuW enumC39763IuW3 = new EnumC39763IuW("LARGE", 2);
        A02 = enumC39763IuW3;
        EnumC39763IuW[] enumC39763IuWArr = {enumC39763IuW, enumC39763IuW2, enumC39763IuW3};
        A01 = enumC39763IuWArr;
        A00 = AbstractC269016z.A00(enumC39763IuWArr);
    }

    public EnumC39763IuW(String str, int i) {
    }

    public static EnumC39763IuW valueOf(String str) {
        return (EnumC39763IuW) Enum.valueOf(EnumC39763IuW.class, str);
    }

    public static EnumC39763IuW[] values() {
        return (EnumC39763IuW[]) A01.clone();
    }
}
