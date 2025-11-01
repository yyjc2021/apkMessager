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
public final class Pg4 {
    public static final /* synthetic */ Pg4[] A00;
    public static final Pg4 A01;
    public static final Pg4 A02;
    public static final Pg4 A03;
    public static final Pg4 A04;
    public static final Pg4 A05;
    public static final Pg4 A06;
    public static final Pg4 A07;
    public static final Pg4 A08;
    public static final Pg4 A09;
    public static final Pg4 A0A;
    public final Class boxedType;
    public final Object defaultDefault;
    public final Class type;

    static {
        Pg4 pg4 = new Pg4(Void.class, Void.class, null, "VOID", 0);
        A0A = pg4;
        Class cls = Integer.TYPE;
        Pg4 pg42 = new Pg4(cls, Integer.class, 0, "INT", 1);
        A06 = pg42;
        Pg4 pg43 = new Pg4(Long.TYPE, Long.class, C18O.A0Z(), "LONG", 2);
        A07 = pg43;
        Pg4 pg44 = new Pg4(Float.TYPE, Float.class, AbstractC22355AkG.A0o(), "FLOAT", 3);
        A05 = pg44;
        Pg4 pg45 = new Pg4(Double.TYPE, Double.class, AbstractC50864Ofz.A0o(), "DOUBLE", 4);
        A03 = pg45;
        Pg4 pg46 = new Pg4(Boolean.TYPE, Boolean.class, false, "BOOLEAN", 5);
        A01 = pg46;
        Pg4 pg47 = new Pg4(String.class, String.class, "", "STRING", 6);
        A09 = pg47;
        Pg4 pg48 = new Pg4(RKR.class, RKR.class, RKR.A00, "BYTE_STRING", 7);
        A02 = pg48;
        Pg4 pg49 = new Pg4(cls, Integer.class, null, "ENUM", 8);
        A04 = pg49;
        Pg4 pg410 = new Pg4(Object.class, Object.class, null, "MESSAGE", 9);
        A08 = pg410;
        A00 = new Pg4[]{pg4, pg42, pg43, pg44, pg45, pg46, pg47, pg48, pg49, pg410};
    }

    public Pg4(Class $enum$name, Class $enum$ordinal, Object type, String boxedType, int defaultDefault) {
        this.type = $enum$name;
        this.boxedType = $enum$ordinal;
        this.defaultDefault = type;
    }

    public static Pg4 valueOf(String name) {
        return (Pg4) Enum.valueOf(Pg4.class, name);
    }

    public static Pg4[] values() {
        return (Pg4[]) A00.clone();
    }
}
