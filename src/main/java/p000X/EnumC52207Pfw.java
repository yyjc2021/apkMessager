package p000X;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF20' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: X.Pfw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class EnumC52207Pfw {
    public static final /* synthetic */ EnumC52207Pfw[] A00;
    public static final EnumC52207Pfw A01;
    public static final EnumC52207Pfw A02;
    public static final EnumC52207Pfw A03;
    public static final EnumC52207Pfw A04;
    public static final EnumC52207Pfw A05;
    public static final EnumC52207Pfw A06;
    public static final EnumC52207Pfw A07;
    public final EnumC52200Pfi javaType;
    public final int wireType;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC52207Pfw EF21;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC52207Pfw EF20;

    static {
        final int i = 0;
        EnumC52207Pfw enumC52207Pfw = new EnumC52207Pfw(EnumC52200Pfi.DOUBLE, "DOUBLE", 0, 1);
        EnumC52207Pfw enumC52207Pfw2 = new EnumC52207Pfw(EnumC52200Pfi.FLOAT, "FLOAT", 1, 5);
        A03 = enumC52207Pfw2;
        EnumC52200Pfi enumC52200Pfi = EnumC52200Pfi.LONG;
        final int i2 = 2;
        EnumC52207Pfw enumC52207Pfw3 = new EnumC52207Pfw(enumC52200Pfi, "INT64", 2, 0);
        final int i3 = 3;
        EnumC52207Pfw enumC52207Pfw4 = new EnumC52207Pfw(enumC52200Pfi, "UINT64", 3, 0);
        EnumC52200Pfi enumC52200Pfi2 = EnumC52200Pfi.INT;
        EnumC52207Pfw enumC52207Pfw5 = new EnumC52207Pfw(enumC52200Pfi2, "INT32", 4, 0);
        EnumC52207Pfw enumC52207Pfw6 = new EnumC52207Pfw(enumC52200Pfi, "FIXED64", 5, 1);
        EnumC52207Pfw enumC52207Pfw7 = new EnumC52207Pfw(enumC52200Pfi2, "FIXED32", 6, 5);
        EnumC52207Pfw enumC52207Pfw8 = new EnumC52207Pfw(EnumC52200Pfi.BOOLEAN, "BOOL", 7, 0);
        A01 = enumC52207Pfw8;
        final EnumC52200Pfi enumC52200Pfi3 = EnumC52200Pfi.STRING;
        EnumC52207Pfw enumC52207Pfw9 = new EnumC52207Pfw(enumC52200Pfi3, i) { // from class: X.PaB

            /* renamed from: $t */
            public final int f3123$t;

            {
                String str;
                int i4;
                int i5;
                this.f3123$t = i;
                switch (i) {
                    case 0:
                        str = "STRING";
                        i4 = 8;
                        i5 = 2;
                        break;
                    case 1:
                        str = "GROUP";
                        i4 = 9;
                        i5 = 3;
                        break;
                    case 2:
                        str = "MESSAGE";
                        i4 = 10;
                        i5 = 2;
                        break;
                    default:
                        str = "BYTES";
                        i4 = 11;
                        i5 = 2;
                        break;
                }
            }
        };
        A06 = enumC52207Pfw9;
        final EnumC52200Pfi enumC52200Pfi4 = EnumC52200Pfi.MESSAGE;
        final int i4 = 1;
        EnumC52207Pfw enumC52207Pfw10 = new EnumC52207Pfw(enumC52200Pfi4, i4) { // from class: X.PaB

            /* renamed from: $t */
            public final int f3123$t;

            {
                String str;
                int i42;
                int i5;
                this.f3123$t = i4;
                switch (i4) {
                    case 0:
                        str = "STRING";
                        i42 = 8;
                        i5 = 2;
                        break;
                    case 1:
                        str = "GROUP";
                        i42 = 9;
                        i5 = 3;
                        break;
                    case 2:
                        str = "MESSAGE";
                        i42 = 10;
                        i5 = 2;
                        break;
                    default:
                        str = "BYTES";
                        i42 = 11;
                        i5 = 2;
                        break;
                }
            }
        };
        A04 = enumC52207Pfw10;
        EnumC52207Pfw enumC52207Pfw11 = new EnumC52207Pfw(enumC52200Pfi4, i2) { // from class: X.PaB

            /* renamed from: $t */
            public final int f3123$t;

            {
                String str;
                int i42;
                int i5;
                this.f3123$t = i2;
                switch (i2) {
                    case 0:
                        str = "STRING";
                        i42 = 8;
                        i5 = 2;
                        break;
                    case 1:
                        str = "GROUP";
                        i42 = 9;
                        i5 = 3;
                        break;
                    case 2:
                        str = "MESSAGE";
                        i42 = 10;
                        i5 = 2;
                        break;
                    default:
                        str = "BYTES";
                        i42 = 11;
                        i5 = 2;
                        break;
                }
            }
        };
        A05 = enumC52207Pfw11;
        final EnumC52200Pfi enumC52200Pfi5 = EnumC52200Pfi.BYTE_STRING;
        EnumC52207Pfw enumC52207Pfw12 = new EnumC52207Pfw(enumC52200Pfi5, i3) { // from class: X.PaB

            /* renamed from: $t */
            public final int f3123$t;

            {
                String str;
                int i42;
                int i5;
                this.f3123$t = i3;
                switch (i3) {
                    case 0:
                        str = "STRING";
                        i42 = 8;
                        i5 = 2;
                        break;
                    case 1:
                        str = "GROUP";
                        i42 = 9;
                        i5 = 3;
                        break;
                    case 2:
                        str = "MESSAGE";
                        i42 = 10;
                        i5 = 2;
                        break;
                    default:
                        str = "BYTES";
                        i42 = 11;
                        i5 = 2;
                        break;
                }
            }
        };
        A02 = enumC52207Pfw12;
        EnumC52207Pfw enumC52207Pfw13 = new EnumC52207Pfw(enumC52200Pfi2, "UINT32", 12, 0);
        A07 = enumC52207Pfw13;
        A00 = new EnumC52207Pfw[]{enumC52207Pfw, enumC52207Pfw2, enumC52207Pfw3, enumC52207Pfw4, enumC52207Pfw5, enumC52207Pfw6, enumC52207Pfw7, enumC52207Pfw8, enumC52207Pfw9, enumC52207Pfw10, enumC52207Pfw11, enumC52207Pfw12, enumC52207Pfw13, new EnumC52207Pfw(EnumC52200Pfi.ENUM, "ENUM", 13, 0), new EnumC52207Pfw(enumC52200Pfi2, "SFIXED32", 14, 5), new EnumC52207Pfw(enumC52200Pfi, "SFIXED64", 15, 1), new EnumC52207Pfw(enumC52200Pfi2, "SINT32", 16, 0), new EnumC52207Pfw(enumC52200Pfi, "SINT64", 17, 0)};
    }

    public EnumC52207Pfw(EnumC52200Pfi $enum$name, String $enum$ordinal, final int javaType, final int wireType) {
        this.javaType = $enum$name;
        this.wireType = wireType;
    }

    public static EnumC52207Pfw valueOf(String name) {
        return (EnumC52207Pfw) Enum.valueOf(EnumC52207Pfw.class, name);
    }

    public static EnumC52207Pfw[] values() {
        return (EnumC52207Pfw[]) A00.clone();
    }
}
