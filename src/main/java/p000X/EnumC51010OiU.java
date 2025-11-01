package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.OiU */
/* loaded from: classes10.dex */
public final class EnumC51010OiU extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC51010OiU[] A01;
    public static final EnumC51010OiU A02;
    public static final EnumC51010OiU A03;
    public static final EnumC51010OiU A04;
    public static final EnumC51010OiU A05;
    public static final EnumC51010OiU A06;
    public static final EnumC51010OiU A07;
    public static final EnumC51010OiU A08;

    static {
        EnumC51010OiU enumC51010OiU = new EnumC51010OiU("UNSET", 0);
        A08 = enumC51010OiU;
        EnumC51010OiU enumC51010OiU2 = new EnumC51010OiU("ACQUIRE_FAILED", 1);
        A04 = enumC51010OiU2;
        EnumC51010OiU enumC51010OiU3 = new EnumC51010OiU("ACQUIRE_DELAYED", 2);
        A03 = enumC51010OiU3;
        EnumC51010OiU enumC51010OiU4 = new EnumC51010OiU("ACQUIRED", 3);
        A02 = enumC51010OiU4;
        EnumC51010OiU enumC51010OiU5 = new EnumC51010OiU("LOST", 4);
        A05 = enumC51010OiU5;
        EnumC51010OiU enumC51010OiU6 = new EnumC51010OiU("LOST_TRANSIENT", 5);
        A06 = enumC51010OiU6;
        EnumC51010OiU enumC51010OiU7 = new EnumC51010OiU("LOST_TRANSIENT_CAN_DUCK", 6);
        A07 = enumC51010OiU7;
        EnumC51010OiU[] enumC51010OiUArr = {enumC51010OiU, enumC51010OiU2, enumC51010OiU3, enumC51010OiU4, enumC51010OiU5, enumC51010OiU6, enumC51010OiU7};
        A01 = enumC51010OiUArr;
        A00 = AbstractC269016z.A00(enumC51010OiUArr);
    }

    public EnumC51010OiU(String str, int i) {
        super(str, i);
    }

    public static EnumC51010OiU valueOf(String str) {
        return (EnumC51010OiU) Enum.valueOf(EnumC51010OiU.class, str);
    }

    public static EnumC51010OiU[] values() {
        return (EnumC51010OiU[]) A01.clone();
    }
}
