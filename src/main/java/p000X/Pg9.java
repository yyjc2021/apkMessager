package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pg9 {
    public static final /* synthetic */ Pg9[] A00;
    public static final Pg9 A01;
    public static final Pg9 A02;
    public final PfI collection;
    public final Class elementType;

    /* renamed from: id */
    public final int f3125id;
    public final Pg4 javaType;
    public final boolean primitiveScalar;

    static {
        PfI pfI = PfI.SCALAR;
        Pg4 pg4 = Pg4.A03;
        Pg9 pg9A00 = A00(pfI, pg4, "DOUBLE", 0);
        Pg4 pg42 = Pg4.A05;
        Pg9 pg9A002 = A00(pfI, pg42, "FLOAT", 1);
        Pg4 pg43 = Pg4.A07;
        Pg9 pg9A003 = A00(pfI, pg43, "INT64", 2);
        Pg9 pg9A004 = A00(pfI, pg43, "UINT64", 3);
        Pg4 pg44 = Pg4.A06;
        Pg9 pg9A005 = A00(pfI, pg44, "INT32", 4);
        Pg9 pg9A006 = A00(pfI, pg43, "FIXED64", 5);
        Pg9 pg9A007 = A00(pfI, pg44, "FIXED32", 6);
        Pg4 pg45 = Pg4.A01;
        Pg9 pg9A008 = A00(pfI, pg45, "BOOL", 7);
        Pg4 pg46 = Pg4.A09;
        Pg9 pg9A009 = A00(pfI, pg46, "STRING", 8);
        Pg4 pg47 = Pg4.A08;
        Pg9 pg9A0010 = A00(pfI, pg47, "MESSAGE", 9);
        Pg4 pg48 = Pg4.A02;
        Pg9 pg9A0011 = A00(pfI, pg48, "BYTES", 10);
        Pg9 pg9A0012 = A00(pfI, pg44, "UINT32", 11);
        Pg4 pg49 = Pg4.A04;
        Pg9 pg9A0013 = A00(pfI, pg49, "ENUM", 12);
        Pg9 pg9A0014 = A00(pfI, pg44, "SFIXED32", 13);
        Pg9 pg9A0015 = A00(pfI, pg43, "SFIXED64", 14);
        Pg9 pg9A0016 = A00(pfI, pg44, "SINT32", 15);
        Pg9 pg9A0017 = A00(pfI, pg43, "SINT64", 16);
        Pg9 pg9A0018 = A00(pfI, pg47, "GROUP", 17);
        PfI pfI2 = PfI.VECTOR;
        Pg9 pg9A0019 = A00(pfI2, pg4, "DOUBLE_LIST", 18);
        Pg9 pg9A0020 = A00(pfI2, pg42, "FLOAT_LIST", 19);
        Pg9 pg9A0021 = A00(pfI2, pg43, "INT64_LIST", 20);
        Pg9 pg9A0022 = A00(pfI2, pg43, "UINT64_LIST", 21);
        Pg9 pg9A0023 = A00(pfI2, pg44, "INT32_LIST", 22);
        Pg9 pg9A0024 = A00(pfI2, pg43, "FIXED64_LIST", 23);
        Pg9 pg9A0025 = A00(pfI2, pg44, "FIXED32_LIST", 24);
        Pg9 pg9A0026 = A00(pfI2, pg45, "BOOL_LIST", 25);
        Pg9 pg9A0027 = A00(pfI2, pg46, "STRING_LIST", 26);
        Pg9 pg9A0028 = A00(pfI2, pg47, "MESSAGE_LIST", 27);
        Pg9 pg9A0029 = A00(pfI2, pg48, "BYTES_LIST", 28);
        Pg9 pg9A0030 = A00(pfI2, pg44, "UINT32_LIST", 29);
        Pg9 pg9A0031 = A00(pfI2, pg49, "ENUM_LIST", 30);
        Pg9 pg9A0032 = A00(pfI2, pg44, "SFIXED32_LIST", 31);
        Pg9 pg9A0033 = A00(pfI2, pg43, "SFIXED64_LIST", 32);
        Pg9 pg9A0034 = A00(pfI2, pg44, "SINT32_LIST", 33);
        Pg9 pg9A0035 = A00(pfI2, pg43, "SINT64_LIST", 34);
        PfI pfI3 = PfI.PACKED_VECTOR;
        Pg9 pg9A0036 = A00(pfI3, pg4, "DOUBLE_LIST_PACKED", 35);
        A01 = pg9A0036;
        Pg9 pg9A0037 = A00(pfI3, pg42, "FLOAT_LIST_PACKED", 36);
        Pg9 pg9A0038 = A00(pfI3, pg43, "INT64_LIST_PACKED", 37);
        Pg9 pg9A0039 = A00(pfI3, pg43, "UINT64_LIST_PACKED", 38);
        Pg9 pg9A0040 = A00(pfI3, pg44, "INT32_LIST_PACKED", 39);
        Pg9 pg9A0041 = A00(pfI3, pg43, "FIXED64_LIST_PACKED", 40);
        Pg9 pg9A0042 = A00(pfI3, pg44, "FIXED32_LIST_PACKED", 41);
        Pg9 pg9A0043 = A00(pfI3, pg45, "BOOL_LIST_PACKED", 42);
        Pg9 pg9A0044 = A00(pfI3, pg44, "UINT32_LIST_PACKED", 43);
        Pg9 pg9A0045 = A00(pfI3, pg49, "ENUM_LIST_PACKED", 44);
        Pg9 pg9A0046 = A00(pfI3, pg44, "SFIXED32_LIST_PACKED", 45);
        Pg9 pg9A0047 = A00(pfI3, pg43, "SFIXED64_LIST_PACKED", 46);
        Pg9 pg9A0048 = A00(pfI3, pg44, "SINT32_LIST_PACKED", 47);
        Pg9 pg9A0049 = A00(pfI3, pg43, "SINT64_LIST_PACKED", 48);
        A02 = pg9A0049;
        Pg9 pg9A0050 = A00(pfI2, pg47, "GROUP_LIST", 49);
        Pg9 pg9A0051 = A00(PfI.MAP, Pg4.A0A, "MAP", 50);
        Pg9[] pg9Arr = new Pg9[51];
        System.arraycopy(new Pg9[]{pg9A00, pg9A002, pg9A003, pg9A004, pg9A005, pg9A006, pg9A007, pg9A008, pg9A009, pg9A0010, pg9A0011, pg9A0012, pg9A0013, pg9A0014, pg9A0015, pg9A0016, pg9A0017, pg9A0018, pg9A0019, pg9A0020, pg9A0021, pg9A0022, pg9A0023, pg9A0024, pg9A0025, pg9A0026, pg9A0027}, 0, pg9Arr, 0, 27);
        System.arraycopy(new Pg9[]{pg9A0028, pg9A0029, pg9A0030, pg9A0031, pg9A0032, pg9A0033, pg9A0034, pg9A0035, pg9A0036, pg9A0037, pg9A0038, pg9A0039, pg9A0040, pg9A0041, pg9A0042, pg9A0043, pg9A0044, pg9A0045, pg9A0046, pg9A0047, pg9A0048, pg9A0049, pg9A0050, pg9A0051}, 0, pg9Arr, 27, 24);
        A00 = pg9Arr;
        for (int i = 0; i < values().length; i++) {
        }
    }

    public Pg9(PfI $enum$name, Pg4 $enum$ordinal, String id, int collection, int javaType) {
        int iOrdinal;
        this.f3125id = javaType;
        this.collection = $enum$name;
        this.javaType = $enum$ordinal;
        QAF qaf = QAF.$redex_init_class;
        int iOrdinal2 = $enum$name.ordinal();
        this.elementType = (iOrdinal2 == 3 || iOrdinal2 == 1) ? $enum$ordinal.boxedType : null;
        this.primitiveScalar = ($enum$name != PfI.SCALAR || (iOrdinal = $enum$ordinal.ordinal()) == 7 || iOrdinal == 9 || iOrdinal == 6) ? false : true;
    }

    public static Pg9 A00(PfI pfI, Pg4 pg4, String str, int i) {
        return new Pg9(pfI, pg4, str, i, i);
    }

    public static Pg9[] values() {
        return (Pg9[]) A00.clone();
    }
}
