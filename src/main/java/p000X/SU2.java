package p000X;

import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SU2 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SU2[] A01;
    public static final SU2 A02;
    public static final SU2 A03;

    static {
        SU2 su2 = new SU2(ServerW3CShippingAddressConstants.DEFAULT, 0);
        A02 = su2;
        SU2 su22 = new SU2("Destructive", 1);
        A03 = su22;
        SU2[] su2Arr = {su2, su22};
        A01 = su2Arr;
        A00 = AbstractC269016z.A00(su2Arr);
    }

    public SU2(String str, int i) {
    }

    public static SU2 valueOf(String str) {
        return (SU2) Enum.valueOf(SU2.class, str);
    }

    public static SU2[] values() {
        return (SU2[]) A01.clone();
    }
}
