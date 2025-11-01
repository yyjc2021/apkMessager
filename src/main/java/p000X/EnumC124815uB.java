package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.5uB */
/* loaded from: classes4.dex */
public final class EnumC124815uB extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC124815uB[] A01;
    public static final EnumC124815uB A02;
    public static final EnumC124815uB A03;
    public static final EnumC124815uB A04;
    public static final EnumC124815uB A05;
    public static final EnumC124815uB A06;
    public final String readableName;

    static {
        EnumC124815uB enumC124815uB = new EnumC124815uB("IMPRESSION", 0, "Impression");
        A04 = enumC124815uB;
        EnumC124815uB enumC124815uB2 = new EnumC124815uB("PRIMARY_ACTION", 1, "Primary Action Clicks");
        A05 = enumC124815uB2;
        EnumC124815uB enumC124815uB3 = new EnumC124815uB("SECONDARY_ACTION", 2, "Secondary Action Clicks");
        A06 = enumC124815uB3;
        EnumC124815uB enumC124815uB4 = new EnumC124815uB("DISMISS_ACTION", 3, "Dismiss Action Clicks");
        A03 = enumC124815uB4;
        EnumC124815uB enumC124815uB5 = new EnumC124815uB("DISMISSAL", 4, "Dismissal");
        A02 = enumC124815uB5;
        EnumC124815uB[] enumC124815uBArr = {enumC124815uB, enumC124815uB2, enumC124815uB3, enumC124815uB4, enumC124815uB5};
        A01 = enumC124815uBArr;
        A00 = AbstractC269016z.A00(enumC124815uBArr);
    }

    public EnumC124815uB(String str, int i, String str2) {
        super(str, i);
        this.readableName = str2;
    }

    public static EnumC124815uB valueOf(String str) {
        return (EnumC124815uB) Enum.valueOf(EnumC124815uB.class, str);
    }

    public static EnumC124815uB[] values() {
        return (EnumC124815uB[]) A01.clone();
    }
}
