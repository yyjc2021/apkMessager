package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pe5 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pe5[] A01;
    public static final Pe5 A02;
    public static final Pe5 A03;
    public static final Pe5 A04;

    static {
        Pe5 pe5 = new Pe5("DISABLED", 0);
        A02 = pe5;
        Pe5 pe52 = new Pe5("ENABLED", 1);
        A03 = pe52;
        Pe5 pe53 = new Pe5("NOT_APPLICABLE", 2);
        A04 = pe53;
        Pe5[] pe5Arr = {pe5, pe52, pe53};
        A01 = pe5Arr;
        A00 = AbstractC269016z.A00(pe5Arr);
    }

    public Pe5(String str, int i) {
    }

    public static Pe5 valueOf(String str) {
        return (Pe5) Enum.valueOf(Pe5.class, str);
    }

    public static Pe5[] values() {
        return (Pe5[]) A01.clone();
    }
}
