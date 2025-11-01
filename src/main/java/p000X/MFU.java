package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MFU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MFU[] A01;
    public static final MFU A02;

    static {
        MFU mfu = new MFU("APP_FACEBOOK", 0);
        A02 = mfu;
        MFU[] mfuArr = {mfu, new MFU("APP_INSTAGRAM", 1)};
        A01 = mfuArr;
        A00 = AbstractC269016z.A00(mfuArr);
    }

    public MFU(String str, int i) {
    }

    public static MFU valueOf(String str) {
        return (MFU) Enum.valueOf(MFU.class, str);
    }

    public static MFU[] values() {
        return (MFU[]) A01.clone();
    }
}
