package p000X;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A02' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes10.dex */
public final class PdW {
    public static final /* synthetic */ PdW[] A00;
    public static final PdW A01;
    public static final PdW A02;
    public static final PdW A03;
    public static final PdW A04;
    public static final PdW A05;
    public static final PdW A06;
    public static final PdW A07;
    public static final PdW A08;
    public static final PdW A09;
    public static final PdW A0A;
    public final Class zzl;
    public final Class zzm;
    public final Object zzn;

    static {
        PdW pdW = new PdW(Void.class, Void.class, null, "VOID", 0);
        A01 = pdW;
        Class cls = Integer.TYPE;
        PdW pdW2 = new PdW(cls, Integer.class, 0, "INT", 1);
        A02 = pdW2;
        PdW pdW3 = new PdW(Long.TYPE, Long.class, C18O.A0Z(), "LONG", 2);
        A03 = pdW3;
        PdW pdW4 = new PdW(Float.TYPE, Float.class, AbstractC22355AkG.A0o(), "FLOAT", 3);
        A04 = pdW4;
        PdW pdW5 = new PdW(Double.TYPE, Double.class, AbstractC50864Ofz.A0o(), "DOUBLE", 4);
        A05 = pdW5;
        PdW pdW6 = new PdW(Boolean.TYPE, Boolean.class, false, "BOOLEAN", 5);
        A06 = pdW6;
        PdW pdW7 = new PdW(String.class, String.class, "", "STRING", 6);
        A07 = pdW7;
        PdW pdW8 = new PdW(RKT.class, RKT.class, RKT.A00, "BYTE_STRING", 7);
        A08 = pdW8;
        PdW pdW9 = new PdW(cls, Integer.class, null, "ENUM", 8);
        A09 = pdW9;
        PdW pdW10 = new PdW(Object.class, Object.class, null, "MESSAGE", 9);
        A0A = pdW10;
        A00 = new PdW[]{pdW, pdW2, pdW3, pdW4, pdW5, pdW6, pdW7, pdW8, pdW9, pdW10};
    }

    public PdW(Class cls, Class cls2, Object obj, String str, int i) {
        this.zzl = cls;
        this.zzm = cls2;
        this.zzn = obj;
    }

    public static PdW[] values() {
        return (PdW[]) A00.clone();
    }

    public final Class A00() {
        return this.zzm;
    }
}
