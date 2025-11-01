package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MFT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MFT[] A01;
    public static final MFT A02;

    static {
        MFT mft = new MFT("ENCRYPT", 0);
        A02 = mft;
        MFT[] mftArr = {mft, new MFT("DECRYPT", 1)};
        A01 = mftArr;
        A00 = AbstractC269016z.A00(mftArr);
    }

    public MFT(String str, int i) {
    }

    public static MFT valueOf(String str) {
        return (MFT) Enum.valueOf(MFT.class, str);
    }

    public static MFT[] values() {
        return (MFT[]) A01.clone();
    }
}
