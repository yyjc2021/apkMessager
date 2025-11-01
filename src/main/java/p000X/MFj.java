package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MFj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MFj[] A01;
    public static final MFj A02;
    public static final MFj A03;

    static {
        MFj mFj = new MFj("UNKNOWN_IN_APP_MESSAGE_CATEGORY_ID", 0);
        A03 = mFj;
        MFj mFj2 = new MFj("TRANSACTIONAL", 1);
        A02 = mFj2;
        MFj[] mFjArr = {mFj, mFj2};
        A01 = mFjArr;
        A00 = AbstractC269016z.A00(mFjArr);
    }

    public MFj(String str, int i) {
    }

    public static MFj valueOf(String str) {
        return (MFj) Enum.valueOf(MFj.class, str);
    }

    public static MFj[] values() {
        return (MFj[]) A01.clone();
    }
}
