package p000X;

import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SU0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SU0[] A01;
    public static final SU0 A02;
    public static final SU0 A03;

    static {
        SU0 su0 = new SU0(ServerW3CShippingAddressConstants.DEFAULT, 0);
        A02 = su0;
        SU0 su02 = new SU0("Destructive", 1);
        A03 = su02;
        SU0[] su0Arr = {su0, su02};
        A01 = su0Arr;
        A00 = AbstractC269016z.A00(su0Arr);
    }

    public SU0(String str, int i) {
    }

    public static SU0 valueOf(String str) {
        return (SU0) Enum.valueOf(SU0.class, str);
    }

    public static SU0[] values() {
        return (SU0[]) A01.clone();
    }
}
