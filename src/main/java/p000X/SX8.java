package p000X;

import java.util.Map;

/* loaded from: classes11.dex */
public final class SX8 extends Enum {
    public static final Map A00;
    public static final Map A01;
    public static final /* synthetic */ SX8[] A02;
    public final String[] otherEncodingNames;
    public final int[] values;
    SX8 EF30;
    SX8 EF29;
    SX8 EF28;
    SX8 EF27;
    SX8 EF26;
    SX8 EF25;
    SX8 EF24;
    SX8 EF23;
    SX8 EF22;
    SX8 EF21;
    SX8 EF20;
    SX8 EF19;
    SX8 EF18;
    SX8 EF17;
    SX8 EF16;
    SX8 EF14;
    SX8 EF13;
    SX8 EF12;
    SX8 EF11;
    SX8 EF10;
    SX8 EF9;
    SX8 EF8;
    SX8 EF7;
    SX8 EF424;

    static {
        SX8 sx8 = new SX8("Cp437", new int[]{0, 2}, new String[0], 0);
        SX8 sx82 = new SX8("ISO8859_1", new int[]{1, 3}, new String[]{"ISO-8859-1"}, 1);
        SX8 sx83 = new SX8(2, 4, "ISO8859_2", "ISO-8859-2");
        SX8 sx84 = new SX8(3, 5, "ISO8859_3", "ISO-8859-3");
        SX8 sx85 = new SX8(4, 6, "ISO8859_4", "ISO-8859-4");
        SX8 sx86 = new SX8(5, 7, "ISO8859_5", "ISO-8859-5");
        SX8 sx87 = new SX8(6, 8, "ISO8859_6", "ISO-8859-6");
        SX8 sx88 = new SX8(7, 9, "ISO8859_7", "ISO-8859-7");
        SX8 sx89 = new SX8(8, 10, "ISO8859_8", "ISO-8859-8");
        SX8 sx810 = new SX8(9, 11, "ISO8859_9", "ISO-8859-9");
        SX8 sx811 = new SX8(10, 12, "ISO8859_10", "ISO-8859-10");
        SX8 sx812 = new SX8(11, 13, "ISO8859_11", "ISO-8859-11");
        SX8 sx813 = new SX8(12, 15, "ISO8859_13", "ISO-8859-13");
        SX8 sx814 = new SX8(13, 16, "ISO8859_14", "ISO-8859-14");
        SX8 sx815 = new SX8(14, 17, "ISO8859_15", "ISO-8859-15");
        SX8 sx816 = new SX8(15, 18, "ISO8859_16", "ISO-8859-16");
        SX8 sx817 = new SX8(16, 20, "SJIS", "Shift_JIS");
        SX8 sx818 = new SX8(17, 21, "Cp1250", "windows-1250");
        SX8 sx819 = new SX8(18, 22, "Cp1251", "windows-1251");
        SX8 sx820 = new SX8(19, 23, "Cp1252", "windows-1252");
        SX8 sx821 = new SX8(20, 24, "Cp1256", "windows-1256");
        SX8 sx822 = new SX8(21, 25, "UnicodeBigUnmarked", "UTF-16BE", "UnicodeBig");
        SX8 sx823 = new SX8(22, 26, "UTF8", "UTF-8");
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = 27;
        iArrA1Z[1] = 170;
        A02 = new SX8[]{sx8, sx82, sx83, sx84, sx85, sx86, sx87, sx88, sx89, sx810, sx811, sx812, sx813, sx814, sx815, sx816, sx817, sx818, sx819, sx820, sx821, sx822, sx823, new SX8("ASCII", iArrA1Z, new String[]{"US-ASCII"}, 23), new SX8("Big5", new int[]{28}, new String[0], 24), new SX8(25, 29, "GB18030", "GB2312", "EUC_CN", "GBK"), new SX8(26, 30, "EUC_KR", "EUC-KR")};
        A01 = AnonymousClass001.A0w();
        A00 = AnonymousClass001.A0w();
        for (SX8 sx824 : values()) {
            for (int i : sx824.values) {
                C18N.A1M(sx824, A01, i);
            }
            A00.put(sx824.name(), sx824);
            for (String str : sx824.otherEncodingNames) {
                A00.put(str, sx824);
            }
        }
    }

    public SX8(int i, int i2, String str, String... strArr) {
        super(str, i);
        this.values = new int[]{i2};
        this.otherEncodingNames = strArr;
    }

    public static SX8 valueOf(String str) {
        return (SX8) Enum.valueOf(SX8.class, str);
    }

    public static SX8[] values() {
        return (SX8[]) A02.clone();
    }

    public SX8(String str, int[] iArr, String[] strArr, int i) {
        super(str, i);
        this.values = iArr;
        this.otherEncodingNames = strArr;
    }
}
