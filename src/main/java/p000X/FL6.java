package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes7.dex */
public final class FL6 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FL6[] A01;
    public static final FL6 A02;
    public static final FL6 A03;
    public static final FL6 A04;
    public static final FL6 A05;
    public static final FL6 A06;
    public static final FL6 A07;
    public static final FL6 A08;
    public static final FL6 A09;

    static {
        FL6 fl6 = new FL6("M_FILTER", 0);
        A04 = fl6;
        FL6 fl62 = new FL6("SERVER_BLENDED_FILTER", 1);
        A07 = fl62;
        FL6 fl63 = new FL6("SERVER_BLENDED_RESULTS_CACHE_FILTER", 2);
        A08 = fl63;
        FL6 fl64 = new FL6("LOCAL_BLENDED_FILTER", 3);
        A03 = fl64;
        FL6 fl65 = new FL6("TINCAN_FILTER", 4);
        A09 = fl65;
        FL6 fl66 = new FL6("INTERNAL_BOTS_FILTER", 5);
        A02 = fl66;
        FL6 fl67 = new FL6("PLATFORM_FILTER", 6);
        A06 = fl67;
        FL6 fl68 = new FL6("NON_FRIENDS_FILTER", 7);
        A05 = fl68;
        FL6[] fl6Arr = {fl6, fl62, fl63, fl64, fl65, fl66, fl67, fl68};
        A01 = fl6Arr;
        A00 = AbstractC269016z.A00(fl6Arr);
    }

    public FL6(String str, int i) {
        super(str, i);
    }

    public static FL6 valueOf(String str) {
        return (FL6) Enum.valueOf(FL6.class, str);
    }

    public static FL6[] values() {
        return (FL6[]) A01.clone();
    }
}
