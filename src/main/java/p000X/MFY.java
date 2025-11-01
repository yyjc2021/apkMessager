package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes9.dex */
public final class MFY extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MFY[] A01;
    public static final MFY A02;
    public static final MFY A03;

    static {
        MFY mfy = new MFY("LOGIN", 0);
        A03 = mfy;
        MFY mfy2 = new MFY("CONTACT", 1);
        A02 = mfy2;
        MFY[] mfyArr = {mfy, mfy2, new MFY("PAYMENT", 2)};
        A01 = mfyArr;
        A00 = AbstractC269016z.A00(mfyArr);
    }

    public MFY(String str, int i) {
        super(str, i);
    }

    public static MFY valueOf(String str) {
        return (MFY) Enum.valueOf(MFY.class, str);
    }

    public static MFY[] values() {
        return (MFY[]) A01.clone();
    }
}
