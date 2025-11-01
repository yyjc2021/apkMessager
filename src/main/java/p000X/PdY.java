package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PdY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PdY[] A01;
    public static final PdY A02;

    static {
        PdY pdY = new PdY("WiFi", 0);
        A02 = pdY;
        PdY[] pdYArr = {pdY, new PdY("Cell", 1)};
        A01 = pdYArr;
        A00 = AbstractC269016z.A00(pdYArr);
    }

    public PdY(String str, int i) {
    }

    public static PdY valueOf(String str) {
        return (PdY) Enum.valueOf(PdY.class, str);
    }

    public static PdY[] values() {
        return (PdY[]) A01.clone();
    }
}
