package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* renamed from: X.19y */
/* loaded from: classes2.dex */
public final class EnumC275419y extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC275419y[] A01;
    public static final EnumC275419y A02;
    public static final EnumC275419y A03;
    public static final EnumC275419y A04;
    public static final EnumC275419y A05;
    public static final EnumC275419y A06;

    @Deprecated(message = "Do not use, this doesn't do what you think")
    public static final EnumC275419y A07;
    public static final EnumC275419y A08;
    public final int androidThreadPriority;

    static {
        EnumC275419y enumC275419y = new EnumC275419y("REALTIME_DO_NOT_USE", 0, -8);
        A07 = enumC275419y;
        EnumC275419y enumC275419y2 = new EnumC275419y("BLOCKING_UI", 1, -7);
        A03 = enumC275419y2;
        EnumC275419y enumC275419y3 = new EnumC275419y("URGENT", 2, 5);
        A08 = enumC275419y3;
        EnumC275419y enumC275419y4 = new EnumC275419y("IMPORTANT", 3, 5);
        A05 = enumC275419y4;
        EnumC275419y enumC275419y5 = new EnumC275419y("FOREGROUND", 4, 10);
        A04 = enumC275419y5;
        EnumC275419y enumC275419y6 = new EnumC275419y("NORMAL", 5, 14);
        A06 = enumC275419y6;
        EnumC275419y enumC275419y7 = new EnumC275419y("BACKGROUND", 6, 19);
        A02 = enumC275419y7;
        EnumC275419y[] enumC275419yArr = {enumC275419y, enumC275419y2, enumC275419y3, enumC275419y4, enumC275419y5, enumC275419y6, enumC275419y7};
        A01 = enumC275419yArr;
        A00 = AbstractC269016z.A00(enumC275419yArr);
    }

    public EnumC275419y(String str, int i, int i2) {
        super(str, i);
        this.androidThreadPriority = i2;
    }

    public static EnumC275419y valueOf(String str) {
        return (EnumC275419y) Enum.valueOf(EnumC275419y.class, str);
    }

    public static EnumC275419y[] values() {
        return (EnumC275419y[]) A01.clone();
    }
}
