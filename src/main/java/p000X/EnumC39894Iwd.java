package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.Iwd */
/* loaded from: classes8.dex */
public final class EnumC39894Iwd extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39894Iwd[] A01;
    public static final EnumC39894Iwd A02;
    public static final EnumC39894Iwd A03;
    public static final EnumC39894Iwd A04;
    public static final EnumC39894Iwd A05;
    public static final EnumC39894Iwd A06;
    public final int displayNameRes;

    static {
        EnumC39894Iwd enumC39894Iwd = new EnumC39894Iwd("HOURLY", 0, 2132026762);
        A03 = enumC39894Iwd;
        EnumC39894Iwd enumC39894Iwd2 = new EnumC39894Iwd("DAILY", 1, 2132026761);
        A02 = enumC39894Iwd2;
        EnumC39894Iwd enumC39894Iwd3 = new EnumC39894Iwd("WEEKLY", 2, 2132026766);
        A06 = enumC39894Iwd3;
        EnumC39894Iwd enumC39894Iwd4 = new EnumC39894Iwd("MONTHLY", 3, 2132026764);
        A04 = enumC39894Iwd4;
        EnumC39894Iwd enumC39894Iwd5 = new EnumC39894Iwd("ONE_TIME", 4, 2132026765);
        A05 = enumC39894Iwd5;
        EnumC39894Iwd[] enumC39894IwdArr = {enumC39894Iwd, enumC39894Iwd2, enumC39894Iwd3, enumC39894Iwd4, enumC39894Iwd5};
        A01 = enumC39894IwdArr;
        A00 = AbstractC269016z.A00(enumC39894IwdArr);
    }

    public EnumC39894Iwd(String str, int i, int i2) {
        super(str, i);
        this.displayNameRes = i2;
    }

    public static EnumC39894Iwd valueOf(String str) {
        return (EnumC39894Iwd) Enum.valueOf(EnumC39894Iwd.class, str);
    }

    public static EnumC39894Iwd[] values() {
        return (EnumC39894Iwd[]) A01.clone();
    }
}
