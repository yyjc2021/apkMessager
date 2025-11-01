package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SUF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SUF[] A01;
    public static final SUF A02;
    public static final SUF A03;
    public static final SUF A04;

    static {
        SUF suf = new SUF("PHOTO", 0);
        A03 = suf;
        SUF suf2 = new SUF("MUSIC", 1);
        A02 = suf2;
        SUF suf3 = new SUF("SATP", 2);
        A04 = suf3;
        SUF[] sufArr = {suf, suf2, suf3, new SUF("DATE_TIME", 3)};
        A01 = sufArr;
        A00 = AbstractC269016z.A00(sufArr);
    }

    public SUF(String str, int i) {
    }

    public static SUF valueOf(String str) {
        return (SUF) Enum.valueOf(SUF.class, str);
    }

    public static SUF[] values() {
        return (SUF[]) A01.clone();
    }
}
