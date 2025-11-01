package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39807IvE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39807IvE[] A01;
    public static final EnumC39807IvE A02;
    public static final EnumC39807IvE A03;
    public static final EnumC39807IvE A04;
    public static final EnumC39807IvE A05;

    static {
        EnumC39807IvE enumC39807IvE = new EnumC39807IvE("Error", 0);
        A02 = enumC39807IvE;
        EnumC39807IvE enumC39807IvE2 = new EnumC39807IvE("PositiveFeedback", 1);
        A04 = enumC39807IvE2;
        EnumC39807IvE enumC39807IvE3 = new EnumC39807IvE("NegativeFeedback", 2);
        A03 = enumC39807IvE3;
        EnumC39807IvE enumC39807IvE4 = new EnumC39807IvE("Success", 3);
        A05 = enumC39807IvE4;
        EnumC39807IvE[] enumC39807IvEArr = {enumC39807IvE, enumC39807IvE2, enumC39807IvE3, enumC39807IvE4};
        A01 = enumC39807IvEArr;
        A00 = AbstractC269016z.A00(enumC39807IvEArr);
    }

    public EnumC39807IvE(String str, int i) {
    }

    public static EnumC39807IvE valueOf(String str) {
        return (EnumC39807IvE) Enum.valueOf(EnumC39807IvE.class, str);
    }

    public static EnumC39807IvE[] values() {
        return (EnumC39807IvE[]) A01.clone();
    }
}
