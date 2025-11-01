package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.Iwv */
/* loaded from: classes8.dex */
public final class EnumC39912Iwv extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39912Iwv[] A01;
    public static final EnumC39912Iwv A02;
    public static final EnumC39912Iwv A03;
    public final C28u alignSelf;
    public final float flexGrow;

    static {
        EnumC39912Iwv enumC39912Iwv = new EnumC39912Iwv(C28u.STRETCH, "FLEXIBLE", 1.0f, 0);
        A03 = enumC39912Iwv;
        EnumC39912Iwv enumC39912Iwv2 = new EnumC39912Iwv(C28u.CENTER, "CONSTRAINED", 0.0f, 1);
        A02 = enumC39912Iwv2;
        EnumC39912Iwv[] enumC39912IwvArr = {enumC39912Iwv, enumC39912Iwv2};
        A01 = enumC39912IwvArr;
        A00 = AbstractC269016z.A00(enumC39912IwvArr);
    }

    public EnumC39912Iwv(C28u c28u, String str, float f, int i) {
        super(str, i);
        this.alignSelf = c28u;
        this.flexGrow = f;
    }

    public static EnumC39912Iwv valueOf(String str) {
        return (EnumC39912Iwv) Enum.valueOf(EnumC39912Iwv.class, str);
    }

    public static EnumC39912Iwv[] values() {
        return (EnumC39912Iwv[]) A01.clone();
    }
}
