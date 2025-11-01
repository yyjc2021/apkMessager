package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.39L, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C39L implements U9Q {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C39L[] A01;
    public static final C39L A02;
    public static final C39L A03;
    public static final C39L A04;
    public static final C39L A05;
    public static final C39L A06;
    public static final C39L A07;
    public static final C39L A08;
    public static final C39L A09;
    public static final C39L A0A;
    public static final C39L A0B;
    public static final C39L A0C;
    public static final C39L A0D;
    public final EnumC41031qn dspUsageColor;

    static {
        C39L c39l = new C39L(EnumC41031qn.A1D, "BUBBLEGUM", 0);
        A02 = c39l;
        C39L c39l2 = new C39L(EnumC41031qn.A1E, "CORAL", 1);
        A03 = c39l2;
        C39L c39l3 = new C39L(EnumC41031qn.A1F, "EMERALD", 2);
        A04 = c39l3;
        C39L c39l4 = new C39L(EnumC41031qn.A1N, "HONEY", 3);
        A05 = c39l4;
        C39L c39l5 = new C39L(EnumC41031qn.A1O, "LIGHT_BLUE", 4);
        A06 = c39l5;
        C39L c39l6 = new C39L(EnumC41031qn.A1P, "MAGENTA", 5);
        A07 = c39l6;
        C39L c39l7 = new C39L(EnumC41031qn.A1Q, "NAVY", 6);
        A08 = c39l7;
        C39L c39l8 = new C39L(EnumC41031qn.A1R, "ORCHID", 7);
        A09 = c39l8;
        C39L c39l9 = new C39L(EnumC41031qn.A1S, "PEACH", 8);
        A0A = c39l9;
        C39L c39l10 = new C39L(EnumC41031qn.A1V, "SCARLET", 9);
        A0B = c39l10;
        C39L c39l11 = new C39L(EnumC41031qn.A1X, "SKY", 10);
        A0C = c39l11;
        C39L c39l12 = new C39L(EnumC41031qn.A1Y, "STEEL", 11);
        A0D = c39l12;
        C39L[] c39lArr = {c39l, c39l2, c39l3, c39l4, c39l5, c39l6, c39l7, c39l8, c39l9, c39l10, c39l11, c39l12};
        A01 = c39lArr;
        A00 = AbstractC269016z.A00(c39lArr);
    }

    public C39L(EnumC41031qn enumC41031qn, String str, int i) {
        this.dspUsageColor = enumC41031qn;
    }

    public static C39L valueOf(String str) {
        return (C39L) Enum.valueOf(C39L.class, str);
    }

    public static C39L[] values() {
        return (C39L[]) A01.clone();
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
