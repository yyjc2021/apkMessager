package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39746IuF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39746IuF[] A01;
    public static final EnumC39746IuF A02;
    public static final EnumC39746IuF A03;

    static {
        EnumC39746IuF enumC39746IuF = new EnumC39746IuF("VIDEO", 0);
        A03 = enumC39746IuF;
        EnumC39746IuF enumC39746IuF2 = new EnumC39746IuF("AUDIO", 1);
        A02 = enumC39746IuF2;
        EnumC39746IuF[] enumC39746IuFArr = {enumC39746IuF, enumC39746IuF2};
        A01 = enumC39746IuFArr;
        A00 = AbstractC269016z.A00(enumC39746IuFArr);
    }

    public EnumC39746IuF(String str, int i) {
    }

    public static EnumC39746IuF valueOf(String str) {
        return (EnumC39746IuF) Enum.valueOf(EnumC39746IuF.class, str);
    }

    public static EnumC39746IuF[] values() {
        return (EnumC39746IuF[]) A01.clone();
    }
}
