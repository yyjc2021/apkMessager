package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;

/* renamed from: X.EYl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30626EYl extends N1H {

    /* renamed from: $t */
    public final int f1716$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C30626EYl(Resources resources, FbUserSession fbUserSession, InterfaceC36372HPx interfaceC36372HPx, C32878Fds c32878Fds, int i) {
        this.f1716$t = i;
        this.A00 = interfaceC36372HPx;
        this.A03 = c32878Fds;
        this.A01 = fbUserSession;
        this.A02 = resources;
    }

    @Override // p000X.N1H
    public void A01(OperationResult operationResult) {
        ((InterfaceC36372HPx) this.A00).Bzu();
    }

    @Override // p000X.N1H
    public void A02(ServiceException serviceException) {
        C24750yX.A0G(serviceException, 0);
        InterfaceC36372HPx interfaceC36372HPx = (InterfaceC36372HPx) this.A00;
        if (interfaceC36372HPx.D8h()) {
            C32878Fds c32878Fds = (C32878Fds) this.A03;
            Resources resources = (Resources) this.A02;
            C24750yX.A0F(resources);
            C125865w9 c125865w9 = (C125865w9) AbstractC165627oS.A12((Context) AbstractC93744aC.A0f(c32878Fds.A02, 66026), 49309);
            GD1 gd1 = new GD1(resources);
            gd1.A05 = ECG.A0x(resources);
            gd1.A03 = serviceException;
            c32878Fds.A00 = c125865w9.A01(c125865w9.A00, new GRP(gd1));
        }
        interfaceC36372HPx.Bzp(serviceException);
    }
}
