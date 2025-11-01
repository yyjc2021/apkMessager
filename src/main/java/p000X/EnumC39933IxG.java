package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.IxG */
/* loaded from: classes8.dex */
public final class EnumC39933IxG extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39933IxG[] A01;
    public static final EnumC39933IxG A02;
    public static final EnumC39933IxG A03;
    public final EnumC41571rt backgroundColor;
    public final EnumC41571rt iconColor;
    public final EnumC41571rt textColor;

    static {
        EnumC39933IxG enumC39933IxG = new EnumC39933IxG(EnumC41571rt.A1F, EnumC41571rt.A1X, EnumC41571rt.A1x, "DEFAULT", 0);
        A03 = enumC39933IxG;
        EnumC41571rt enumC41571rt = EnumC41571rt.A01;
        EnumC41571rt enumC41571rt2 = EnumC41571rt.A07;
        EnumC39933IxG enumC39933IxG2 = new EnumC39933IxG(enumC41571rt, enumC41571rt2, enumC41571rt2, "CALLOUT", 1);
        A02 = enumC39933IxG2;
        EnumC39933IxG[] enumC39933IxGArr = {enumC39933IxG, enumC39933IxG2};
        A01 = enumC39933IxGArr;
        A00 = AbstractC269016z.A00(enumC39933IxGArr);
    }

    public EnumC39933IxG(EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, EnumC41571rt enumC41571rt3, String str, int i) {
        super(str, i);
        this.backgroundColor = enumC41571rt;
        this.textColor = enumC41571rt2;
        this.iconColor = enumC41571rt3;
    }

    public static EnumC39933IxG valueOf(String str) {
        return (EnumC39933IxG) Enum.valueOf(EnumC39933IxG.class, str);
    }

    public static EnumC39933IxG[] values() {
        return (EnumC39933IxG[]) A01.clone();
    }
}
