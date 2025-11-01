package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1mE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC38931mE implements C4Hu {
    public static final /* synthetic */ EnumC38931mE[] A00;
    public static final EnumC38931mE A01;
    public static final EnumC38931mE A02;
    public static final EnumC38931mE A03;
    public static final EnumC38931mE A04;
    public static final EnumC38931mE A05;
    public static final EnumC38931mE A06;
    public static final EnumC38931mE A07;
    public static final EnumC38931mE A08;
    public static final EnumC38931mE A09;
    public static final EnumC38931mE A0A;
    public static final EnumC38931mE A0B;
    public static final EnumC38931mE A0C;
    public static final EnumC38931mE A0D;
    public static final EnumC38931mE A0E;
    public static final EnumC38931mE A0F;
    public static final EnumC38931mE A0G;
    public static final EnumC38931mE A0H;
    public static final EnumC38931mE A0I;
    public static final EnumC38931mE A0J;
    public static final EnumC38931mE A0K;
    public static final EnumC38931mE A0L;
    public static final EnumC38931mE A0M;
    public static final EnumC38931mE A0N;
    public static final EnumC38931mE A0O;
    public static final EnumC38931mE A0P;
    public static final EnumC38931mE A0Q;
    public static final EnumC38931mE A0R;
    public final boolean _defaultState;
    public final int _mask = 1 << ordinal();

    static {
        EnumC38931mE enumC38931mE = new EnumC38931mE("USE_BIG_DECIMAL_FOR_FLOATS", 0, false);
        A0N = enumC38931mE;
        EnumC38931mE enumC38931mE2 = new EnumC38931mE("USE_BIG_INTEGER_FOR_INTS", 1, false);
        A0O = enumC38931mE2;
        EnumC38931mE enumC38931mE3 = new EnumC38931mE("USE_LONG_FOR_INTS", 2, false);
        A0Q = enumC38931mE3;
        EnumC38931mE enumC38931mE4 = new EnumC38931mE("USE_JAVA_ARRAY_FOR_JSON_ARRAY", 3, false);
        A0P = enumC38931mE4;
        EnumC38931mE enumC38931mE5 = new EnumC38931mE("FAIL_ON_UNKNOWN_PROPERTIES", 4, true);
        A0G = enumC38931mE5;
        EnumC38931mE enumC38931mE6 = new EnumC38931mE("FAIL_ON_NULL_FOR_PRIMITIVES", 5, false);
        A0B = enumC38931mE6;
        EnumC38931mE enumC38931mE7 = new EnumC38931mE("FAIL_ON_NUMBERS_FOR_ENUMS", 6, false);
        A0C = enumC38931mE7;
        EnumC38931mE enumC38931mE8 = new EnumC38931mE("FAIL_ON_INVALID_SUBTYPE", 7, true);
        A07 = enumC38931mE8;
        EnumC38931mE enumC38931mE9 = new EnumC38931mE("FAIL_ON_READING_DUP_TREE_KEY", 8, false);
        A0D = enumC38931mE9;
        EnumC38931mE enumC38931mE10 = new EnumC38931mE("FAIL_ON_IGNORED_PROPERTIES", 9, false);
        A06 = enumC38931mE10;
        EnumC38931mE enumC38931mE11 = new EnumC38931mE("FAIL_ON_UNRESOLVED_OBJECT_IDS", 10, true);
        A0H = enumC38931mE11;
        EnumC38931mE enumC38931mE12 = new EnumC38931mE("FAIL_ON_MISSING_CREATOR_PROPERTIES", 11, false);
        A08 = enumC38931mE12;
        EnumC38931mE enumC38931mE13 = new EnumC38931mE("FAIL_ON_NULL_CREATOR_PROPERTIES", 12, false);
        A0A = enumC38931mE13;
        EnumC38931mE enumC38931mE14 = new EnumC38931mE("FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY", 13, true);
        A09 = enumC38931mE14;
        EnumC38931mE enumC38931mE15 = new EnumC38931mE("FAIL_ON_TRAILING_TOKENS", 14, false);
        A0E = enumC38931mE15;
        EnumC38931mE enumC38931mE16 = new EnumC38931mE("WRAP_EXCEPTIONS", 15, true);
        A0R = enumC38931mE16;
        EnumC38931mE enumC38931mE17 = new EnumC38931mE("FAIL_ON_UNEXPECTED_VIEW_PROPERTIES", 16, false);
        A0F = enumC38931mE17;
        EnumC38931mE enumC38931mE18 = new EnumC38931mE("ACCEPT_SINGLE_VALUE_AS_ARRAY", 17, false);
        A04 = enumC38931mE18;
        EnumC38931mE enumC38931mE19 = new EnumC38931mE("UNWRAP_SINGLE_VALUE_ARRAYS", 18, false);
        A0M = enumC38931mE19;
        EnumC38931mE enumC38931mE20 = new EnumC38931mE("UNWRAP_ROOT_VALUE", 19, false);
        A0L = enumC38931mE20;
        EnumC38931mE enumC38931mE21 = new EnumC38931mE("ACCEPT_EMPTY_STRING_AS_NULL_OBJECT", 20, false);
        A02 = enumC38931mE21;
        EnumC38931mE enumC38931mE22 = new EnumC38931mE("ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT", 21, false);
        A01 = enumC38931mE22;
        EnumC38931mE enumC38931mE23 = new EnumC38931mE("ACCEPT_FLOAT_AS_INT", 22, true);
        A03 = enumC38931mE23;
        EnumC38931mE enumC38931mE24 = new EnumC38931mE("READ_ENUMS_USING_TO_STRING", 23, false);
        A0I = enumC38931mE24;
        EnumC38931mE enumC38931mE25 = new EnumC38931mE("READ_UNKNOWN_ENUM_VALUES_AS_NULL", 24, false);
        A0J = enumC38931mE25;
        EnumC38931mE enumC38931mE26 = new EnumC38931mE("READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE", 25, false);
        A0K = enumC38931mE26;
        EnumC38931mE enumC38931mE27 = new EnumC38931mE("READ_DATE_TIMESTAMPS_AS_NANOSECONDS", 26, true);
        EnumC38931mE enumC38931mE28 = new EnumC38931mE("ADJUST_DATES_TO_CONTEXT_TIME_ZONE", 27, true);
        EnumC38931mE enumC38931mE29 = new EnumC38931mE("EAGER_DESERIALIZER_FETCH", 28, true);
        A05 = enumC38931mE29;
        EnumC38931mE[] enumC38931mEArr = new EnumC38931mE[29];
        System.arraycopy(new EnumC38931mE[]{enumC38931mE, enumC38931mE2, enumC38931mE3, enumC38931mE4, enumC38931mE5, enumC38931mE6, enumC38931mE7, enumC38931mE8, enumC38931mE9, enumC38931mE10, enumC38931mE11, enumC38931mE12, enumC38931mE13, enumC38931mE14, enumC38931mE15, enumC38931mE16, enumC38931mE17, enumC38931mE18, enumC38931mE19, enumC38931mE20, enumC38931mE21, enumC38931mE22, enumC38931mE23, enumC38931mE24, enumC38931mE25, enumC38931mE26, enumC38931mE27}, 0, enumC38931mEArr, 0, 27);
        System.arraycopy(new EnumC38931mE[]{enumC38931mE28, enumC38931mE29}, 0, enumC38931mEArr, 27, 2);
        A00 = enumC38931mEArr;
    }

    public EnumC38931mE(String str, int i, boolean z) {
        this._defaultState = z;
    }

    public static EnumC38931mE valueOf(String str) {
        return (EnumC38931mE) Enum.valueOf(EnumC38931mE.class, str);
    }

    public static EnumC38931mE[] values() {
        return (EnumC38931mE[]) A00.clone();
    }

    @Override // p000X.C4Hu
    public boolean AQm() {
        return this._defaultState;
    }

    @Override // p000X.C4Hu
    public int Axv() {
        return this._mask;
    }
}
