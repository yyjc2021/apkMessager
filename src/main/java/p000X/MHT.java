package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHT {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ MHT[] A02;
    public static final MHT A03;
    public static final MHT A04;
    public final String status;

    static {
        MHT mht = new MHT("FINAL", 0, "FINAL");
        A04 = mht;
        MHT mht2 = new MHT("ESTIMATED", 1, "ESTIMATED");
        A03 = mht2;
        MHT[] mhtArr = {mht, mht2, new MHT(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 2, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)};
        A02 = mhtArr;
        A01 = AbstractC269016z.A00(mhtArr);
        MHT[] mhtArrValues = values();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC22361AkM.A01(mhtArrValues.length));
        for (MHT mht3 : mhtArrValues) {
            linkedHashMapA0s.put(mht3.status, mht3);
        }
        A00 = linkedHashMapA0s;
    }

    public MHT(String str, int i, String str2) {
        this.status = str2;
    }

    public static MHT valueOf(String str) {
        return (MHT) Enum.valueOf(MHT.class, str);
    }

    public static MHT[] values() {
        return (MHT[]) A02.clone();
    }
}
