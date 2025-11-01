package p000X;

import com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.onlinepayment.P2mOnlinePaymentXMAHandler$ActionContentBlob$Companion;
import java.util.Map;
import kotlinx.serialization.Serializable;
import redex.C$StoreFenceHelper;

@Serializable
/* renamed from: X.EsE */
/* loaded from: classes7.dex */
public final class C31764EsE extends C0JW {
    public static final C47R[] A01;
    public static final P2mOnlinePaymentXMAHandler$ActionContentBlob$Companion Companion = new P2mOnlinePaymentXMAHandler$ActionContentBlob$Companion();
    public Map A00 = null;

    static {
        C5IV c5iv = C5IV.A01;
        A01 = new C47R[]{new C111075It(c5iv, c5iv)};
    }

    public C31764EsE() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ActionContentBlob(extra_data=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
