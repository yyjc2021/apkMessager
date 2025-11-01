package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Am7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC22467Am7 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC22467Am7[] A01;
    public static final EnumC22467Am7 A02;
    public static final EnumC22467Am7 A03;
    public static final EnumC22467Am7 A04;
    public static final EnumC22467Am7 A05;
    public static final EnumC22467Am7 A06;
    public static final EnumC22467Am7 A07;
    public static final EnumC22467Am7 A08;
    public static final EnumC22467Am7 A09;
    public static final EnumC22467Am7 A0A;
    public final boolean canShowSkip;
    public final boolean isFbpUx;
    public final boolean isHighFrictionRestore;
    public final boolean shouldFinishNuxWhenSkip;

    static {
        EnumC22467Am7 enumC22467Am7 = new EnumC22467Am7("NoEligibleTouchPoint", 0, false, true, true, false);
        A09 = enumC22467Am7;
        EnumC22467Am7 enumC22467Am72 = new EnumC22467Am7("HfRestoreTouchPoint1", 1, true, false, false, false);
        A07 = enumC22467Am72;
        EnumC22467Am7 enumC22467Am73 = new EnumC22467Am7("HfRestoreTouchPoint2", 2, true, true, true, false);
        A08 = enumC22467Am73;
        EnumC22467Am7 enumC22467Am74 = new EnumC22467Am7("RestoreTouchPoint", 3, false, true, true, false);
        A0A = enumC22467Am74;
        EnumC22467Am7 enumC22467Am75 = new EnumC22467Am7("FbpTouchPoint1", 4, true, false, false, true);
        A05 = enumC22467Am75;
        EnumC22467Am7 enumC22467Am76 = new EnumC22467Am7("FbpTouchPoint2", 5, true, true, true, true);
        A06 = enumC22467Am76;
        EnumC22467Am7 enumC22467Am77 = new EnumC22467Am7("FbpFbContentTouchPoint1", 6, true, false, false, true);
        A03 = enumC22467Am77;
        EnumC22467Am7 enumC22467Am78 = new EnumC22467Am7("FbpFbContentTouchPoint2", 7, true, true, true, true);
        A04 = enumC22467Am78;
        EnumC22467Am7 enumC22467Am79 = new EnumC22467Am7("EvergreenSoftblockTouchPoint", 8, false, true, true, false);
        A02 = enumC22467Am79;
        EnumC22467Am7[] enumC22467Am7Arr = {enumC22467Am7, enumC22467Am72, enumC22467Am73, enumC22467Am74, enumC22467Am75, enumC22467Am76, enumC22467Am77, enumC22467Am78, enumC22467Am79};
        A01 = enumC22467Am7Arr;
        A00 = AbstractC269016z.A00(enumC22467Am7Arr);
    }

    public EnumC22467Am7(String str, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.isHighFrictionRestore = z;
        this.canShowSkip = z2;
        this.shouldFinishNuxWhenSkip = z3;
        this.isFbpUx = z4;
    }

    public static EnumC22467Am7 valueOf(String str) {
        return (EnumC22467Am7) Enum.valueOf(EnumC22467Am7.class, str);
    }

    public static EnumC22467Am7[] values() {
        return (EnumC22467Am7[]) A01.clone();
    }
}
