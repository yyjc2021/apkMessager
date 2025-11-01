package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.IvA */
/* loaded from: classes8.dex */
public final class EnumC39803IvA extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39803IvA[] A01;
    public static final EnumC39803IvA A02;
    public static final EnumC39803IvA A03;
    public static final EnumC39803IvA A04;
    public static final EnumC39803IvA A05;

    static {
        EnumC39803IvA enumC39803IvA = new EnumC39803IvA("INLINE_SOUND_TOGGLE", 0);
        A03 = enumC39803IvA;
        EnumC39803IvA enumC39803IvA2 = new EnumC39803IvA("VIDEO_PLUGIN", 1);
        A05 = enumC39803IvA2;
        EnumC39803IvA enumC39803IvA3 = new EnumC39803IvA("PLAY_ICON", 2);
        A04 = enumC39803IvA3;
        EnumC39803IvA enumC39803IvA4 = new EnumC39803IvA("INELIGIBLE", 3);
        A02 = enumC39803IvA4;
        EnumC39803IvA[] enumC39803IvAArr = {enumC39803IvA, enumC39803IvA2, enumC39803IvA3, enumC39803IvA4};
        A01 = enumC39803IvAArr;
        A00 = AbstractC269016z.A00(enumC39803IvAArr);
    }

    public EnumC39803IvA(String str, int i) {
        super(str, i);
    }

    public static EnumC39803IvA valueOf(String str) {
        return (EnumC39803IvA) Enum.valueOf(EnumC39803IvA.class, str);
    }

    public static EnumC39803IvA[] values() {
        return (EnumC39803IvA[]) A01.clone();
    }
}
