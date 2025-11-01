package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.4le */
/* loaded from: classes4.dex */
public final class EnumC99964le extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC99964le[] A01;
    public static final EnumC99964le A02;
    public static final EnumC99964le A03;
    public static final EnumC99964le A04;
    public static final EnumC99964le A05;
    public final String tag;

    static {
        EnumC99964le enumC99964le = new EnumC99964le("WEIGHT", 0, "wght");
        A04 = enumC99964le;
        EnumC99964le enumC99964le2 = new EnumC99964le("WIDTH", 1, "wdth");
        A05 = enumC99964le2;
        EnumC99964le enumC99964le3 = new EnumC99964le("SLANT", 2, "slnt");
        A03 = enumC99964le3;
        EnumC99964le enumC99964le4 = new EnumC99964le("ITALIC", 3, "ital");
        A02 = enumC99964le4;
        EnumC99964le[] enumC99964leArr = {enumC99964le, enumC99964le2, enumC99964le3, enumC99964le4, new EnumC99964le("OPTICAL_SIZE", 4, "opsz")};
        A01 = enumC99964leArr;
        A00 = AbstractC269016z.A00(enumC99964leArr);
    }

    public EnumC99964le(String str, int i, String str2) {
        super(str, i);
        this.tag = str2;
    }

    public static EnumC99964le valueOf(String str) {
        return (EnumC99964le) Enum.valueOf(EnumC99964le.class, str);
    }

    public static EnumC99964le[] values() {
        return (EnumC99964le[]) A01.clone();
    }
}
