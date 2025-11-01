package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FL2 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FL2[] A01;
    public static final FL2 A02;
    public static final FL2 A03;
    public static final FL2 A04;
    public static final FL2 A05;
    public static final FL2 A06;
    public static final FL2 A07;

    static {
        FL2 fl2 = new FL2("PAYMENT_TERMS", 0);
        A04 = fl2;
        FL2 fl22 = new FL2("POLICIES", 1);
        A05 = fl22;
        FL2 fl23 = new FL2("LEARN_MORE", 2);
        A03 = fl23;
        FL2 fl24 = new FL2("SECURE_CONNECTION_LEARN_MORE", 3);
        A06 = fl24;
        FL2 fl25 = new FL2("AD_SETTINGS", 4);
        A02 = fl25;
        FL2 fl26 = new FL2("URL", 5);
        A07 = fl26;
        FL2[] fl2Arr = {fl2, fl22, fl23, fl24, fl25, fl26, new FL2("PRIVACY_POLICY", 6)};
        A01 = fl2Arr;
        A00 = AbstractC269016z.A00(fl2Arr);
    }

    public FL2(String str, int i) {
    }

    public static FL2 valueOf(String str) {
        return (FL2) Enum.valueOf(FL2.class, str);
    }

    public static FL2[] values() {
        return (FL2[]) A01.clone();
    }
}
