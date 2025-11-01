package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.39K, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C39K implements U9Q {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C39K[] A01;
    public static final C39K A02;
    public static final C39K A03;
    public static final C39K A04;
    public static final C39K A05;
    public static final C39K A06;
    public static final C39K A07;
    public static final C39K A08;
    public final EnumC41031qn dspUsageColor;

    static {
        C39K c39k = new C39K(EnumC41031qn.A0r, "COMMENT", 0);
        A02 = c39k;
        C39K c39k2 = new C39K(EnumC41031qn.A0s, "DEFAULT", 1);
        A03 = c39k2;
        C39K c39k3 = new C39K(EnumC41031qn.A0t, "KEYWORD", 2);
        A04 = c39k3;
        C39K c39k4 = new C39K(EnumC41031qn.A0u, "METHOD", 3);
        A05 = c39k4;
        C39K c39k5 = new C39K(EnumC41031qn.A0v, "NUMBER", 4);
        A06 = c39k5;
        C39K c39k6 = new C39K(EnumC41031qn.A0w, "OPERATOR", 5);
        A07 = c39k6;
        C39K c39k7 = new C39K(EnumC41031qn.A0x, "STRING", 6);
        A08 = c39k7;
        C39K[] c39kArr = {c39k, c39k2, c39k3, c39k4, c39k5, c39k6, c39k7};
        A01 = c39kArr;
        A00 = AbstractC269016z.A00(c39kArr);
    }

    public C39K(EnumC41031qn enumC41031qn, String str, int i) {
        this.dspUsageColor = enumC41031qn;
    }

    public static C39K valueOf(String str) {
        return (C39K) Enum.valueOf(C39K.class, str);
    }

    public static C39K[] values() {
        return (C39K[]) A01.clone();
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
