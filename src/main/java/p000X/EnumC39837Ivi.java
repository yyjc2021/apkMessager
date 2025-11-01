package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.Ivi */
/* loaded from: classes8.dex */
public final class EnumC39837Ivi extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39837Ivi[] A01;
    public static final EnumC39837Ivi A02;
    public static final EnumC39837Ivi A03;
    public static final EnumC39837Ivi A04;
    public static final EnumC39837Ivi A05;
    public static final EnumC39837Ivi A06;
    public static final EnumC39837Ivi A07;
    public static final EnumC39837Ivi A08;

    static {
        EnumC39837Ivi enumC39837Ivi = new EnumC39837Ivi("GlimmerMinOpacity", 0);
        A03 = enumC39837Ivi;
        EnumC39837Ivi enumC39837Ivi2 = new EnumC39837Ivi("GlimmerMaxOpacity", 1);
        A02 = enumC39837Ivi2;
        EnumC39837Ivi enumC39837Ivi3 = new EnumC39837Ivi("SuggestionsOverlayImagineText", 2);
        A08 = enumC39837Ivi3;
        EnumC39837Ivi enumC39837Ivi4 = new EnumC39837Ivi("ShimmerHighlightColorOpacity", 3);
        A07 = enumC39837Ivi4;
        EnumC39837Ivi enumC39837Ivi5 = new EnumC39837Ivi("ShimmerBaseColorOpacity", 4);
        A04 = enumC39837Ivi5;
        EnumC39837Ivi enumC39837Ivi6 = new EnumC39837Ivi("ShimmerGradientDropOff", 5);
        A05 = enumC39837Ivi6;
        EnumC39837Ivi enumC39837Ivi7 = new EnumC39837Ivi("ShimmerGradientOverlayDropOff", 6);
        A06 = enumC39837Ivi7;
        EnumC39837Ivi[] enumC39837IviArr = {enumC39837Ivi, enumC39837Ivi2, enumC39837Ivi3, enumC39837Ivi4, enumC39837Ivi5, enumC39837Ivi6, enumC39837Ivi7, new EnumC39837Ivi("CoreUXPlannerStepActionNotCompletedOpacity", 7)};
        A01 = enumC39837IviArr;
        A00 = AbstractC269016z.A00(enumC39837IviArr);
    }

    public EnumC39837Ivi(String str, int i) {
        super(str, i);
    }

    public static EnumC39837Ivi valueOf(String str) {
        return (EnumC39837Ivi) Enum.valueOf(EnumC39837Ivi.class, str);
    }

    public static EnumC39837Ivi[] values() {
        return (EnumC39837Ivi[]) A01.clone();
    }
}
