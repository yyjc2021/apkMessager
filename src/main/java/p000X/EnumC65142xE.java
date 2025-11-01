package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2xE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC65142xE implements U9Q {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC65142xE[] A01;
    public static final EnumC65142xE A02;
    public static final EnumC65142xE A03;
    public static final EnumC65142xE A04;
    public static final EnumC65142xE A05;
    public final EnumC41031qn dspUsageColor;

    static {
        EnumC65142xE enumC65142xE = new EnumC65142xE(EnumC41031qn.A0W, "REGULAR", 0);
        A02 = enumC65142xE;
        EnumC65142xE enumC65142xE2 = new EnumC65142xE(EnumC41031qn.A0X, "THICK", 1);
        A03 = enumC65142xE2;
        EnumC65142xE enumC65142xE3 = new EnumC65142xE(EnumC41031qn.A0Y, "THIN", 2);
        A04 = enumC65142xE3;
        EnumC65142xE enumC65142xE4 = new EnumC65142xE(EnumC41031qn.A0Z, "ULTRA_THIN", 3);
        A05 = enumC65142xE4;
        EnumC65142xE[] enumC65142xEArr = {enumC65142xE, enumC65142xE2, enumC65142xE3, enumC65142xE4};
        A01 = enumC65142xEArr;
        A00 = AbstractC269016z.A00(enumC65142xEArr);
    }

    public EnumC65142xE(EnumC41031qn enumC41031qn, String str, int i) {
        this.dspUsageColor = enumC41031qn;
    }

    public static EnumC65142xE valueOf(String str) {
        return (EnumC65142xE) Enum.valueOf(EnumC65142xE.class, str);
    }

    public static EnumC65142xE[] values() {
        return (EnumC65142xE[]) A01.clone();
    }

    @Override // p000X.U9Q
    public int AiN() {
        return C41041qo.A00.A01(this.dspUsageColor, true);
    }

    @Override // p000X.U9Q
    public int Aw8() {
        return C41041qo.A00.A01(this.dspUsageColor, false);
    }
}
