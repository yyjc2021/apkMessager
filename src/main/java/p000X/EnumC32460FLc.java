package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FLc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32460FLc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32460FLc[] A01;
    public static final EnumC32460FLc A02;
    public static final EnumC32460FLc A03;
    public static final EnumC32460FLc A04;
    public final boolean isFirst;
    public final boolean isLast;

    static {
        EnumC32460FLc enumC32460FLc = new EnumC32460FLc("SINGLE", 0, true, true);
        A04 = enumC32460FLc;
        EnumC32460FLc enumC32460FLc2 = new EnumC32460FLc("FIRST", 1, true, false);
        A02 = enumC32460FLc2;
        EnumC32460FLc enumC32460FLc3 = new EnumC32460FLc("MIDDLE", 2, false, false);
        A03 = enumC32460FLc3;
        EnumC32460FLc[] enumC32460FLcArr = {enumC32460FLc, enumC32460FLc2, enumC32460FLc3, new EnumC32460FLc("LAST", 3, false, true)};
        A01 = enumC32460FLcArr;
        A00 = AbstractC269016z.A00(enumC32460FLcArr);
    }

    public EnumC32460FLc(String str, int i, boolean z, boolean z2) {
        this.isFirst = z;
        this.isLast = z2;
    }

    public static EnumC32460FLc valueOf(String str) {
        return (EnumC32460FLc) Enum.valueOf(EnumC32460FLc.class, str);
    }

    public static EnumC32460FLc[] values() {
        return (EnumC32460FLc[]) A01.clone();
    }
}
