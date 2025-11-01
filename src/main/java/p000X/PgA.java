package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PgA {
    public static final /* synthetic */ PgA[] A00;
    public static final PgA A01;
    public static final PgA A02;
    public final PfJ collection;
    public final Class elementType;

    /* renamed from: id */
    public final int f3126id;
    public final Pg5 javaType;
    public final boolean primitiveScalar;

    static {
        PfJ pfJ = PfJ.SCALAR;
        Pg5 pg5 = Pg5.A03;
        PgA pgAA00 = A00(pfJ, pg5, "DOUBLE", 0);
        Pg5 pg52 = Pg5.A05;
        PgA pgAA002 = A00(pfJ, pg52, "FLOAT", 1);
        Pg5 pg53 = Pg5.A07;
        PgA pgAA003 = A00(pfJ, pg53, "INT64", 2);
        PgA pgAA004 = A00(pfJ, pg53, "UINT64", 3);
        Pg5 pg54 = Pg5.A06;
        PgA pgAA005 = A00(pfJ, pg54, "INT32", 4);
        PgA pgAA006 = A00(pfJ, pg53, "FIXED64", 5);
        PgA pgAA007 = A00(pfJ, pg54, "FIXED32", 6);
        Pg5 pg55 = Pg5.A01;
        PgA pgAA008 = A00(pfJ, pg55, "BOOL", 7);
        Pg5 pg56 = Pg5.A09;
        PgA pgAA009 = A00(pfJ, pg56, "STRING", 8);
        Pg5 pg57 = Pg5.A08;
        PgA pgAA0010 = A00(pfJ, pg57, "MESSAGE", 9);
        Pg5 pg58 = Pg5.A02;
        PgA pgAA0011 = A00(pfJ, pg58, "BYTES", 10);
        PgA pgAA0012 = A00(pfJ, pg54, "UINT32", 11);
        Pg5 pg59 = Pg5.A04;
        PgA pgAA0013 = A00(pfJ, pg59, "ENUM", 12);
        PgA pgAA0014 = A00(pfJ, pg54, "SFIXED32", 13);
        PgA pgAA0015 = A00(pfJ, pg53, "SFIXED64", 14);
        PgA pgAA0016 = A00(pfJ, pg54, "SINT32", 15);
        PgA pgAA0017 = A00(pfJ, pg53, "SINT64", 16);
        PgA pgAA0018 = A00(pfJ, pg57, "GROUP", 17);
        PfJ pfJ2 = PfJ.VECTOR;
        PgA pgAA0019 = A00(pfJ2, pg5, "DOUBLE_LIST", 18);
        PgA pgAA0020 = A00(pfJ2, pg52, "FLOAT_LIST", 19);
        PgA pgAA0021 = A00(pfJ2, pg53, "INT64_LIST", 20);
        PgA pgAA0022 = A00(pfJ2, pg53, "UINT64_LIST", 21);
        PgA pgAA0023 = A00(pfJ2, pg54, "INT32_LIST", 22);
        PgA pgAA0024 = A00(pfJ2, pg53, "FIXED64_LIST", 23);
        PgA pgAA0025 = A00(pfJ2, pg54, "FIXED32_LIST", 24);
        PgA pgAA0026 = A00(pfJ2, pg55, "BOOL_LIST", 25);
        PgA pgAA0027 = A00(pfJ2, pg56, "STRING_LIST", 26);
        PgA pgAA0028 = A00(pfJ2, pg57, "MESSAGE_LIST", 27);
        PgA pgAA0029 = A00(pfJ2, pg58, "BYTES_LIST", 28);
        PgA pgAA0030 = A00(pfJ2, pg54, "UINT32_LIST", 29);
        PgA pgAA0031 = A00(pfJ2, pg59, "ENUM_LIST", 30);
        PgA pgAA0032 = A00(pfJ2, pg54, "SFIXED32_LIST", 31);
        PgA pgAA0033 = A00(pfJ2, pg53, "SFIXED64_LIST", 32);
        PgA pgAA0034 = A00(pfJ2, pg54, "SINT32_LIST", 33);
        PgA pgAA0035 = A00(pfJ2, pg53, "SINT64_LIST", 34);
        PfJ pfJ3 = PfJ.PACKED_VECTOR;
        PgA pgAA0036 = A00(pfJ3, pg5, "DOUBLE_LIST_PACKED", 35);
        A01 = pgAA0036;
        PgA pgAA0037 = A00(pfJ3, pg52, "FLOAT_LIST_PACKED", 36);
        PgA pgAA0038 = A00(pfJ3, pg53, "INT64_LIST_PACKED", 37);
        PgA pgAA0039 = A00(pfJ3, pg53, "UINT64_LIST_PACKED", 38);
        PgA pgAA0040 = A00(pfJ3, pg54, "INT32_LIST_PACKED", 39);
        PgA pgAA0041 = A00(pfJ3, pg53, "FIXED64_LIST_PACKED", 40);
        PgA pgAA0042 = A00(pfJ3, pg54, "FIXED32_LIST_PACKED", 41);
        PgA pgAA0043 = A00(pfJ3, pg55, "BOOL_LIST_PACKED", 42);
        PgA pgAA0044 = A00(pfJ3, pg54, "UINT32_LIST_PACKED", 43);
        PgA pgAA0045 = A00(pfJ3, pg59, "ENUM_LIST_PACKED", 44);
        PgA pgAA0046 = A00(pfJ3, pg54, "SFIXED32_LIST_PACKED", 45);
        PgA pgAA0047 = A00(pfJ3, pg53, "SFIXED64_LIST_PACKED", 46);
        PgA pgAA0048 = A00(pfJ3, pg54, "SINT32_LIST_PACKED", 47);
        PgA pgAA0049 = A00(pfJ3, pg53, "SINT64_LIST_PACKED", 48);
        A02 = pgAA0049;
        PgA pgAA0050 = A00(pfJ2, pg57, "GROUP_LIST", 49);
        PgA pgAA0051 = A00(PfJ.MAP, Pg5.A0A, "MAP", 50);
        PgA[] pgAArr = new PgA[51];
        System.arraycopy(new PgA[]{pgAA00, pgAA002, pgAA003, pgAA004, pgAA005, pgAA006, pgAA007, pgAA008, pgAA009, pgAA0010, pgAA0011, pgAA0012, pgAA0013, pgAA0014, pgAA0015, pgAA0016, pgAA0017, pgAA0018, pgAA0019, pgAA0020, pgAA0021, pgAA0022, pgAA0023, pgAA0024, pgAA0025, pgAA0026, pgAA0027}, 0, pgAArr, 0, 27);
        System.arraycopy(new PgA[]{pgAA0028, pgAA0029, pgAA0030, pgAA0031, pgAA0032, pgAA0033, pgAA0034, pgAA0035, pgAA0036, pgAA0037, pgAA0038, pgAA0039, pgAA0040, pgAA0041, pgAA0042, pgAA0043, pgAA0044, pgAA0045, pgAA0046, pgAA0047, pgAA0048, pgAA0049, pgAA0050, pgAA0051}, 0, pgAArr, 27, 24);
        A00 = pgAArr;
        for (int i = 0; i < values().length; i++) {
        }
    }

    public PgA(PfJ $enum$name, Pg5 $enum$ordinal, String id, int collection, int javaType) {
        int iOrdinal;
        this.f3126id = javaType;
        this.collection = $enum$name;
        this.javaType = $enum$ordinal;
        QAK qak = QAK.$redex_init_class;
        int iOrdinal2 = $enum$name.ordinal();
        this.elementType = (iOrdinal2 == 3 || iOrdinal2 == 1) ? $enum$ordinal.boxedType : null;
        this.primitiveScalar = ($enum$name != PfJ.SCALAR || (iOrdinal = $enum$ordinal.ordinal()) == 7 || iOrdinal == 9 || iOrdinal == 6) ? false : true;
    }

    public static PgA A00(PfJ pfJ, Pg5 pg5, String str, int i) {
        return new PgA(pfJ, pg5, str, i, i);
    }

    public static PgA[] values() {
        return (PgA[]) A00.clone();
    }
}
