package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SUK {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SUK[] A01;
    public static final SUK A02;
    public static final SUK A03;
    public static final SUK A04;
    public static final SUK A05;

    static {
        SUK suk = new SUK("SHOWN", 0);
        A03 = suk;
        SUK suk2 = new SUK("TRANSITION", 1);
        A04 = suk2;
        SUK suk3 = new SUK("HIDDEN", 2);
        A02 = suk3;
        SUK suk4 = new SUK("UNINITIALIZED", 3);
        A05 = suk4;
        SUK[] sukArr = {suk, suk2, suk3, suk4, new SUK("NOT_VISIBLE", 4)};
        A01 = sukArr;
        A00 = AbstractC269016z.A00(sukArr);
    }

    public SUK(String str, int i) {
    }

    public static SUK valueOf(String str) {
        return (SUK) Enum.valueOf(SUK.class, str);
    }

    public static SUK[] values() {
        return (SUK[]) A01.clone();
    }
}
