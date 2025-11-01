package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class EDW {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EDW[] A01;
    public static final EDW A02;
    public static final EDW A03;
    public static final EDW A04;

    static {
        EDW edw = new EDW("LOADING", 0);
        A04 = edw;
        EDW edw2 = new EDW("LOADED", 1);
        A02 = edw2;
        EDW edw3 = new EDW("LOADED_EMPTY", 2);
        A03 = edw3;
        EDW[] edwArr = {edw, edw2, edw3};
        A01 = edwArr;
        A00 = AbstractC269016z.A00(edwArr);
    }

    public EDW(String str, int i) {
    }

    public static EDW valueOf(String str) {
        return (EDW) Enum.valueOf(EDW.class, str);
    }

    public static EDW[] values() {
        return (EDW[]) A01.clone();
    }
}
