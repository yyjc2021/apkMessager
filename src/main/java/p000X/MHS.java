package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MHS[] A01;
    public static final MHS A02;
    public static final MHS A03;
    public static final MHS A04;
    public final String type;

    static {
        MHS mhs = new MHS("ID_BACK", 0, "id_back");
        A02 = mhs;
        MHS mhs2 = new MHS("ID_FRONT", 1, "id_front");
        A03 = mhs2;
        MHS mhs3 = new MHS("SELFIE_PHOTO", 2, "selfie_photo");
        A04 = mhs3;
        MHS[] mhsArr = {mhs, mhs2, mhs3, new MHS("SELFIE_VIDEO", 3, "selfie_video")};
        A01 = mhsArr;
        A00 = AbstractC269016z.A00(mhsArr);
    }

    public MHS(String str, int i, String str2) {
        this.type = str2;
    }

    public static MHS valueOf(String str) {
        return (MHS) Enum.valueOf(MHS.class, str);
    }

    public static MHS[] values() {
        return (MHS[]) A01.clone();
    }
}
