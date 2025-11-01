package p000X;

import com.facebook.payments.shipping.model.MailingAddress;
import com.facebook.payments.shipping.model.SimpleMailingAddress;

/* renamed from: X.MgE */
/* loaded from: classes9.dex */
public abstract class AbstractC47326MgE {
    public static String A00(MailingAddress mailingAddress) {
        SimpleMailingAddress simpleMailingAddress = (SimpleMailingAddress) mailingAddress;
        return AbstractC29281Ij.A0A(simpleMailingAddress.mBuilding) ? "" : AbstractC10760Rg.A0Z(", ", simpleMailingAddress.mBuilding);
    }
}
