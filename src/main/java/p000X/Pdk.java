package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pdk {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pdk[] A01;
    public static final Pdk A02;
    public static final Pdk A03;

    static {
        Pdk pdk = new Pdk("AI_CAPTION", 0);
        A02 = pdk;
        Pdk pdk2 = new Pdk("AI_REWRITE", 1);
        A03 = pdk2;
        Pdk[] pdkArr = {pdk, pdk2};
        A01 = pdkArr;
        A00 = AbstractC269016z.A00(pdkArr);
    }

    public Pdk(String str, int i) {
    }

    public static Pdk valueOf(String str) {
        return (Pdk) Enum.valueOf(Pdk.class, str);
    }

    public static Pdk[] values() {
        return (Pdk[]) A01.clone();
    }
}
