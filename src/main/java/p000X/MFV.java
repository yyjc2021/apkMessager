package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MFV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MFV[] A01;
    public static final MFV A02;

    static {
        MFV mfv = new MFV();
        A02 = mfv;
        MFV[] mfvArr = {mfv};
        A01 = mfvArr;
        A00 = AbstractC269016z.A00(mfvArr);
    }

    public static MFV valueOf(String str) {
        return (MFV) Enum.valueOf(MFV.class, str);
    }

    public static MFV[] values() {
        return (MFV[]) A01.clone();
    }
}
