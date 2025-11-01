package p000X;

import com.facebook.acra.criticaldata.CriticalAppData;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHI {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MHI[] A01;
    public static final MHI A02;
    public static final MHI A03;
    public final String prefPrefix;

    static {
        MHI mhi = new MHI(CriticalAppData.DEVICE_ID, 0, "device_id");
        A02 = mhi;
        MHI mhi2 = new MHI("MACHINE_ID", 1, "machine_id");
        A03 = mhi2;
        MHI[] mhiArr = {mhi, mhi2, new MHI("ANDROID_ID", 2, "android_id")};
        A01 = mhiArr;
        A00 = AbstractC269016z.A00(mhiArr);
    }

    public MHI(String str, int i, String str2) {
        this.prefPrefix = str2;
    }

    public static MHI valueOf(String str) {
        return (MHI) Enum.valueOf(MHI.class, str);
    }

    public static MHI[] values() {
        return (MHI[]) A01.clone();
    }
}
