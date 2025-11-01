package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PdX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PdX[] A01;
    public static final PdX A02;

    static {
        PdX pdX = new PdX("MUSIC", 0);
        A02 = pdX;
        PdX[] pdXArr = {pdX, new PdX("VOICE", 1)};
        A01 = pdXArr;
        A00 = AbstractC269016z.A00(pdXArr);
    }

    public PdX(String str, int i) {
    }

    public static PdX valueOf(String str) {
        return (PdX) Enum.valueOf(PdX.class, str);
    }

    public static PdX[] values() {
        return (PdX[]) A01.clone();
    }
}
