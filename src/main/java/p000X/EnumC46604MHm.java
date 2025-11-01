package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* renamed from: X.MHm */
/* loaded from: classes9.dex */
public final class EnumC46604MHm extends Enum {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC46604MHm[] A02;
    public static final EnumC46604MHm A03;
    public static final EnumC46604MHm A04;
    public static final EnumC46604MHm A05;
    public static final EnumC46604MHm A06;
    public static final EnumC46604MHm A07;
    public static final EnumC46604MHm A08;
    public static final EnumC46604MHm A09;
    public static final EnumC46604MHm A0A;
    public final String serverValue;

    static {
        EnumC46604MHm enumC46604MHm = new EnumC46604MHm("LOGIN", 0, "Login");
        A08 = enumC46604MHm;
        EnumC46604MHm enumC46604MHm2 = new EnumC46604MHm("REGISTRATION", 1, "Registration");
        A09 = enumC46604MHm2;
        EnumC46604MHm enumC46604MHm3 = new EnumC46604MHm("ACCOUNT_RECOVERY", 2, "AccountRecovery");
        A03 = enumC46604MHm3;
        EnumC46604MHm enumC46604MHm4 = new EnumC46604MHm("AYMH", 3, "AccountsYouMayHave");
        A05 = enumC46604MHm4;
        EnumC46604MHm enumC46604MHm5 = new EnumC46604MHm("EAR", 4, "ExtendedAccountRecovery");
        A06 = enumC46604MHm5;
        EnumC46604MHm enumC46604MHm6 = new EnumC46604MHm("EPSILONMAGICLINK", 5, "EpsilonMagicLink");
        A07 = enumC46604MHm6;
        EnumC46604MHm enumC46604MHm7 = new EnumC46604MHm("AUTO_LOGIN_VIA_BROWSER", 6, "AutoLoginViaBrowser");
        A04 = enumC46604MHm7;
        EnumC46604MHm enumC46604MHm8 = new EnumC46604MHm(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 7, "Unknown");
        A0A = enumC46604MHm8;
        EnumC46604MHm[] enumC46604MHmArr = {enumC46604MHm, enumC46604MHm2, enumC46604MHm3, enumC46604MHm4, enumC46604MHm5, enumC46604MHm6, enumC46604MHm7, enumC46604MHm8};
        A02 = enumC46604MHmArr;
        A01 = AbstractC269016z.A00(enumC46604MHmArr);
        EnumC46604MHm[] enumC46604MHmArrValues = values();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC22361AkM.A01(enumC46604MHmArrValues.length));
        for (EnumC46604MHm enumC46604MHm9 : enumC46604MHmArrValues) {
            linkedHashMapA0s.put(enumC46604MHm9.serverValue, enumC46604MHm9);
        }
        A00 = linkedHashMapA0s;
    }

    public EnumC46604MHm(String str, int i, String str2) {
        super(str, i);
        this.serverValue = str2;
    }

    public static EnumC46604MHm valueOf(String str) {
        return (EnumC46604MHm) Enum.valueOf(EnumC46604MHm.class, str);
    }

    public static EnumC46604MHm[] values() {
        return (EnumC46604MHm[]) A02.clone();
    }
}
