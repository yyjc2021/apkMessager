package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iu8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39739Iu8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39739Iu8[] A01;
    public static final EnumC39739Iu8 A02;
    public static final EnumC39739Iu8 A03;

    static {
        EnumC39739Iu8 enumC39739Iu8 = new EnumC39739Iu8("TEXT", 0);
        A03 = enumC39739Iu8;
        EnumC39739Iu8 enumC39739Iu82 = new EnumC39739Iu8("IMAGE", 1);
        A02 = enumC39739Iu82;
        EnumC39739Iu8[] enumC39739Iu8Arr = {enumC39739Iu8, enumC39739Iu82};
        A01 = enumC39739Iu8Arr;
        A00 = AbstractC269016z.A00(enumC39739Iu8Arr);
    }

    public EnumC39739Iu8(String str, int i) {
    }

    public static EnumC39739Iu8 valueOf(String str) {
        return (EnumC39739Iu8) Enum.valueOf(EnumC39739Iu8.class, str);
    }

    public static EnumC39739Iu8[] values() {
        return (EnumC39739Iu8[]) A01.clone();
    }
}
