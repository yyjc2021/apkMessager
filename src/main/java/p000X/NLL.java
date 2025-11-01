package p000X;

import com.facebook.fury.context.ReqContext;
import com.google.common.base.Absent;
import com.google.common.base.Optional;

/* loaded from: classes9.dex */
public final class NLL {
    public static final NLL A02 = new NLL(0);
    public final ThreadLocal A00;
    public volatile int A01;

    public NLL(int i) {
        this.A01 = -1;
        this.A00 = new C50280OKb();
    }

    public final Optional A00(ReqContext reqContext) {
        Optional optional = (Optional) this.A00.get();
        if (optional.isPresent() || (reqContext != null && this.A01 >= 0 && (optional = (Optional) reqContext.getObject(this.A01, 1)) != null && optional.isPresent())) {
            return optional;
        }
        Absent absent = Absent.INSTANCE;
        C24750yX.A0C(absent);
        return absent;
    }

    public NLL() {
        this(0);
    }
}
