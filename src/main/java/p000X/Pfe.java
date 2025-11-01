package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pfe {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pfe[] A01;
    public static final Pfe A02;
    public static final Pfe A03;
    public static final Pfe A04;
    public static final Pfe A05;
    public static final Pfe A06;
    public static final Pfe A07;
    public static final Pfe A08;
    public final int code;

    static {
        Pfe pfe = new Pfe("SUCCESS", 0, 0);
        A07 = pfe;
        Pfe pfe2 = new Pfe("STREAM_CLOSED", 1, 1);
        A06 = pfe2;
        Pfe pfe3 = new Pfe("INVALID_STREAM_ID", 2, 2);
        A05 = pfe3;
        Pfe pfe4 = new Pfe("INVALID_FRAME", 3, 3);
        A04 = pfe4;
        Pfe pfe5 = new Pfe("CIPHER_NOT_AVAILABLE", 4, 4);
        A02 = pfe5;
        Pfe pfe6 = new Pfe("FRAMING_LOST", 5, 5);
        A03 = pfe6;
        Pfe pfe7 = new Pfe("UNSUPPORTED_TYPE", 6, 6);
        A08 = pfe7;
        Pfe[] pfeArr = {pfe, pfe2, pfe3, pfe4, pfe5, pfe6, pfe7};
        A01 = pfeArr;
        A00 = AbstractC269016z.A00(pfeArr);
    }

    public Pfe(String str, int i, int i2) {
        this.code = i2;
    }

    public static Pfe valueOf(String str) {
        return (Pfe) Enum.valueOf(Pfe.class, str);
    }

    public static Pfe[] values() {
        return (Pfe[]) A01.clone();
    }
}
