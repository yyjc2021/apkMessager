package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iuf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39772Iuf {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39772Iuf[] A01;
    public static final EnumC39772Iuf A02;
    public static final EnumC39772Iuf A03;
    public static final EnumC39772Iuf A04;

    static {
        EnumC39772Iuf enumC39772Iuf = new EnumC39772Iuf("BLACK", 0);
        A02 = enumC39772Iuf;
        EnumC39772Iuf enumC39772Iuf2 = new EnumC39772Iuf("RED", 1);
        A04 = enumC39772Iuf2;
        EnumC39772Iuf enumC39772Iuf3 = new EnumC39772Iuf("GREY", 2);
        A03 = enumC39772Iuf3;
        EnumC39772Iuf[] enumC39772IufArr = {enumC39772Iuf, enumC39772Iuf2, enumC39772Iuf3};
        A01 = enumC39772IufArr;
        A00 = AbstractC269016z.A00(enumC39772IufArr);
    }

    public EnumC39772Iuf(String str, int i) {
    }

    public static EnumC39772Iuf valueOf(String str) {
        return (EnumC39772Iuf) Enum.valueOf(EnumC39772Iuf.class, str);
    }

    public static EnumC39772Iuf[] values() {
        return (EnumC39772Iuf[]) A01.clone();
    }
}
