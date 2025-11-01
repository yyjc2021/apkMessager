package p000X;

import com.facebookpay.logging.LoggingPolicy;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mjk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47522Mjk {
    public static final LoggingPolicy A00;

    static {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        LoggingPolicy loggingPolicy = new LoggingPolicy();
        loggingPolicy.A00 = "payments_offsite_partners";
        loggingPolicy.A01 = arrayListA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = loggingPolicy;
    }
}
