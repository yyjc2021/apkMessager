package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FKS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FKS[] A01;
    public static final FKS A02;
    public static final FKS A03;

    static {
        FKS fks = new FKS("POST", 0);
        A02 = fks;
        FKS fks2 = new FKS("STORY", 1);
        A03 = fks2;
        FKS[] fksArr = {fks, fks2};
        A01 = fksArr;
        A00 = AbstractC269016z.A00(fksArr);
    }

    public FKS(String str, int i) {
    }

    public static FKS valueOf(String str) {
        return (FKS) Enum.valueOf(FKS.class, str);
    }

    public static FKS[] values() {
        return (FKS[]) A01.clone();
    }
}
