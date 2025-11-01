package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MHF[] A01;
    public static final MHF A02;
    public static final MHF A03;
    public final int value;

    static {
        MHF mhf = new MHF("LIBSODIUM_CRYPTO_BOX", 0, 1);
        A03 = mhf;
        MHF mhf2 = new MHF("INVALID", 1, 0);
        A02 = mhf2;
        MHF[] mhfArr = {mhf, mhf2};
        A01 = mhfArr;
        A00 = AbstractC269016z.A00(mhfArr);
    }

    public MHF(String str, int i, int i2) {
        this.value = i2;
    }

    public static MHF valueOf(String str) {
        return (MHF) Enum.valueOf(MHF.class, str);
    }

    public static MHF[] values() {
        return (MHF[]) A01.clone();
    }
}
