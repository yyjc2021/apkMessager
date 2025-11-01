package p000X;

import com.facebookpay.offsite.models.message.OffsiteShippingType$Companion;
import kotlin.Deprecated;

@Deprecated(message = "To be replaced with FulfillmentType")
/* renamed from: X.MhV, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47400MhV {
    public static Integer A00(String str) {
        if (str.equals("SHIPPING")) {
            return C0RG.A00;
        }
        if (str.equals(OffsiteShippingType$Companion.DELIVERY)) {
            return C0RG.A01;
        }
        if (str.equals("PICKUP")) {
            return C0RG.A0C;
        }
        throw AnonymousClass001.A0L(str);
    }
}
