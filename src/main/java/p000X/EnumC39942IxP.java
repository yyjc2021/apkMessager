package p000X;

import android.view.animation.Interpolator;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39942IxP {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39942IxP[] A01;
    public static final EnumC39942IxP A02;
    public static final EnumC39942IxP A03;
    public final int duration;
    public final int endValue;
    public final Interpolator interpolator;
    public final int startValue;

    static {
        EnumC40022Iym enumC40022Iym = EnumC40022Iym.A04;
        int iA00 = enumC40022Iym.A00(null);
        EnumC40022Iym enumC40022Iym2 = EnumC40022Iym.A0O;
        A02 = new EnumC39942IxP(EnumC39907Iwq.A08.value, "FLOAT_IN", 0, iA00, enumC40022Iym2.A00(null), JCN.A00(C0RG.A01));
        EnumC39942IxP enumC39942IxP = new EnumC39942IxP(EnumC39907Iwq.A09.value, "FLOAT_OUT", 1, enumC40022Iym2.A00(null), enumC40022Iym.A00(null), JCN.A00(C0RG.A0C));
        A03 = enumC39942IxP;
        EnumC39942IxP[] enumC39942IxPArr = {A02, enumC39942IxP};
        A01 = enumC39942IxPArr;
        A00 = AbstractC269016z.A00(enumC39942IxPArr);
    }

    public EnumC39942IxP(Interpolator interpolator, String str, int i, int i2, int i3, int i4) {
        this.startValue = i2;
        this.endValue = i3;
        this.duration = i4;
        this.interpolator = interpolator;
    }

    public static EnumC39942IxP valueOf(String str) {
        return (EnumC39942IxP) Enum.valueOf(EnumC39942IxP.class, str);
    }

    public static EnumC39942IxP[] values() {
        return (EnumC39942IxP[]) A01.clone();
    }
}
