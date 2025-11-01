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
public final class Pg5 {
    public static final /* synthetic */ Pg5[] A00;
    public static final Pg5 A01;
    public static final Pg5 A02;
    public static final Pg5 A03;
    public static final Pg5 A04;
    public static final Pg5 A05;
    public static final Pg5 A06;
    public static final Pg5 A07;
    public static final Pg5 A08;
    public static final Pg5 A09;
    public static final Pg5 A0A;
    public final Class boxedType;
    public final Object defaultDefault;
    public final Class type;

    static {
        Pg5 pg5 = new Pg5(Void.class, Void.class, null, "VOID", 0);
        A0A = pg5;
        Class cls = Integer.TYPE;
        Pg5 pg52 = new Pg5(cls, Integer.class, 0, "INT", 1);
        A06 = pg52;
        Pg5 pg53 = new Pg5(Long.TYPE, Long.class, C18O.A0Z(), "LONG", 2);
        A07 = pg53;
        Pg5 pg54 = new Pg5(Float.TYPE, Float.class, AbstractC22355AkG.A0o(), "FLOAT", 3);
        A05 = pg54;
        Pg5 pg55 = new Pg5(Double.TYPE, Double.class, AbstractC50864Ofz.A0o(), "DOUBLE", 4);
        A03 = pg55;
        Pg5 pg56 = new Pg5(Boolean.TYPE, Boolean.class, false, "BOOLEAN", 5);
        A01 = pg56;
        Pg5 pg57 = new Pg5(String.class, String.class, "", "STRING", 6);
        A09 = pg57;
        Pg5 pg58 = new Pg5(RKS.class, RKS.class, RKS.A00, "BYTE_STRING", 7);
        A02 = pg58;
        Pg5 pg59 = new Pg5(cls, Integer.class, null, "ENUM", 8);
        A04 = pg59;
        Pg5 pg510 = new Pg5(Object.class, Object.class, null, "MESSAGE", 9);
        A08 = pg510;
        A00 = new Pg5[]{pg5, pg52, pg53, pg54, pg55, pg56, pg57, pg58, pg59, pg510};
    }

    public Pg5(Class $enum$name, Class $enum$ordinal, Object type, String boxedType, int defaultDefault) {
        this.type = $enum$name;
        this.boxedType = $enum$ordinal;
        this.defaultDefault = type;
    }

    public static Pg5 valueOf(String name) {
        return (Pg5) Enum.valueOf(Pg5.class, name);
    }

    public static Pg5[] values() {
        return (Pg5[]) A00.clone();
    }
}
