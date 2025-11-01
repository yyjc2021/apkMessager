package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* renamed from: X.29V */
/* loaded from: classes2.dex */
public final class C29V extends Enum implements U9Q {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C29V[] A01;
    public static final C29V A02;
    public static final C29V A03;
    public static final C29V A04;
    public static final C29V A05;
    public static final C29V A06;
    public static final C29V A07;
    public static final C29V A08;
    public static final C29V A09;
    public static final C29V A0A;
    public static final C29V A0B;

    @Deprecated(level = EnumC12680ac.A04, message = "This token is not compliant with Accessibility and color contrast standards, and has been deprecated. Please select a different token using our migration guide here: https://www.internalfb.com/intern/wiki/?fbid=1044767683665601")
    public static final C29V A0C;
    public static final C29V A0D;
    public static final C29V A0E;
    public static final C29V A0F;
    public static final C29V A0G;
    public final EnumC41031qn dspUsageColor;

    static {
        C29V c29v = new C29V(EnumC41031qn.A2J, "ACTIVE", 0);
        A02 = c29v;
        C29V c29v2 = new C29V(EnumC41031qn.A0H, "BACKGROUND_SCRIM", 1);
        A03 = c29v2;
        C29V c29v3 = new C29V(EnumC41031qn.A2K, "BLACK", 2);
        A04 = c29v3;
        C29V c29v4 = new C29V(EnumC41031qn.A2L, "DISABLED", 3);
        A05 = c29v4;
        C29V c29v5 = new C29V(EnumC41031qn.A2M, "ERROR", 4);
        A06 = c29v5;
        C29V c29v6 = new C29V(EnumC41031qn.A2O, "LINK", 5);
        A07 = c29v6;
        C29V c29v7 = new C29V(EnumC41031qn.A2P, "PLACEHOLDER", 6);
        A08 = c29v7;
        C29V c29v8 = new C29V(EnumC41031qn.A2Q, "PRIMARY", 7);
        A09 = c29v8;
        C29V c29v9 = new C29V(EnumC41031qn.A2R, "PRIMARY_ON_MEDIA", 8);
        A0A = c29v9;
        C29V c29v10 = new C29V(EnumC41031qn.A2S, "SECONDARY", 9);
        A0B = c29v10;
        C29V c29v11 = new C29V(EnumC41031qn.A2T, "SECONDARY_EMPHASIZED", 10);
        A0C = c29v11;
        C29V c29v12 = new C29V(EnumC41031qn.A2U, "SECONDARY_ON_MEDIA", 11);
        A0D = c29v12;
        C29V c29v13 = new C29V(EnumC41031qn.A29, "SEGMENTEDCONTROL_ACTIVE", 12);
        A0E = c29v13;
        C29V c29v14 = new C29V(EnumC41031qn.A2A, "SEGMENTEDCONTROL_INACTIVE", 13);
        A0F = c29v14;
        C29V c29v15 = new C29V(EnumC41031qn.A2V, "WHITE", 14);
        A0G = c29v15;
        C29V[] c29vArr = {c29v, c29v2, c29v3, c29v4, c29v5, c29v6, c29v7, c29v8, c29v9, c29v10, c29v11, c29v12, c29v13, c29v14, c29v15};
        A01 = c29vArr;
        A00 = AbstractC269016z.A00(c29vArr);
    }

    public C29V(EnumC41031qn enumC41031qn, String str, int i) {
        super(str, i);
        this.dspUsageColor = enumC41031qn;
    }

    public static C29V valueOf(String str) {
        return (C29V) Enum.valueOf(C29V.class, str);
    }

    public static C29V[] values() {
        return (C29V[]) A01.clone();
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
