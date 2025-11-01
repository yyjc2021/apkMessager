package p000X;

import android.os.Bundle;
import com.facebookpay.logging.FBPayLoggerData;
import com.fbpay.auth.models.AuthTicketType;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class N6W {
    public static MPX A00(FBPayLoggerData fBPayLoggerData, String str) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("AUTH_METHOD_TYPE", "PIN");
        bundleA0G.putString("PAYMENT_TYPE", str);
        bundleA0G.putParcelable("logger_data", fBPayLoggerData);
        MPX mpx = new MPX();
        mpx.A00 = bundleA0G;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mpx;
    }

    public static MPX A01(@AuthTicketType String str, String str2, String str3, List list) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("AUTH_METHOD_TYPE", str);
        bundleA0G.putString("PAYMENT_TYPE", str2);
        bundleA0G.putString("PAYMENT_LOGGING_ID", str3);
        bundleA0G.putStringArray("PTT_UTIL_CAP_NAMES", C18N.A1b(list, 0));
        AbstractC48731NOc.A03("VERIFY_BIO_TO_PAY", bundleA0G);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        bundleA0G.putParcelable("logger_data", new FBPayLoggerData(str3, str2, str3, null, AbstractC93764aE.A0e("sessionId", hashSetA0x, hashSetA0x)));
        MPX mpx = new MPX();
        mpx.A00 = bundleA0G;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mpx;
    }
}
