package p000X;

import com.facebook.fury.context.ReqContext;

/* renamed from: X.1Kh */
/* loaded from: classes2.dex */
public abstract class AbstractC29661Kh {
    public static volatile C29651Kg A00;

    public static void A00(Object obj) {
        if (A00 == null || obj == null || !(obj instanceof ReqContext)) {
            return;
        }
        ((ReqContext) obj).close();
    }
}
