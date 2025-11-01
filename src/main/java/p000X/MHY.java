package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHY {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ MHY[] A02;
    public static final MHY A03;
    public static final MHY A04;
    public static final MHY A05;
    public final int status;

    static {
        MHY mhy = new MHY("PENDING", 0, 0);
        A04 = mhy;
        MHY mhy2 = new MHY("SUCCESS", 1, 1);
        A05 = mhy2;
        MHY mhy3 = new MHY("FAILURE", 2, 2);
        A03 = mhy3;
        MHY[] mhyArr = {mhy, mhy2, mhy3};
        A02 = mhyArr;
        A01 = AbstractC269016z.A00(mhyArr);
        MHY[] mhyArrValues = values();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC22361AkM.A01(mhyArrValues.length));
        for (MHY mhy4 : mhyArrValues) {
            linkedHashMapA0s.put(Integer.valueOf(mhy4.status), mhy4);
        }
        A00 = linkedHashMapA0s;
    }

    public MHY(String str, int i, int i2) {
        this.status = i2;
    }

    public static MHY valueOf(String str) {
        return (MHY) Enum.valueOf(MHY.class, str);
    }

    public static MHY[] values() {
        return (MHY[]) A02.clone();
    }
}
