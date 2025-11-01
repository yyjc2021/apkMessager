package p000X;

import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.enums.EnumEntries;

/* renamed from: X.Ix5 */
/* loaded from: classes8.dex */
public final class EnumC39922Ix5 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39922Ix5[] A01;
    public static final EnumC39922Ix5 A02;
    public static final EnumC39922Ix5 A03;
    public static final EnumC39922Ix5 A04;
    public static final EnumC39922Ix5 A05;
    public final int style;
    public final int weight;

    static {
        EnumC39922Ix5 enumC39922Ix5 = new EnumC39922Ix5("LIGHT", 0, 0, MapboxConstants.ANIMATION_DURATION);
        A03 = enumC39922Ix5;
        EnumC39922Ix5 enumC39922Ix52 = new EnumC39922Ix5("REGULAR", 1, 0, 400);
        A05 = enumC39922Ix52;
        EnumC39922Ix5 enumC39922Ix53 = new EnumC39922Ix5("MEDIUM", 2, 0, 500);
        A04 = enumC39922Ix53;
        EnumC39922Ix5 enumC39922Ix54 = new EnumC39922Ix5("BOLD", 3, 1, 700);
        A02 = enumC39922Ix54;
        EnumC39922Ix5[] enumC39922Ix5Arr = {enumC39922Ix5, enumC39922Ix52, enumC39922Ix53, enumC39922Ix54};
        A01 = enumC39922Ix5Arr;
        A00 = AbstractC269016z.A00(enumC39922Ix5Arr);
    }

    public EnumC39922Ix5(String str, int i, int i2, int i3) {
        super(str, i);
        this.style = i2;
        this.weight = i3;
    }

    public static EnumC39922Ix5 valueOf(String str) {
        return (EnumC39922Ix5) Enum.valueOf(EnumC39922Ix5.class, str);
    }

    public static EnumC39922Ix5[] values() {
        return (EnumC39922Ix5[]) A01.clone();
    }
}
