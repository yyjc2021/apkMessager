package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pdt {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pdt[] A01;
    public static final Pdt A02;
    public static final Pdt A03;

    static {
        Pdt pdt = new Pdt("AnimatedImage", 0);
        A02 = pdt;
        Pdt pdt2 = new Pdt("StaticImage", 1);
        A03 = pdt2;
        Pdt[] pdtArr = {pdt, pdt2};
        A01 = pdtArr;
        A00 = AbstractC269016z.A00(pdtArr);
    }

    public Pdt(String str, int i) {
    }

    public static Pdt valueOf(String str) {
        return (Pdt) Enum.valueOf(Pdt.class, str);
    }

    public static Pdt[] values() {
        return (Pdt[]) A01.clone();
    }
}
