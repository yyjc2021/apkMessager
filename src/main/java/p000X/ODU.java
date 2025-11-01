package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;

/* loaded from: classes9.dex */
public final class ODU implements Runnable {
    public static final String __redex_internal_original_name = "BaseErrorHandler$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ServiceException A01;
    public final /* synthetic */ MWQ A02;

    public ODU(FbUserSession fbUserSession, ServiceException serviceException, MWQ mwq) {
        this.A02 = mwq;
        this.A00 = fbUserSession;
        this.A01 = serviceException;
    }

    @Override // java.lang.Runnable
    public void run() {
        ApiErrorResult apiErrorResultA0A;
        MWQ mwq = this.A02;
        FbUserSession fbUserSession = this.A00;
        ServiceException serviceException = this.A01;
        C125865w9 c125865w9 = (C125865w9) C28231Dh.A01(mwq.A00, 49309);
        if (mwq.A00(fbUserSession, serviceException, (serviceException.errorCode != EnumC37701k2.API_ERROR || (apiErrorResultA0A = AbstractC44811L6q.A0A(serviceException)) == null) ? 1 : apiErrorResultA0A.A00())) {
            return;
        }
        c125865w9.A02(c125865w9.A04(serviceException));
    }
}
