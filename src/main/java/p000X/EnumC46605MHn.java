package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* renamed from: X.MHn */
/* loaded from: classes9.dex */
public final class EnumC46605MHn extends Enum {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC46605MHn[] A02;
    public static final EnumC46605MHn A03;
    public static final EnumC46605MHn A04;
    public static final EnumC46605MHn A05;
    public static final EnumC46605MHn A06;
    public static final EnumC46605MHn A07;
    public static final EnumC46605MHn A08;
    public static final EnumC46605MHn A09;
    public static final EnumC46605MHn A0A;
    public static final EnumC46605MHn A0B;
    public final String serverValue;

    static {
        EnumC46605MHn enumC46605MHn = new EnumC46605MHn("PASSWORD", 0, "Password");
        A0A = enumC46605MHn;
        EnumC46605MHn enumC46605MHn2 = new EnumC46605MHn("NONCE", 1, "Nonce");
        A08 = enumC46605MHn2;
        EnumC46605MHn enumC46605MHn3 = new EnumC46605MHn("LOCALAUTH", 2, "LocalAuth");
        A07 = enumC46605MHn3;
        EnumC46605MHn enumC46605MHn4 = new EnumC46605MHn("IG_SSO", 3, "IG_SSO");
        A06 = enumC46605MHn4;
        EnumC46605MHn enumC46605MHn5 = new EnumC46605MHn("FB_SSO", 4, "FB_SSO");
        A05 = enumC46605MHn5;
        EnumC46605MHn enumC46605MHn6 = new EnumC46605MHn("OPENID", 5, "OpenID");
        A09 = enumC46605MHn6;
        EnumC46605MHn enumC46605MHn7 = new EnumC46605MHn("ACCOUNT_RECOVERY_CODE", 6, "AccountRecoveryCode");
        A03 = enumC46605MHn7;
        EnumC46605MHn enumC46605MHn8 = new EnumC46605MHn("AUTO_LOGIN_VIA_BROWSER", 7, "AutoLoginViaBrowser");
        A04 = enumC46605MHn8;
        EnumC46605MHn enumC46605MHn9 = new EnumC46605MHn(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 8, "Unknown");
        A0B = enumC46605MHn9;
        EnumC46605MHn[] enumC46605MHnArr = {enumC46605MHn, enumC46605MHn2, enumC46605MHn3, enumC46605MHn4, enumC46605MHn5, enumC46605MHn6, enumC46605MHn7, enumC46605MHn8, enumC46605MHn9};
        A02 = enumC46605MHnArr;
        A01 = AbstractC269016z.A00(enumC46605MHnArr);
        EnumC46605MHn[] enumC46605MHnArrValues = values();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC22361AkM.A01(enumC46605MHnArrValues.length));
        for (EnumC46605MHn enumC46605MHn10 : enumC46605MHnArrValues) {
            linkedHashMapA0s.put(enumC46605MHn10.serverValue, enumC46605MHn10);
        }
        A00 = linkedHashMapA0s;
    }

    public EnumC46605MHn(String str, int i, String str2) {
        super(str, i);
        this.serverValue = str2;
    }

    public static EnumC46605MHn valueOf(String str) {
        return (EnumC46605MHn) Enum.valueOf(EnumC46605MHn.class, str);
    }

    public static EnumC46605MHn[] values() {
        return (EnumC46605MHn[]) A02.clone();
    }
}
