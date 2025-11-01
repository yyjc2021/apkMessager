package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4SP, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4SP implements U9Q {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C4SP[] A01;
    public static final C4SP A02;
    public static final C4SP A03;
    public static final C4SP A04;
    public static final C4SP A05;
    public final EnumC41031qn dspUsageColor;

    static {
        C4SP c4sp = new C4SP(EnumC41031qn.A2Z, "THUMB_OFF", 0);
        A02 = c4sp;
        C4SP c4sp2 = new C4SP(EnumC41031qn.A2a, "THUMB_ON", 1);
        A03 = c4sp2;
        C4SP c4sp3 = new C4SP(EnumC41031qn.A2b, "TRACK_OFF", 2);
        A04 = c4sp3;
        C4SP c4sp4 = new C4SP(EnumC41031qn.A2c, "TRACK_ON", 3);
        A05 = c4sp4;
        C4SP[] c4spArr = {c4sp, c4sp2, c4sp3, c4sp4};
        A01 = c4spArr;
        A00 = AbstractC269016z.A00(c4spArr);
    }

    public C4SP(EnumC41031qn enumC41031qn, String str, int i) {
        this.dspUsageColor = enumC41031qn;
    }

    public static C4SP valueOf(String str) {
        return (C4SP) Enum.valueOf(C4SP.class, str);
    }

    public static C4SP[] values() {
        return (C4SP[]) A01.clone();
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
