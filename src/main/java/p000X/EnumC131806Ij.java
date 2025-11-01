package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6Ij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC131806Ij {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC131806Ij[] A01;
    public static final EnumC131806Ij A02;
    public static final EnumC131806Ij A03;
    public static final EnumC131806Ij A04;
    public static final EnumC131806Ij A05;
    public static final EnumC131806Ij A06;
    public static final EnumC131806Ij A07;
    public static final EnumC131806Ij A08;
    public static final EnumC131806Ij A09;
    public static final EnumC131806Ij A0A;
    public static final EnumC131806Ij A0B;
    public static final EnumC131806Ij A0C;
    public final boolean isHorizontal;

    static {
        EnumC131806Ij enumC131806Ij = new EnumC131806Ij("NONE", 0, true);
        A0A = enumC131806Ij;
        EnumC131806Ij enumC131806Ij2 = new EnumC131806Ij("TOP", 1, true);
        A0C = enumC131806Ij2;
        EnumC131806Ij enumC131806Ij3 = new EnumC131806Ij("BOTTOM", 2, true);
        A02 = enumC131806Ij3;
        EnumC131806Ij enumC131806Ij4 = new EnumC131806Ij("START", 3, false);
        A0B = enumC131806Ij4;
        EnumC131806Ij enumC131806Ij5 = new EnumC131806Ij("END", 4, false);
        A04 = enumC131806Ij5;
        EnumC131806Ij enumC131806Ij6 = new EnumC131806Ij("INNER_TOP", 5, true);
        A09 = enumC131806Ij6;
        EnumC131806Ij enumC131806Ij7 = new EnumC131806Ij("INNER_BOTTOM", 6, true);
        A05 = enumC131806Ij7;
        EnumC131806Ij enumC131806Ij8 = new EnumC131806Ij("INNER_START", 7, false);
        A08 = enumC131806Ij8;
        EnumC131806Ij enumC131806Ij9 = new EnumC131806Ij("INNER_END", 8, false);
        A07 = enumC131806Ij9;
        EnumC131806Ij enumC131806Ij10 = new EnumC131806Ij("CENTER", 9, true);
        A03 = enumC131806Ij10;
        EnumC131806Ij enumC131806Ij11 = new EnumC131806Ij("INNER_CENTER", 10, true);
        A06 = enumC131806Ij11;
        EnumC131806Ij[] enumC131806IjArr = {enumC131806Ij, enumC131806Ij2, enumC131806Ij3, enumC131806Ij4, enumC131806Ij5, enumC131806Ij6, enumC131806Ij7, enumC131806Ij8, enumC131806Ij9, enumC131806Ij10, enumC131806Ij11};
        A01 = enumC131806IjArr;
        A00 = AbstractC269016z.A00(enumC131806IjArr);
    }

    public EnumC131806Ij(String str, int i, boolean z) {
        this.isHorizontal = z;
    }

    public static EnumC131806Ij valueOf(String str) {
        return (EnumC131806Ij) Enum.valueOf(EnumC131806Ij.class, str);
    }

    public static EnumC131806Ij[] values() {
        return (EnumC131806Ij[]) A01.clone();
    }
}
