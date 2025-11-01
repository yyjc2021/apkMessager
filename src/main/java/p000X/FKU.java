package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes7.dex */
public final class FKU extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FKU[] A01;
    public static final FKU A02;
    public static final FKU A03;

    static {
        FKU fku = new FKU("NONE", 0);
        A02 = fku;
        FKU fku2 = new FKU("VIDEO_FIRST_ENTRY", 1);
        A03 = fku2;
        FKU[] fkuArr = {fku, fku2};
        A01 = fkuArr;
        A00 = AbstractC269016z.A00(fkuArr);
    }

    public FKU(String str, int i) {
        super(str, i);
    }

    public static FKU valueOf(String str) {
        return (FKU) Enum.valueOf(FKU.class, str);
    }

    public static FKU[] values() {
        return (FKU[]) A01.clone();
    }
}
