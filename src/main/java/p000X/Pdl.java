package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pdl {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pdl[] A01;
    public static final Pdl A02;
    public static final Pdl A03;

    static {
        Pdl pdl = new Pdl("POST", 0);
        A02 = pdl;
        Pdl pdl2 = new Pdl("STORY", 1);
        A03 = pdl2;
        Pdl[] pdlArr = {pdl, pdl2, new Pdl("EXTERNAL_LINK", 2)};
        A01 = pdlArr;
        A00 = AbstractC269016z.A00(pdlArr);
    }

    public Pdl(String str, int i) {
    }

    public static Pdl valueOf(String str) {
        return (Pdl) Enum.valueOf(Pdl.class, str);
    }

    public static Pdl[] values() {
        return (Pdl[]) A01.clone();
    }
}
