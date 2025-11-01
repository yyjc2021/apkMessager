package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.1Vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC31671Vv {
    public static AbstractC31671Vv A01;
    public long A00 = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized AbstractC31671Vv A00(UserFlowLogger userFlowLogger) {
        AbstractC31671Vv abstractC31671Vv;
        C34L c34l;
        AbstractC31671Vv abstractC31671Vv2 = A01;
        abstractC31671Vv = abstractC31671Vv2;
        if (abstractC31671Vv2 == null) {
            if (userFlowLogger != null) {
                C31681Vw c31681Vw = new C31681Vw();
                c31681Vw.A00 = userFlowLogger;
                c34l = c31681Vw;
            } else {
                c34l = new C34L();
            }
            A01 = c34l;
            abstractC31671Vv = c34l;
        }
        return abstractC31671Vv;
    }

    public void A01() {
    }

    public void A02() {
    }
}
