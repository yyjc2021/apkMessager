package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39841Ivm {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39841Ivm[] A01;
    public static final EnumC39841Ivm A02;
    public static final EnumC39841Ivm A03;
    public static final EnumC39841Ivm A04;
    public static final EnumC39841Ivm A05;
    public static final EnumC39841Ivm A06;
    public static final EnumC39841Ivm A07;
    public static final EnumC39841Ivm A08;
    public static final EnumC39841Ivm A09;

    static {
        EnumC39841Ivm enumC39841Ivm = new EnumC39841Ivm("LEFT", 0);
        A05 = enumC39841Ivm;
        EnumC39841Ivm enumC39841Ivm2 = new EnumC39841Ivm("RIGHT", 1);
        A07 = enumC39841Ivm2;
        EnumC39841Ivm enumC39841Ivm3 = new EnumC39841Ivm("CENTER", 2);
        A04 = enumC39841Ivm3;
        EnumC39841Ivm enumC39841Ivm4 = new EnumC39841Ivm("NONE", 3);
        A06 = enumC39841Ivm4;
        EnumC39841Ivm enumC39841Ivm5 = new EnumC39841Ivm("TOP_RIGHT", 4);
        A09 = enumC39841Ivm5;
        EnumC39841Ivm enumC39841Ivm6 = new EnumC39841Ivm("BOTTOM_RIGHT", 5);
        A03 = enumC39841Ivm6;
        EnumC39841Ivm enumC39841Ivm7 = new EnumC39841Ivm("BOTTOM_LEFT", 6);
        A02 = enumC39841Ivm7;
        EnumC39841Ivm enumC39841Ivm8 = new EnumC39841Ivm("TOP_LEFT", 7);
        A08 = enumC39841Ivm8;
        EnumC39841Ivm[] enumC39841IvmArr = {enumC39841Ivm, enumC39841Ivm2, enumC39841Ivm3, enumC39841Ivm4, enumC39841Ivm5, enumC39841Ivm6, enumC39841Ivm7, enumC39841Ivm8};
        A01 = enumC39841IvmArr;
        A00 = AbstractC269016z.A00(enumC39841IvmArr);
    }

    public EnumC39841Ivm(String str, int i) {
    }

    public static EnumC39841Ivm valueOf(String str) {
        return (EnumC39841Ivm) Enum.valueOf(EnumC39841Ivm.class, str);
    }

    public static EnumC39841Ivm[] values() {
        return (EnumC39841Ivm[]) A01.clone();
    }
}
