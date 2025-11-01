package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;

/* renamed from: X.MgC */
/* loaded from: classes9.dex */
public abstract class AbstractC47324MgC {
    public static String A00(FbPaymentCard fbPaymentCard) {
        return StringFormatUtil.formatStrLocaleSafe("%s \u2022%s", fbPaymentCard.Ao1() != null ? "CB" : fbPaymentCard.Ao2().mPaymentCardType.humanReadableName, fbPaymentCard.AvQ());
    }
}
