package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FKO {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FKO[] A01;
    public static final FKO A02;
    public static final FKO A03;

    static {
        FKO fko = new FKO("BLOCKLIST", 0);
        A03 = fko;
        FKO fko2 = new FKO("ALLOWLIST", 1);
        A02 = fko2;
        FKO[] fkoArr = {fko, fko2};
        A01 = fkoArr;
        A00 = AbstractC269016z.A00(fkoArr);
    }

    public FKO(String str, int i) {
    }

    public static FKO valueOf(String str) {
        return (FKO) Enum.valueOf(FKO.class, str);
    }

    public static FKO[] values() {
        return (FKO[]) A01.clone();
    }
}
