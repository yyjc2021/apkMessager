package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC44601xd implements U9Q {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC44601xd[] A01;
    public static final EnumC44601xd A02;

    @Deprecated(level = EnumC12680ac.A04, message = "This token is not compliant with Accessibility and color contrast standards, and has been deprecated. Please select a different token using our migration guide here: https://www.internalfb.com/intern/wiki/?fbid=1044767683665601")
    public static final EnumC44601xd A03;

    @Deprecated(level = EnumC12680ac.A04, message = "This token is not compliant with Accessibility and color contrast standards, and has been deprecated. Please select a different token using our migration guide here: https://www.internalfb.com/intern/wiki/?fbid=1044767683665601")
    public static final EnumC44601xd A04;
    public static final EnumC44601xd A05;
    public static final EnumC44601xd A06;
    public static final EnumC44601xd A07;

    @Deprecated(level = EnumC12680ac.A04, message = "This token is not compliant with Accessibility and color contrast standards, and has been deprecated. Please select a different token using our migration guide here: https://www.internalfb.com/intern/wiki/?fbid=1044767683665601")
    public static final EnumC44601xd A08;
    public static final EnumC44601xd A09;
    public static final EnumC44601xd A0A;
    public static final EnumC44601xd A0B;
    public static final EnumC44601xd A0C;
    public static final EnumC44601xd A0D;
    public final EnumC41031qn dspUsageColor;

    static {
        EnumC44601xd enumC44601xd = new EnumC44601xd(EnumC41031qn.A0d, "DESTRUCTIVE_BUTTON_ENABLED", 0);
        A02 = enumC44601xd;
        EnumC44601xd enumC44601xd2 = new EnumC44601xd(EnumC41031qn.A0e, "DISABLED_BUTTON", 1);
        A03 = enumC44601xd2;
        EnumC44601xd enumC44601xd3 = new EnumC44601xd(EnumC41031qn.A0h, "MEDIA_BUTTON_TOGGLED", 2);
        A04 = enumC44601xd3;
        EnumC44601xd enumC44601xd4 = new EnumC44601xd(EnumC41031qn.A0j, "PRIMARY_BUTTON_DEEMPHASIZED", 3);
        A05 = enumC44601xd4;
        EnumC44601xd enumC44601xd5 = new EnumC44601xd(EnumC41031qn.A0i, "PRIMARY_BUTTON_ENABLED", 4);
        A06 = enumC44601xd5;
        EnumC44601xd enumC44601xd6 = new EnumC44601xd(EnumC41031qn.A0k, "PRIMARY_BUTTON_ON_MEDIA", 5);
        A07 = enumC44601xd6;
        EnumC44601xd enumC44601xd7 = new EnumC44601xd(EnumC41031qn.A0l, "PRIMARY_BUTTON_PRESSED", 6);
        A08 = enumC44601xd7;
        EnumC44601xd enumC44601xd8 = new EnumC44601xd(EnumC41031qn.A0m, "SECONDARY_BUTTON_ENABLED", 7);
        A09 = enumC44601xd8;
        EnumC44601xd enumC44601xd9 = new EnumC44601xd(EnumC41031qn.A0n, "SECONDARY_BUTTON_ON_CARD", 8);
        A0A = enumC44601xd9;
        EnumC44601xd enumC44601xd10 = new EnumC44601xd(EnumC41031qn.A0o, "SECONDARY_BUTTON_ON_MEDIA", 9);
        A0B = enumC44601xd10;
        EnumC44601xd enumC44601xd11 = new EnumC44601xd(EnumC41031qn.A0p, "SECONDARY_BUTTON_SELECTED", 10);
        A0C = enumC44601xd11;
        EnumC44601xd enumC44601xd12 = new EnumC44601xd(EnumC41031qn.A0q, "XMA_BUTTON_ENABLED", 11);
        A0D = enumC44601xd12;
        EnumC44601xd[] enumC44601xdArr = {enumC44601xd, enumC44601xd2, enumC44601xd3, enumC44601xd4, enumC44601xd5, enumC44601xd6, enumC44601xd7, enumC44601xd8, enumC44601xd9, enumC44601xd10, enumC44601xd11, enumC44601xd12};
        A01 = enumC44601xdArr;
        A00 = AbstractC269016z.A00(enumC44601xdArr);
    }

    public EnumC44601xd(EnumC41031qn enumC41031qn, String str, int i) {
        this.dspUsageColor = enumC41031qn;
    }

    public static EnumC44601xd valueOf(String str) {
        return (EnumC44601xd) Enum.valueOf(EnumC44601xd.class, str);
    }

    public static EnumC44601xd[] values() {
        return (EnumC44601xd[]) A01.clone();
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
