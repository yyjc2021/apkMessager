package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeT[] A01;
    public static final PeT A02;
    public static final PeT A03;
    public static final PeT A04;
    public static final PeT A05;

    static {
        PeT peT = new PeT(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A05 = peT;
        PeT peT2 = new PeT("MULTI_PHOTO", 1);
        A03 = peT2;
        PeT peT3 = new PeT("DRAWABLE", 2);
        A02 = peT3;
        PeT peT4 = new PeT("NO_INPUT", 3);
        A04 = peT4;
        PeT[] peTArr = {peT, peT2, peT3, peT4};
        A01 = peTArr;
        A00 = AbstractC269016z.A00(peTArr);
    }

    public PeT(String str, int i) {
    }

    public static PeT valueOf(String str) {
        return (PeT) Enum.valueOf(PeT.class, str);
    }

    public static PeT[] values() {
        return (PeT[]) A01.clone();
    }
}
