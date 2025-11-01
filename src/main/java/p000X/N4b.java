package p000X;

import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;

/* loaded from: classes9.dex */
public abstract class N4b {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "default";
            case 2:
                return "prefetch";
            case 3:
                return "vault";
            case 4:
                return "vault_re_opt_in";
            case 5:
                return "ads_billing";
            default:
                return "re_opt_in";
        }
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return ServerW3CShippingAddressConstants.DEFAULT;
            case 2:
                return "Prefetch";
            case 3:
                return "Vault";
            case 4:
                return "VaultReOptIn";
            case 5:
                return "AdsBilling";
            default:
                return "ReOptIn";
        }
    }
}
