package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pe7 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pe7[] A01;
    public static final Pe7 A02;
    public static final Pe7 A03;
    public static final Pe7 A04;

    static {
        Pe7 pe7 = new Pe7("LEFT", 0);
        A04 = pe7;
        Pe7 pe72 = new Pe7("CENTER", 1);
        A02 = pe72;
        Pe7 pe73 = new Pe7("CENTER_VERTICAL", 2);
        A03 = pe73;
        Pe7[] pe7Arr = {pe7, pe72, pe73, new Pe7("RIGHT", 3)};
        A01 = pe7Arr;
        A00 = AbstractC269016z.A00(pe7Arr);
    }

    public Pe7(String str, int i) {
    }

    public static Pe7 valueOf(String str) {
        return (Pe7) Enum.valueOf(Pe7.class, str);
    }

    public static Pe7[] values() {
        return (Pe7[]) A01.clone();
    }
}
