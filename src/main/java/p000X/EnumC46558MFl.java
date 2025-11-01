package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.MFl */
/* loaded from: classes9.dex */
public final class EnumC46558MFl extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46558MFl[] A01;
    public static final EnumC46558MFl A02;
    public static final EnumC46558MFl A03;

    static {
        EnumC46558MFl enumC46558MFl = new EnumC46558MFl("DEFAULT", 0);
        A02 = enumC46558MFl;
        EnumC46558MFl enumC46558MFl2 = new EnumC46558MFl("IDV", 1);
        A03 = enumC46558MFl2;
        EnumC46558MFl[] enumC46558MFlArr = {enumC46558MFl, enumC46558MFl2, new EnumC46558MFl("ONBOARDING", 2)};
        A01 = enumC46558MFlArr;
        A00 = AbstractC269016z.A00(enumC46558MFlArr);
    }

    public EnumC46558MFl(String str, int i) {
        super(str, i);
    }

    public static EnumC46558MFl valueOf(String str) {
        return (EnumC46558MFl) Enum.valueOf(EnumC46558MFl.class, str);
    }

    public static EnumC46558MFl[] values() {
        return (EnumC46558MFl[]) A01.clone();
    }
}
