package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SUJ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SUJ[] A01;
    public static final SUJ A02;
    public static final SUJ A03;
    public static final SUJ A04;
    public static final SUJ A05;

    static {
        SUJ suj = new SUJ("WAITING_FOR_DATA", 0);
        A05 = suj;
        SUJ suj2 = new SUJ("RECEIVED_ERROR_RESULT", 1);
        A03 = suj2;
        SUJ suj3 = new SUJ("RECEIVED_EMPTY_RESULT", 2);
        A02 = suj3;
        SUJ suj4 = new SUJ("RECEIVED_NON_EMPTY_RESULT", 3);
        A04 = suj4;
        SUJ[] sujArr = {suj, suj2, suj3, suj4};
        A01 = sujArr;
        A00 = AbstractC269016z.A00(sujArr);
    }

    public SUJ(String str, int i) {
    }

    public static SUJ valueOf(String str) {
        return (SUJ) Enum.valueOf(SUJ.class, str);
    }

    public static SUJ[] values() {
        return (SUJ[]) A01.clone();
    }
}
