package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SUC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SUC[] A01;
    public static final SUC A02;
    public static final SUC A03;
    public static final SUC A04;

    static {
        SUC suc = new SUC("ContinueTraversal", 0);
        A03 = suc;
        SUC suc2 = new SUC("SkipSubtreeAndContinueTraversal", 1);
        A04 = suc2;
        SUC suc3 = new SUC("CancelTraversal", 2);
        A02 = suc3;
        SUC[] sucArr = {suc, suc2, suc3};
        A01 = sucArr;
        A00 = AbstractC269016z.A00(sucArr);
    }

    public SUC(String str, int i) {
    }

    public static SUC valueOf(String str) {
        return (SUC) Enum.valueOf(SUC.class, str);
    }

    public static SUC[] values() {
        return (SUC[]) A01.clone();
    }
}
