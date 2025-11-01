package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.IvI */
/* loaded from: classes8.dex */
public final class EnumC39811IvI extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39811IvI[] A01;
    public static final EnumC39811IvI A02;
    public static final EnumC39811IvI A03;
    public static final EnumC39811IvI A04;
    public static final EnumC39811IvI A05;

    static {
        EnumC39811IvI enumC39811IvI = new EnumC39811IvI("TEXT_ONLY", 0);
        A05 = enumC39811IvI;
        EnumC39811IvI enumC39811IvI2 = new EnumC39811IvI("IMAGE_WITH_TEXT", 1);
        A03 = enumC39811IvI2;
        EnumC39811IvI enumC39811IvI3 = new EnumC39811IvI("CAMERA_ROLL_IMAGES", 2);
        A02 = enumC39811IvI3;
        EnumC39811IvI enumC39811IvI4 = new EnumC39811IvI("IMAGINE_USER_UPLOADED_IMAGE", 3);
        A04 = enumC39811IvI4;
        EnumC39811IvI[] enumC39811IvIArr = {enumC39811IvI, enumC39811IvI2, enumC39811IvI3, enumC39811IvI4, new EnumC39811IvI("PROMPT_TO_ANIMATE", 4)};
        A01 = enumC39811IvIArr;
        A00 = AbstractC269016z.A00(enumC39811IvIArr);
    }

    public EnumC39811IvI(String str, int i) {
        super(str, i);
    }

    public static EnumC39811IvI valueOf(String str) {
        return (EnumC39811IvI) Enum.valueOf(EnumC39811IvI.class, str);
    }

    public static EnumC39811IvI[] values() {
        return (EnumC39811IvI[]) A01.clone();
    }
}
