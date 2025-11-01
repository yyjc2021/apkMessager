package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGA[] A01;
    public static final MGA A02;
    public static final MGA A03;
    public static final MGA A04;

    static {
        MGA mga = new MGA("NOT_PERFORMED", 0);
        A03 = mga;
        MGA mga2 = new MGA("SUCCESS", 1);
        A04 = mga2;
        MGA mga3 = new MGA("FAILED", 2);
        A02 = mga3;
        MGA[] mgaArr = {mga, mga2, mga3, new MGA("CANCELED", 3)};
        A01 = mgaArr;
        A00 = AbstractC269016z.A00(mgaArr);
    }

    public MGA(String str, int i) {
    }

    public static MGA valueOf(String str) {
        return (MGA) Enum.valueOf(MGA.class, str);
    }

    public static MGA[] values() {
        return (MGA[]) A01.clone();
    }
}
