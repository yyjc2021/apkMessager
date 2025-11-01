package p000X;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A06' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes10.dex */
public final class Pg6 {
    public static final /* synthetic */ Pg6[] A00;
    public static final Pg6 A01;
    public static final Pg6 A02;
    public static final Pg6 A03;
    public static final Pg6 A04;
    public static final Pg6 A05;
    public static final Pg6 A06;
    public static final Pg6 A07;
    public static final Pg6 A08;
    public static final Pg6 A09;
    public static final Pg6 A0A;
    public final Class boxedType;
    public final Object defaultDefault;
    public final Class type;

    static {
        Pg6 pg6 = new Pg6(Void.class, Void.class, null, "VOID", 0);
        A0A = pg6;
        Class cls = Integer.TYPE;
        Pg6 pg62 = new Pg6(cls, Integer.class, 0, "INT", 1);
        A06 = pg62;
        Pg6 pg63 = new Pg6(Long.TYPE, Long.class, C18O.A0Z(), "LONG", 2);
        A07 = pg63;
        Pg6 pg64 = new Pg6(Float.TYPE, Float.class, AbstractC22355AkG.A0o(), "FLOAT", 3);
        A05 = pg64;
        Pg6 pg65 = new Pg6(Double.TYPE, Double.class, AbstractC50864Ofz.A0o(), "DOUBLE", 4);
        A03 = pg65;
        Pg6 pg66 = new Pg6(Boolean.TYPE, Boolean.class, false, "BOOLEAN", 5);
        A01 = pg66;
        Pg6 pg67 = new Pg6(String.class, String.class, "", "STRING", 6);
        A09 = pg67;
        Pg6 pg68 = new Pg6(AbstractC51192OmL.class, AbstractC51192OmL.class, AbstractC51192OmL.A00, "BYTE_STRING", 7);
        A02 = pg68;
        Pg6 pg69 = new Pg6(cls, Integer.class, null, "ENUM", 8);
        A04 = pg69;
        Pg6 pg610 = new Pg6(Object.class, Object.class, null, "MESSAGE", 9);
        A08 = pg610;
        A00 = new Pg6[]{pg6, pg62, pg63, pg64, pg65, pg66, pg67, pg68, pg69, pg610};
    }

    public Pg6(Class $enum$name, Class $enum$ordinal, Object type, String boxedType, int defaultDefault) {
        this.type = $enum$name;
        this.boxedType = $enum$ordinal;
        this.defaultDefault = type;
    }

    public static Pg6 valueOf(String name) {
        return (Pg6) Enum.valueOf(Pg6.class, name);
    }

    public static Pg6[] values() {
        return (Pg6[]) A00.clone();
    }
}
