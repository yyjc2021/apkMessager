package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.5Vc */
/* loaded from: classes4.dex */
public final class EnumC113715Vc extends Enum {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC113715Vc[] A02;
    public static final EnumC113715Vc A03;
    public static final EnumC113715Vc A04;
    public static final EnumC113715Vc A05;
    public static final EnumC113715Vc A06;
    public static final EnumC113715Vc A07;
    public final String DBSerialValue;

    static {
        EnumC113715Vc enumC113715Vc = new EnumC113715Vc("DEFAULT", 0, "DEFAULT");
        A03 = enumC113715Vc;
        EnumC113715Vc enumC113715Vc2 = new EnumC113715Vc("SMALL", 1, "SMALL");
        A07 = enumC113715Vc2;
        EnumC113715Vc enumC113715Vc3 = new EnumC113715Vc("MEDIUM", 2, "MEDIUM");
        A06 = enumC113715Vc3;
        EnumC113715Vc enumC113715Vc4 = new EnumC113715Vc("LARGE", 3, "LARGE");
        A05 = enumC113715Vc4;
        EnumC113715Vc enumC113715Vc5 = new EnumC113715Vc("HD", 4, "HD");
        A04 = enumC113715Vc5;
        EnumC113715Vc[] enumC113715VcArr = {enumC113715Vc, enumC113715Vc2, enumC113715Vc3, enumC113715Vc4, enumC113715Vc5};
        A02 = enumC113715VcArr;
        A01 = AbstractC269016z.A00(enumC113715VcArr);
        A00 = AnonymousClass016.A01(C5Vd.A00);
    }

    public EnumC113715Vc(String str, int i, String str2) {
        super(str, i);
        this.DBSerialValue = str2;
    }

    public static EnumC113715Vc valueOf(String str) {
        return (EnumC113715Vc) Enum.valueOf(EnumC113715Vc.class, str);
    }

    public static EnumC113715Vc[] values() {
        return (EnumC113715Vc[]) A02.clone();
    }
}
