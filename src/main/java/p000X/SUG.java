package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* loaded from: classes11.dex */
public final class SUG extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SUG[] A01;
    public static final SUG A02;
    public static final SUG A03;
    public static final SUG A04;

    static {
        SUG sug = new SUG(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A04 = sug;
        SUG sug2 = new SUG("NETWORK_FAILURE", 1);
        A02 = sug2;
        SUG sug3 = new SUG("STORAGE_INSUFFICIENT", 2);
        A03 = sug3;
        SUG[] sugArr = {sug, sug2, sug3};
        A01 = sugArr;
        A00 = AbstractC269016z.A00(sugArr);
    }

    public SUG(String str, int i) {
        super(str, i);
    }

    public static SUG valueOf(String str) {
        return (SUG) Enum.valueOf(SUG.class, str);
    }

    public static SUG[] values() {
        return (SUG[]) A01.clone();
    }
}
