package p000X;

import android.text.TextUtils;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01914;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Locale;

/* loaded from: classes10.dex */
public abstract class Q10 {
    public static int A00(String str, boolean z, boolean z2) {
        Integer num;
        String str2;
        if (TextUtils.isEmpty(str)) {
            num = C0RG.A0j;
        } else {
            Integer[] numArrA00 = C0RG.A00(6);
            int length = numArrA00.length;
            for (int i = 0; i < length; i++) {
                num = numArrA00[i];
                switch (num.intValue()) {
                    case 1:
                        str2 = "HOTEL";
                        break;
                    case 2:
                        str2 = "OUTDOOR";
                        break;
                    case 3:
                        str2 = "RESTAURANT";
                        break;
                    case 4:
                        str2 = "SHOPPING";
                        break;
                    case 5:
                        str2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                        break;
                    default:
                        str2 = "ENTERTAINMENT";
                        break;
                }
                Locale locale = Locale.US;
                if (!str2.toLowerCase(locale).equals(str.toLowerCase(locale))) {
                }
            }
            num = C0RG.A0j;
        }
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? z ? C01892.lls_drop_pin : C01914.pin : z ? z2 ? C01914.lls_shop_pin_selected : C01914.lls_shop_pin : C01914.lls_shop_icon : z ? z2 ? C01914.lls_restaurant_pin_selected : C01914.lls_restaurant_pin : C01914.lls_restaurant_icon : z ? z2 ? C01914.lls_park_pin_selected : C01914.lls_park_pin : C01914.lls_park_icon : z ? z2 ? C01914.lls_building_pin_selected : C01914.lls_building_pin : C01914.lls_building_icon : z ? z2 ? C01914.lls_entertainment_pin_selected : C01914.lls_entertainment_pin : C01914.lls_entertainment_icon;
    }
}
