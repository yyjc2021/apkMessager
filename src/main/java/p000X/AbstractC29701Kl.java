package p000X;

import com.facebook.fury.context.ReqContext;

/* renamed from: X.1Kl */
/* loaded from: classes2.dex */
public abstract class AbstractC29701Kl {
    public static volatile C29691Kk A00;

    public static final void A00(Object obj) {
        if (obj == null || A00 == null || C0w1.A00() == C0w0.NONE || !C28581Fi.A06 || !(obj instanceof ReqContext)) {
            return;
        }
        ((ReqContext) obj).close();
    }
}
