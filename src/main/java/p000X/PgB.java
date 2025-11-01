package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PgB {
    public static final /* synthetic */ PgB[] A00;
    public static final PgB A01;
    public static final PgB A02;
    public final PfK collection;
    public final Class elementType;

    /* renamed from: id */
    public final int f3127id;
    public final Pg6 javaType;
    public final boolean primitiveScalar;

    static {
        PfK pfK = PfK.SCALAR;
        Pg6 pg6 = Pg6.A03;
        PgB pgBA00 = A00(pfK, pg6, "DOUBLE", 0);
        Pg6 pg62 = Pg6.A05;
        PgB pgBA002 = A00(pfK, pg62, "FLOAT", 1);
        Pg6 pg63 = Pg6.A07;
        PgB pgBA003 = A00(pfK, pg63, "INT64", 2);
        PgB pgBA004 = A00(pfK, pg63, "UINT64", 3);
        Pg6 pg64 = Pg6.A06;
        PgB pgBA005 = A00(pfK, pg64, "INT32", 4);
        PgB pgBA006 = A00(pfK, pg63, "FIXED64", 5);
        PgB pgBA007 = A00(pfK, pg64, "FIXED32", 6);
        Pg6 pg65 = Pg6.A01;
        PgB pgBA008 = A00(pfK, pg65, "BOOL", 7);
        Pg6 pg66 = Pg6.A09;
        PgB pgBA009 = A00(pfK, pg66, "STRING", 8);
        Pg6 pg67 = Pg6.A08;
        PgB pgBA0010 = A00(pfK, pg67, "MESSAGE", 9);
        Pg6 pg68 = Pg6.A02;
        PgB pgBA0011 = A00(pfK, pg68, "BYTES", 10);
        PgB pgBA0012 = A00(pfK, pg64, "UINT32", 11);
        Pg6 pg69 = Pg6.A04;
        PgB pgBA0013 = A00(pfK, pg69, "ENUM", 12);
        PgB pgBA0014 = A00(pfK, pg64, "SFIXED32", 13);
        PgB pgBA0015 = A00(pfK, pg63, "SFIXED64", 14);
        PgB pgBA0016 = A00(pfK, pg64, "SINT32", 15);
        PgB pgBA0017 = A00(pfK, pg63, "SINT64", 16);
        PgB pgBA0018 = A00(pfK, pg67, "GROUP", 17);
        PfK pfK2 = PfK.VECTOR;
        PgB pgBA0019 = A00(pfK2, pg6, "DOUBLE_LIST", 18);
        PgB pgBA0020 = A00(pfK2, pg62, "FLOAT_LIST", 19);
        PgB pgBA0021 = A00(pfK2, pg63, "INT64_LIST", 20);
        PgB pgBA0022 = A00(pfK2, pg63, "UINT64_LIST", 21);
        PgB pgBA0023 = A00(pfK2, pg64, "INT32_LIST", 22);
        PgB pgBA0024 = A00(pfK2, pg63, "FIXED64_LIST", 23);
        PgB pgBA0025 = A00(pfK2, pg64, "FIXED32_LIST", 24);
        PgB pgBA0026 = A00(pfK2, pg65, "BOOL_LIST", 25);
        PgB pgBA0027 = A00(pfK2, pg66, "STRING_LIST", 26);
        PgB pgBA0028 = A00(pfK2, pg67, "MESSAGE_LIST", 27);
        PgB pgBA0029 = A00(pfK2, pg68, "BYTES_LIST", 28);
        PgB pgBA0030 = A00(pfK2, pg64, "UINT32_LIST", 29);
        PgB pgBA0031 = A00(pfK2, pg69, "ENUM_LIST", 30);
        PgB pgBA0032 = A00(pfK2, pg64, "SFIXED32_LIST", 31);
        PgB pgBA0033 = A00(pfK2, pg63, "SFIXED64_LIST", 32);
        PgB pgBA0034 = A00(pfK2, pg64, "SINT32_LIST", 33);
        PgB pgBA0035 = A00(pfK2, pg63, "SINT64_LIST", 34);
        PfK pfK3 = PfK.PACKED_VECTOR;
        PgB pgBA0036 = A00(pfK3, pg6, "DOUBLE_LIST_PACKED", 35);
        A01 = pgBA0036;
        PgB pgBA0037 = A00(pfK3, pg62, "FLOAT_LIST_PACKED", 36);
        PgB pgBA0038 = A00(pfK3, pg63, "INT64_LIST_PACKED", 37);
        PgB pgBA0039 = A00(pfK3, pg63, "UINT64_LIST_PACKED", 38);
        PgB pgBA0040 = A00(pfK3, pg64, "INT32_LIST_PACKED", 39);
        PgB pgBA0041 = A00(pfK3, pg63, "FIXED64_LIST_PACKED", 40);
        PgB pgBA0042 = A00(pfK3, pg64, "FIXED32_LIST_PACKED", 41);
        PgB pgBA0043 = A00(pfK3, pg65, "BOOL_LIST_PACKED", 42);
        PgB pgBA0044 = A00(pfK3, pg64, "UINT32_LIST_PACKED", 43);
        PgB pgBA0045 = A00(pfK3, pg69, "ENUM_LIST_PACKED", 44);
        PgB pgBA0046 = A00(pfK3, pg64, "SFIXED32_LIST_PACKED", 45);
        PgB pgBA0047 = A00(pfK3, pg63, "SFIXED64_LIST_PACKED", 46);
        PgB pgBA0048 = A00(pfK3, pg64, "SINT32_LIST_PACKED", 47);
        PgB pgBA0049 = A00(pfK3, pg63, "SINT64_LIST_PACKED", 48);
        A02 = pgBA0049;
        PgB pgBA0050 = A00(pfK2, pg67, "GROUP_LIST", 49);
        PgB pgBA0051 = A00(PfK.MAP, Pg6.A0A, "MAP", 50);
        PgB[] pgBArr = new PgB[51];
        System.arraycopy(new PgB[]{pgBA00, pgBA002, pgBA003, pgBA004, pgBA005, pgBA006, pgBA007, pgBA008, pgBA009, pgBA0010, pgBA0011, pgBA0012, pgBA0013, pgBA0014, pgBA0015, pgBA0016, pgBA0017, pgBA0018, pgBA0019, pgBA0020, pgBA0021, pgBA0022, pgBA0023, pgBA0024, pgBA0025, pgBA0026, pgBA0027}, 0, pgBArr, 0, 27);
        System.arraycopy(new PgB[]{pgBA0028, pgBA0029, pgBA0030, pgBA0031, pgBA0032, pgBA0033, pgBA0034, pgBA0035, pgBA0036, pgBA0037, pgBA0038, pgBA0039, pgBA0040, pgBA0041, pgBA0042, pgBA0043, pgBA0044, pgBA0045, pgBA0046, pgBA0047, pgBA0048, pgBA0049, pgBA0050, pgBA0051}, 0, pgBArr, 27, 24);
        A00 = pgBArr;
        for (int i = 0; i < values().length; i++) {
        }
    }

    public PgB(PfK $enum$name, Pg6 $enum$ordinal, String id, int collection, int javaType) {
        int iOrdinal;
        this.f3127id = javaType;
        this.collection = $enum$name;
        this.javaType = $enum$ordinal;
        QAN qan = QAN.$redex_init_class;
        int iOrdinal2 = $enum$name.ordinal();
        this.elementType = (iOrdinal2 == 3 || iOrdinal2 == 1) ? $enum$ordinal.boxedType : null;
        this.primitiveScalar = ($enum$name != PfK.SCALAR || (iOrdinal = $enum$ordinal.ordinal()) == 7 || iOrdinal == 9 || iOrdinal == 6) ? false : true;
    }

    public static PgB A00(PfK pfK, Pg6 pg6, String str, int i) {
        return new PgB(pfK, pg6, str, i, i);
    }

    public static PgB[] values() {
        return (PgB[]) A00.clone();
    }
}
