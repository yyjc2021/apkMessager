package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes6.dex */
public final class CLG extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLG[] A01;
    public static final CLG A02;
    public static final CLG A03;
    public static final CLG A04;
    public static final CLG A05;
    public static final CLG A06;
    public final String type;

    static {
        CLG clg = new CLG("RECOVERY_CODE", 0, "RECOVERY_CODE");
        A06 = clg;
        CLG clg2 = new CLG("PIN_CODE", 1, "PIN_CODE");
        A05 = clg2;
        CLG clg3 = new CLG("DEVICE_ONLY", 2, "DEVICE_ONLY");
        A03 = clg3;
        CLG clg4 = new CLG("GOOGLE_DRIVE", 3, "GOOGLE_DRIVE");
        A04 = clg4;
        CLG clg5 = new CLG("BLOCK_STORE", 4, "BLOCK_STORE");
        A02 = clg5;
        CLG[] clgArr = {clg, clg2, clg3, clg4, clg5};
        A01 = clgArr;
        A00 = AbstractC269016z.A00(clgArr);
    }

    public CLG(String str, int i, String str2) {
        super(str, i);
        this.type = str2;
    }

    public static CLG valueOf(String str) {
        return (CLG) Enum.valueOf(CLG.class, str);
    }

    public static CLG[] values() {
        return (CLG[]) A01.clone();
    }
}
