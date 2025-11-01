package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1dP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC34121dP {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC34121dP[] A01;
    public static final EnumC34121dP A02;
    public static final EnumC34121dP A03;
    public static final EnumC34121dP A04;
    public static final EnumC34121dP A05;
    public static final EnumC34121dP A06;
    public final EnumC34141dR buttonIconName;
    public final int contentDescriptionResId;
    public final EnumC34131dQ iconName;

    static {
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4X;
        EnumC34141dR enumC34141dR = EnumC34141dR.A1v;
        EnumC34121dP enumC34121dP = new EnumC34121dP(enumC34141dR, enumC34131dQ, "NONE", 0, -1);
        A06 = enumC34121dP;
        EnumC34121dP enumC34121dP2 = new EnumC34121dP(enumC34141dR, EnumC34131dQ.A0h, "BACK", 1, 2132019039);
        A02 = enumC34121dP2;
        EnumC34121dP enumC34121dP3 = new EnumC34121dP(enumC34141dR, EnumC34131dQ.A1r, "DOWN", 2, 2132021812);
        A04 = enumC34121dP3;
        EnumC34121dP enumC34121dP4 = new EnumC34121dP(enumC34141dR, EnumC34131dQ.A2J, "CLOSE", 3, 2132020105);
        A03 = enumC34121dP4;
        EnumC34121dP enumC34121dP5 = new EnumC34121dP(EnumC34141dR.A2S, EnumC34131dQ.A5D, "MORE", 4, 2132027021);
        A05 = enumC34121dP5;
        EnumC34121dP[] enumC34121dPArr = {enumC34121dP, enumC34121dP2, enumC34121dP3, enumC34121dP4, enumC34121dP5};
        A01 = enumC34121dPArr;
        A00 = AbstractC269016z.A00(enumC34121dPArr);
    }

    public EnumC34121dP(EnumC34141dR enumC34141dR, EnumC34131dQ enumC34131dQ, String str, int i, int i2) {
        this.contentDescriptionResId = i2;
        this.iconName = enumC34131dQ;
        this.buttonIconName = enumC34141dR;
    }

    public static EnumC34121dP valueOf(String str) {
        return (EnumC34121dP) Enum.valueOf(EnumC34121dP.class, str);
    }

    public static EnumC34121dP[] values() {
        return (EnumC34121dP[]) A01.clone();
    }
}
