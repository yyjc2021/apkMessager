package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39815IvM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39815IvM[] A01;
    public static final EnumC39815IvM A02;
    public static final EnumC39815IvM A03;
    public static final EnumC39815IvM A04;
    public static final EnumC39815IvM A05;
    public static final EnumC39815IvM A06;

    static {
        EnumC39815IvM enumC39815IvM = new EnumC39815IvM("SWIPE_AWAY", 0);
        A05 = enumC39815IvM;
        EnumC39815IvM enumC39815IvM2 = new EnumC39815IvM("BACK_BUTTON", 1);
        A03 = enumC39815IvM2;
        EnumC39815IvM enumC39815IvM3 = new EnumC39815IvM("TOUCH_OUTSIDE", 2);
        A06 = enumC39815IvM3;
        EnumC39815IvM enumC39815IvM4 = new EnumC39815IvM("ACCESSIBILITY_ACTION", 3);
        A02 = enumC39815IvM4;
        EnumC39815IvM enumC39815IvM5 = new EnumC39815IvM("OTHER", 4);
        A04 = enumC39815IvM5;
        EnumC39815IvM[] enumC39815IvMArr = {enumC39815IvM, enumC39815IvM2, enumC39815IvM3, enumC39815IvM4, enumC39815IvM5};
        A01 = enumC39815IvMArr;
        A00 = AbstractC269016z.A00(enumC39815IvMArr);
    }

    public EnumC39815IvM(String str, int i) {
    }

    public static EnumC39815IvM valueOf(String str) {
        return (EnumC39815IvM) Enum.valueOf(EnumC39815IvM.class, str);
    }

    public static EnumC39815IvM[] values() {
        return (EnumC39815IvM[]) A01.clone();
    }
}
