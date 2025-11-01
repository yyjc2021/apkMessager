package p000X;

import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import kotlin.enums.EnumEntries;

/* loaded from: classes7.dex */
public final class FLM extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLM[] A01;
    public static final FLM A02;
    public static final FLM A03;
    public static final FLM A04;
    public final String type;

    static {
        FLM flm = new FLM("DEFAULT", 0, ServerW3CShippingAddressConstants.DEFAULT);
        A02 = flm;
        FLM flm2 = new FLM("RENTALS", 1, "Rentals");
        A03 = flm2;
        FLM flm3 = new FLM("VEHICLES", 2, "Vehicles");
        A04 = flm3;
        FLM[] flmArr = {flm, flm2, flm3};
        A01 = flmArr;
        A00 = AbstractC269016z.A00(flmArr);
    }

    public FLM(String str, int i, String str2) {
        super(str, i);
        this.type = str2;
    }

    public static FLM valueOf(String str) {
        return (FLM) Enum.valueOf(FLM.class, str);
    }

    public static FLM[] values() {
        return (FLM[]) A01.clone();
    }
}
