package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FL8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FL8[] A01;
    public static final FL8 A02;
    public static final FL8 A03;
    public static final FL8 A04;
    public static final FL8 A05;
    public static final FL8 A06;
    public static final FL8 A07;
    public static final FL8 A08;
    public static final FL8 A09;
    public static final FL8 A0A;

    static {
        FL8 fl8 = new FL8("UI_START", 0);
        A08 = fl8;
        FL8 fl82 = new FL8("APP_START", 1);
        A02 = fl82;
        FL8 fl83 = new FL8("PRE_REQUEST", 2);
        A04 = fl83;
        FL8 fl84 = new FL8("REQUEST_PUBLISHED", 3);
        A05 = fl84;
        FL8 fl85 = new FL8("REQUEST_PUB_ACK", 4);
        A06 = fl85;
        FL8 fl86 = new FL8("REQUEST_RESPONSE", 5);
        A07 = fl86;
        FL8 fl87 = new FL8("WEB_SUCCESS", 6);
        A0A = fl87;
        FL8 fl88 = new FL8("APP_SUCCESS", 7);
        A03 = fl88;
        FL8 fl89 = new FL8("UI_SUCCESS", 8);
        A09 = fl89;
        FL8[] fl8Arr = {fl8, fl82, fl83, fl84, fl85, fl86, fl87, fl88, fl89};
        A01 = fl8Arr;
        A00 = AbstractC269016z.A00(fl8Arr);
    }

    public FL8(String str, int i) {
    }

    public static FL8 valueOf(String str) {
        return (FL8) Enum.valueOf(FL8.class, str);
    }

    public static FL8[] values() {
        return (FL8[]) A01.clone();
    }
}
