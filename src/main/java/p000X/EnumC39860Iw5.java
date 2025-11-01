package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iw5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39860Iw5 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39860Iw5[] A01;
    public static final EnumC39860Iw5 A02;
    public static final EnumC39860Iw5 A03;
    public final EnumC49622Gn alignment;

    static {
        EnumC39860Iw5 enumC39860Iw5 = new EnumC39860Iw5(EnumC49622Gn.CENTER, "CENTER", 0);
        A02 = enumC39860Iw5;
        EnumC39860Iw5 enumC39860Iw52 = new EnumC39860Iw5(null, "TOP", 1);
        A03 = enumC39860Iw52;
        EnumC39860Iw5[] enumC39860Iw5Arr = {enumC39860Iw5, enumC39860Iw52};
        A01 = enumC39860Iw5Arr;
        A00 = AbstractC269016z.A00(enumC39860Iw5Arr);
    }

    public EnumC39860Iw5(EnumC49622Gn enumC49622Gn, String str, int i) {
        this.alignment = enumC49622Gn;
    }

    public static EnumC39860Iw5 valueOf(String str) {
        return (EnumC39860Iw5) Enum.valueOf(EnumC39860Iw5.class, str);
    }

    public static EnumC39860Iw5[] values() {
        return (EnumC39860Iw5[]) A01.clone();
    }
}
