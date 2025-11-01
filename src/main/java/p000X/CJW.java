package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJW {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJW[] A01;
    public static final CJW A02;
    public static final CJW A03;
    public static final CJW A04;

    static {
        CJW cjw = new CJW(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A04 = cjw;
        CJW cjw2 = new CJW("BIIM_INBOX", 1);
        A02 = cjw2;
        CJW cjw3 = new CJW("OMNIPICKER", 2);
        A03 = cjw3;
        CJW[] cjwArr = {cjw, cjw2, cjw3};
        A01 = cjwArr;
        A00 = AbstractC269016z.A00(cjwArr);
    }

    public CJW(String str, int i) {
    }

    public static CJW valueOf(String str) {
        return (CJW) Enum.valueOf(CJW.class, str);
    }

    public static CJW[] values() {
        return (CJW[]) A01.clone();
    }
}
