package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.8ij */
/* loaded from: classes5.dex */
public final class EnumC182658ij extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC182658ij[] A01;
    public static final EnumC182658ij A02;
    public static final EnumC182658ij A03;
    public static final EnumC182658ij A04;
    public static final EnumC182658ij A05;
    public static final EnumC182658ij A06;
    public static final EnumC182658ij A07;
    public static final EnumC182658ij A08;
    public static final EnumC182658ij A09;
    public final int value;

    static {
        EnumC182658ij enumC182658ij = new EnumC182658ij("ADMIN", 0, 1);
        A02 = enumC182658ij;
        EnumC182658ij enumC182658ij2 = new EnumC182658ij("THREAD_CREATOR", 1, 2);
        A09 = enumC182658ij2;
        EnumC182658ij enumC182658ij3 = new EnumC182658ij("SUPER_ADMIN", 2, 3);
        A08 = enumC182658ij3;
        EnumC182658ij enumC182658ij4 = new EnumC182658ij("MODERATOR", 3, 4);
        A07 = enumC182658ij4;
        EnumC182658ij enumC182658ij5 = new EnumC182658ij("COLLABORATOR", 4, 5);
        A05 = enumC182658ij5;
        EnumC182658ij enumC182658ij6 = new EnumC182658ij("CHAT_CAPTAIN", 5, 6);
        A04 = enumC182658ij6;
        EnumC182658ij enumC182658ij7 = new EnumC182658ij("ADMIN_VIA_PAGE", 6, 7);
        A03 = enumC182658ij7;
        EnumC182658ij enumC182658ij8 = new EnumC182658ij("MARKETPLACE_BUYER", 7, 8);
        A06 = enumC182658ij8;
        EnumC182658ij[] enumC182658ijArr = {enumC182658ij, enumC182658ij2, enumC182658ij3, enumC182658ij4, enumC182658ij5, enumC182658ij6, enumC182658ij7, enumC182658ij8, new EnumC182658ij("MARKETPLACE_SELLER", 8, 9)};
        A01 = enumC182658ijArr;
        A00 = AbstractC269016z.A00(enumC182658ijArr);
    }

    public EnumC182658ij(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static EnumC182658ij valueOf(String str) {
        return (EnumC182658ij) Enum.valueOf(EnumC182658ij.class, str);
    }

    public static EnumC182658ij[] values() {
        return (EnumC182658ij[]) A01.clone();
    }
}
