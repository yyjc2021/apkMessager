package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MHM[] A01;
    public static final MHM A02;
    public static final MHM A03;
    public static final MHM A04;
    public final String value;

    static {
        MHM mhm = new MHM("AddNew", 0, "add_new");
        A02 = mhm;
        MHM mhm2 = new MHM("Existing", 1, "existing");
        A03 = mhm2;
        MHM mhm3 = new MHM("None", 2, "none");
        A04 = mhm3;
        MHM[] mhmArr = {mhm, mhm2, mhm3};
        A01 = mhmArr;
        A00 = AbstractC269016z.A00(mhmArr);
    }

    public MHM(String str, int i, String str2) {
        this.value = str2;
    }

    public static MHM valueOf(String str) {
        return (MHM) Enum.valueOf(MHM.class, str);
    }

    public static MHM[] values() {
        return (MHM[]) A01.clone();
    }
}
