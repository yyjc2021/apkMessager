package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLV[] A01;
    public static final FLV A02;
    public static final FLV A03;
    public static final FLV A04;
    public static final FLV A05;
    public static final FLV A06;

    /* renamed from: id */
    public final int f1746id;

    static {
        FLV flv = new FLV(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, 0);
        A05 = flv;
        FLV flv2 = new FLV("USER", 1, 1);
        A06 = flv2;
        FLV flv3 = new FLV("CELEB", 2, 2);
        A02 = flv3;
        FLV flv4 = new FLV("MESSAGES", 3, 3);
        A03 = flv4;
        FLV flv5 = new FLV("PAGES", 4, 4);
        A04 = flv5;
        FLV[] flvArr = {flv, flv2, flv3, flv4, flv5};
        A01 = flvArr;
        A00 = AbstractC269016z.A00(flvArr);
    }

    public FLV(String str, int i, int i2) {
        this.f1746id = i2;
    }

    public static FLV valueOf(String str) {
        return (FLV) Enum.valueOf(FLV.class, str);
    }

    public static FLV[] values() {
        return (FLV[]) A01.clone();
    }
}
