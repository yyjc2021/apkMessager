package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* renamed from: X.1qm */
/* loaded from: classes2.dex */
public final class EnumC41021qm extends Enum implements U9Q {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC41021qm[] A01;
    public static final EnumC41021qm A02;
    public static final EnumC41021qm A03;
    public static final EnumC41021qm A04;

    @Deprecated(level = EnumC12680ac.A04, message = "This token is not compliant with Accessibility and color contrast standards, and has been deprecated. Please select a different token using our migration guide here: https://www.internalfb.com/intern/wiki/?fbid=1044767683665601")
    public static final EnumC41021qm A05;
    public static final EnumC41021qm A06;

    @Deprecated(level = EnumC12680ac.A04, message = "This token is not compliant with Accessibility and color contrast standards, and has been deprecated. Please select a different token using our migration guide here: https://www.internalfb.com/intern/wiki/?fbid=1044767683665601")
    public static final EnumC41021qm A07;
    public static final EnumC41021qm A08;
    public static final EnumC41021qm A09;
    public static final EnumC41021qm A0A;
    public static final EnumC41021qm A0B;
    public static final EnumC41021qm A0C;
    public static final EnumC41021qm A0D;
    public static final EnumC41021qm A0E;
    public static final EnumC41021qm A0F;
    public static final EnumC41021qm A0G;
    public static final EnumC41021qm A0H;
    public final EnumC41031qn dspUsageColor;

    static {
        EnumC41021qm enumC41021qm = new EnumC41021qm(EnumC41031qn.A0f, "ACCENT_GREEN", 0);
        A02 = enumC41021qm;
        EnumC41021qm enumC41021qm2 = new EnumC41021qm(EnumC41031qn.A03, "BANNER", 1);
        A03 = enumC41021qm2;
        EnumC41021qm enumC41021qm3 = new EnumC41021qm(EnumC41031qn.A04, "CARD", 2);
        A04 = enumC41021qm3;
        EnumC41021qm enumC41021qm4 = new EnumC41021qm(EnumC41031qn.A06, "DISABLED", 3);
        A05 = enumC41021qm4;
        EnumC41021qm enumC41021qm5 = new EnumC41021qm(EnumC41031qn.A07, "ELEVATION", 4);
        A06 = enumC41021qm5;
        EnumC41021qm enumC41021qm6 = new EnumC41021qm(EnumC41031qn.A08, "FILL", 5);
        A07 = enumC41021qm6;
        EnumC41021qm enumC41021qm7 = new EnumC41021qm(EnumC41031qn.A09, "HANDLE", 6);
        A08 = enumC41021qm7;
        EnumC41021qm enumC41021qm8 = new EnumC41021qm(EnumC41031qn.A0A, "HOVER_OVERLAY", 7);
        A09 = enumC41021qm8;
        EnumC41021qm enumC41021qm9 = new EnumC41021qm(EnumC41031qn.A0B, "LINE", 8);
        A0A = enumC41021qm9;
        EnumC41021qm enumC41021qm10 = new EnumC41021qm(EnumC41031qn.A0C, "MESSAGE_BUBBLE", 9);
        A0B = enumC41021qm10;
        EnumC41021qm enumC41021qm11 = new EnumC41021qm(EnumC41031qn.A0D, "PRESSED_OVERLAY", 10);
        A0C = enumC41021qm11;
        EnumC41021qm enumC41021qm12 = new EnumC41021qm(EnumC41031qn.A0F, "PRIMARY_UI", 11);
        A0D = enumC41021qm12;
        EnumC41021qm enumC41021qm13 = new EnumC41021qm(EnumC41031qn.A0G, "REPLY_BUBBLE", 12);
        A0E = enumC41021qm13;
        EnumC41021qm enumC41021qm14 = new EnumC41021qm(EnumC41031qn.A0H, "SCRIM", 13);
        A0F = enumC41021qm14;
        EnumC41021qm enumC41021qm15 = new EnumC41021qm(EnumC41031qn.A0I, "SELECTED", 14);
        A0G = enumC41021qm15;
        EnumC41021qm enumC41021qm16 = new EnumC41021qm(EnumC41031qn.A0J, "SURFACE", 15);
        A0H = enumC41021qm16;
        EnumC41021qm[] enumC41021qmArr = {enumC41021qm, enumC41021qm2, enumC41021qm3, enumC41021qm4, enumC41021qm5, enumC41021qm6, enumC41021qm7, enumC41021qm8, enumC41021qm9, enumC41021qm10, enumC41021qm11, enumC41021qm12, enumC41021qm13, enumC41021qm14, enumC41021qm15, enumC41021qm16};
        A01 = enumC41021qmArr;
        A00 = AbstractC269016z.A00(enumC41021qmArr);
    }

    public EnumC41021qm(EnumC41031qn enumC41031qn, String str, int i) {
        super(str, i);
        this.dspUsageColor = enumC41031qn;
    }

    public static EnumC41021qm valueOf(String str) {
        return (EnumC41021qm) Enum.valueOf(EnumC41021qm.class, str);
    }

    public static EnumC41021qm[] values() {
        return (EnumC41021qm[]) A01.clone();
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
