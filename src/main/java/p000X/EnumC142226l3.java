package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.6l3 */
/* loaded from: classes4.dex */
public final class EnumC142226l3 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC142226l3[] A01;
    public static final EnumC142226l3 A02;
    public static final EnumC142226l3 A03;
    public static final EnumC142226l3 A04;
    public static final EnumC142226l3 A05;
    public static final EnumC142226l3 A06;

    static {
        EnumC142226l3 enumC142226l3 = new EnumC142226l3("NOT_STARTED", 0);
        A05 = enumC142226l3;
        EnumC142226l3 enumC142226l32 = new EnumC142226l3("ABOUT_TO_START", 1);
        A03 = enumC142226l32;
        EnumC142226l3 enumC142226l33 = new EnumC142226l3("ABOUT_TO_END", 2);
        A02 = enumC142226l33;
        EnumC142226l3 enumC142226l34 = new EnumC142226l3("STARTED", 3);
        A06 = enumC142226l34;
        EnumC142226l3 enumC142226l35 = new EnumC142226l3("ENDED", 4);
        A04 = enumC142226l35;
        EnumC142226l3[] enumC142226l3Arr = {enumC142226l3, enumC142226l32, enumC142226l33, enumC142226l34, enumC142226l35};
        A01 = enumC142226l3Arr;
        A00 = AbstractC269016z.A00(enumC142226l3Arr);
    }

    public EnumC142226l3(String str, int i) {
        super(str, i);
    }

    public static EnumC142226l3 valueOf(String str) {
        return (EnumC142226l3) Enum.valueOf(EnumC142226l3.class, str);
    }

    public static EnumC142226l3[] values() {
        return (EnumC142226l3[]) A01.clone();
    }
}
