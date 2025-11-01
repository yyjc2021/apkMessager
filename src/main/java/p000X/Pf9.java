package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pf9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pf9[] A01;
    public static final Pf9 A02;
    public static final Pf9 A03;
    public final String value;

    static {
        Pf9 pf9 = new Pf9("SDR", 0, "SDR");
        A03 = pf9;
        Pf9 pf92 = new Pf9("HDR", 1, "HDR");
        A02 = pf92;
        Pf9[] pf9Arr = {pf9, pf92};
        A01 = pf9Arr;
        A00 = AbstractC269016z.A00(pf9Arr);
    }

    public Pf9(String str, int i, String str2) {
        this.value = str2;
    }

    public static Pf9 valueOf(String str) {
        return (Pf9) Enum.valueOf(Pf9.class, str);
    }

    public static Pf9[] values() {
        return (Pf9[]) A01.clone();
    }
}
