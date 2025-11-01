package p000X;

import android.os.Handler;
import com.facebook.fury.context.ReqContextTypeResolver;

/* renamed from: X.1Kf */
/* loaded from: classes2.dex */
public abstract class AbstractC29641Kf {
    public static volatile C29631Ke A00;

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC873444p A00(InterfaceC873444p interfaceC873444p) {
        C24750yX.A0G(interfaceC873444p, 0);
        if (A00 == null || (interfaceC873444p instanceof C45q)) {
            return interfaceC873444p;
        }
        if (interfaceC873444p instanceof Handler) {
            return new C44521xV((Handler) interfaceC873444p, ReqContextTypeResolver.sProvider == null ? 0 : 1);
        }
        return new C81313q5(interfaceC873444p);
    }
}
