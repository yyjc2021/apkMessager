package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CL5 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CL5[] A01;
    public static final CL5 A02;
    public static final CL5 A03;
    public static final CL5 A04;
    public static final CL5 A05;
    public final int value;

    static {
        CL5 cl5 = new CL5("EVERYONE", 0, 0);
        A02 = cl5;
        CL5 cl52 = new CL5("FRIENDS", 1, 1);
        A03 = cl52;
        CL5 cl53 = new CL5("ONLY_ME", 2, 2);
        A04 = cl53;
        CL5 cl54 = new CL5(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 3, -1);
        A05 = cl54;
        CL5[] cl5Arr = {cl5, cl52, cl53, cl54};
        A01 = cl5Arr;
        A00 = AbstractC269016z.A00(cl5Arr);
    }

    public CL5(String str, int i, int i2) {
        this.value = i2;
    }

    public static CL5 valueOf(String str) {
        return (CL5) Enum.valueOf(CL5.class, str);
    }

    public static CL5[] values() {
        return (CL5[]) A01.clone();
    }
}
