package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FL5 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FL5[] A01;
    public static final FL5 A02;
    public static final FL5 A03;
    public static final FL5 A04;
    public static final FL5 A05;
    public static final FL5 A06;
    public static final FL5 A07;
    public static final FL5 A08;

    static {
        FL5 fl5 = new FL5("CONTENT_DISCOVERY_PEOPLE_TAB", 0);
        A02 = fl5;
        FL5 fl52 = new FL5("CONTENT_DISCOVERY_SEE_ALL", 1);
        A03 = fl52;
        FL5 fl53 = new FL5("FB_PERMALINK", 2);
        A07 = fl53;
        FL5 fl54 = new FL5("FB_BIRTHDAY_CENTER", 3);
        A05 = fl54;
        FL5 fl55 = new FL5("FB_IN_APP_BROWSER", 4);
        A06 = fl55;
        FL5 fl56 = new FL5("FB", 5);
        A04 = fl56;
        FL5 fl57 = new FL5("MSGR", 6);
        A08 = fl57;
        FL5[] fl5Arr = {fl5, fl52, fl53, fl54, fl55, fl56, fl57};
        A01 = fl5Arr;
        A00 = AbstractC269016z.A00(fl5Arr);
    }

    public FL5(String str, int i) {
    }

    public static FL5 valueOf(String str) {
        return (FL5) Enum.valueOf(FL5.class, str);
    }

    public static FL5[] values() {
        return (FL5[]) A01.clone();
    }
}
