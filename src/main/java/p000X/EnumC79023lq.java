package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC79023lq {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC79023lq[] A01;
    public static final EnumC79023lq A02;
    public static final EnumC79023lq A03;
    public static final EnumC79023lq A04;
    public static final EnumC79023lq A05;
    public static final EnumC79023lq A06;
    public static final EnumC79023lq A07;
    public static final EnumC79023lq A08;
    public final C2JK iconSize;
    public final EnumC34131dQ m4IconGlyph;
    public final EnumC34141dR m4MIGButtonIconName;

    static {
        EnumC34141dR enumC34141dR = EnumC34141dR.A2h;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5X;
        C2JK c2jk = C2JK.SIZE_36;
        EnumC79023lq enumC79023lq = new EnumC79023lq(enumC34141dR, c2jk, enumC34131dQ, "CALL", 0);
        A02 = enumC79023lq;
        EnumC79023lq enumC79023lq2 = new EnumC79023lq(enumC34141dR, c2jk, enumC34131dQ, "MISSED_CALL", 1);
        A07 = enumC79023lq2;
        EnumC79023lq enumC79023lq3 = new EnumC79023lq(EnumC34141dR.A1h, c2jk, EnumC34131dQ.A3r, "GAMES", 2);
        A04 = enumC79023lq3;
        EnumC34141dR enumC34141dR2 = EnumC34141dR.A0i;
        EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A1U;
        EnumC79023lq enumC79023lq4 = new EnumC79023lq(enumC34141dR2, c2jk, enumC34131dQ2, "VIDEO", 3);
        A08 = enumC79023lq4;
        EnumC79023lq enumC79023lq5 = new EnumC79023lq(enumC34141dR2, c2jk, enumC34131dQ2, "JOIN_VIDEO", 4);
        A06 = enumC79023lq5;
        EnumC79023lq enumC79023lq6 = new EnumC79023lq(enumC34141dR, c2jk, enumC34131dQ, "JOIN_AUDIO", 5);
        A05 = enumC79023lq6;
        EnumC79023lq enumC79023lq7 = new EnumC79023lq(EnumC34141dR.A16, C2JK.SIZE_32, EnumC34131dQ.A2L, "CLOSE", 6);
        A03 = enumC79023lq7;
        EnumC79023lq[] enumC79023lqArr = {enumC79023lq, enumC79023lq2, enumC79023lq3, enumC79023lq4, enumC79023lq5, enumC79023lq6, enumC79023lq7};
        A01 = enumC79023lqArr;
        A00 = AbstractC269016z.A00(enumC79023lqArr);
    }

    public EnumC79023lq(EnumC34141dR enumC34141dR, C2JK c2jk, EnumC34131dQ enumC34131dQ, String str, int i) {
        this.m4MIGButtonIconName = enumC34141dR;
        this.m4IconGlyph = enumC34131dQ;
        this.iconSize = c2jk;
    }

    public static EnumC79023lq valueOf(String str) {
        return (EnumC79023lq) Enum.valueOf(EnumC79023lq.class, str);
    }

    public static EnumC79023lq[] values() {
        return (EnumC79023lq[]) A01.clone();
    }
}
