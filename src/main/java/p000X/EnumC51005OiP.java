package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.OiP, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC51005OiP {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC51005OiP[] A01;
    public static final EnumC51005OiP A02;
    public static final EnumC51005OiP A03;
    public static final EnumC51005OiP A04;

    static {
        EnumC51005OiP enumC51005OiP = new EnumC51005OiP("TIMER_STARTED", 0);
        A03 = enumC51005OiP;
        EnumC51005OiP enumC51005OiP2 = new EnumC51005OiP("EVENT_PUBLISHED", 1);
        A02 = enumC51005OiP2;
        EnumC51005OiP enumC51005OiP3 = new EnumC51005OiP("UNKNOWN_OR_UNSET", 2);
        A04 = enumC51005OiP3;
        EnumC51005OiP[] enumC51005OiPArr = {enumC51005OiP, enumC51005OiP2, enumC51005OiP3};
        A01 = enumC51005OiPArr;
        A00 = AbstractC269016z.A00(enumC51005OiPArr);
    }

    public EnumC51005OiP(String str, int i) {
    }

    public static EnumC51005OiP valueOf(String str) {
        return (EnumC51005OiP) Enum.valueOf(EnumC51005OiP.class, str);
    }

    public static EnumC51005OiP[] values() {
        return (EnumC51005OiP[]) A01.clone();
    }
}
