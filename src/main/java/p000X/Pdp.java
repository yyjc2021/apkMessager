package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pdp {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pdp[] A01;
    public static final Pdp A02;
    public static final Pdp A03;

    static {
        Pdp pdp = new Pdp("BOLD", 0);
        A02 = pdp;
        Pdp pdp2 = new Pdp("NORMAL", 1);
        A03 = pdp2;
        Pdp[] pdpArr = {pdp, pdp2};
        A01 = pdpArr;
        A00 = AbstractC269016z.A00(pdpArr);
    }

    public Pdp(String str, int i) {
    }

    public static Pdp valueOf(String str) {
        return (Pdp) Enum.valueOf(Pdp.class, str);
    }

    public static Pdp[] values() {
        return (Pdp[]) A01.clone();
    }
}
