package p000X;

import com.facebook.orca.R$dimen.C01882;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39927IxA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39927IxA[] A01;
    public static final EnumC39927IxA A02;
    public static final EnumC39927IxA A03;
    public static final EnumC39927IxA A04;
    public static final EnumC39927IxA A05;
    public static final EnumC39927IxA A06;
    public static final EnumC39927IxA A07;
    public final boolean isVertical;
    public final Integer marginRes;

    static {
        EnumC39927IxA enumC39927IxA = new EnumC39927IxA(Integer.valueOf(C01882._name_removed__res_0x7f190018), "TOP", 0, false);
        A07 = enumC39927IxA;
        EnumC39927IxA enumC39927IxA2 = new EnumC39927IxA(Integer.valueOf(C01882._name_removed__res_0x7f190067), "BOTTOM", 1, false);
        A02 = enumC39927IxA2;
        Integer numValueOf = Integer.valueOf(C01882._name_removed__res_0x7f190009);
        EnumC39927IxA enumC39927IxA3 = new EnumC39927IxA(numValueOf, "LEFT", 2, true);
        A05 = enumC39927IxA3;
        EnumC39927IxA enumC39927IxA4 = new EnumC39927IxA(numValueOf, "RIGHT", 3, true);
        A06 = enumC39927IxA4;
        EnumC39927IxA enumC39927IxA5 = new EnumC39927IxA(null, "CENTER_HORIZONTAL", 4, false);
        A03 = enumC39927IxA5;
        EnumC39927IxA enumC39927IxA6 = new EnumC39927IxA(null, "CENTER_VERTICAL", 5, true);
        A04 = enumC39927IxA6;
        EnumC39927IxA[] enumC39927IxAArr = {enumC39927IxA, enumC39927IxA2, enumC39927IxA3, enumC39927IxA4, enumC39927IxA5, enumC39927IxA6};
        A01 = enumC39927IxAArr;
        A00 = AbstractC269016z.A00(enumC39927IxAArr);
    }

    public EnumC39927IxA(Integer num, String str, int i, boolean z) {
        this.marginRes = num;
        this.isVertical = z;
    }

    public static EnumC39927IxA valueOf(String str) {
        return (EnumC39927IxA) Enum.valueOf(EnumC39927IxA.class, str);
    }

    public static EnumC39927IxA[] values() {
        return (EnumC39927IxA[]) A01.clone();
    }
}
