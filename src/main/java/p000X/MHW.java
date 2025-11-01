package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHW {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MHW[] A01;
    public static final MHW A02;
    public static final MHW A03;
    public static final MHW A04;
    public static final MHW A05;
    public final String value;

    static {
        MHW mhw = new MHW("Contact", 0, "CONTACT_AUTOFILL");
        A03 = mhw;
        MHW mhw2 = new MHW("Payment", 1, "PAYMENT_AUTOFILL");
        A05 = mhw2;
        MHW mhw3 = new MHW("Billing", 2, "BILLING_AUTOFILL");
        A02 = mhw3;
        MHW mhw4 = new MHW("Hybrid", 3, "CONTACT_AND_PAYMENT_AUTOFILL");
        A04 = mhw4;
        MHW[] mhwArr = {mhw, mhw2, mhw3, mhw4};
        A01 = mhwArr;
        A00 = AbstractC269016z.A00(mhwArr);
    }

    public MHW(String str, int i, String str2) {
        this.value = str2;
    }

    public static MHW valueOf(String str) {
        return (MHW) Enum.valueOf(MHW.class, str);
    }

    public static MHW[] values() {
        return (MHW[]) A01.clone();
    }
}
