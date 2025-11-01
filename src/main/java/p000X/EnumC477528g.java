package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.28g */
/* loaded from: classes2.dex */
public final class EnumC477528g extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC477528g[] A01;
    public static final EnumC477528g A02;
    public static final EnumC477528g A03;
    public static final EnumC477528g A04;
    public static final EnumC477528g A05;
    public final String analyticsString;

    static {
        EnumC477528g enumC477528g = new EnumC477528g("SECTION_HEADER", 0, "h");
        A05 = enumC477528g;
        EnumC477528g enumC477528g2 = new EnumC477528g("MONTAGE_SECTION_HEADER", 1, "w");
        A03 = enumC477528g2;
        EnumC477528g enumC477528g3 = new EnumC477528g("MORE_FOOTER", 2, "m");
        A04 = enumC477528g3;
        EnumC477528g enumC477528g4 = new EnumC477528g("COLLAPSED_UNIT", 3, "c");
        A02 = enumC477528g4;
        EnumC477528g[] enumC477528gArr = {enumC477528g, enumC477528g2, enumC477528g3, enumC477528g4, new EnumC477528g("CREATE_ROOM", 4, "r")};
        A01 = enumC477528gArr;
        A00 = AbstractC269016z.A00(enumC477528gArr);
    }

    public EnumC477528g(String str, int i, String str2) {
        super(str, i);
        this.analyticsString = str2;
    }

    public static EnumC477528g valueOf(String str) {
        return (EnumC477528g) Enum.valueOf(EnumC477528g.class, str);
    }

    public static EnumC477528g[] values() {
        return (EnumC477528g[]) A01.clone();
    }
}
