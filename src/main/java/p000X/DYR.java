package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.runtimepermissions.RequestPermissionsConfig;

/* loaded from: classes6.dex */
public final class DYR implements InterfaceC30136E9w {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C39195Iiq A01;

    public DYR(FbUserSession fbUserSession, C39195Iiq c39195Iiq) {
        this.A01 = c39195Iiq;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC30136E9w
    public void Bu0() {
        ((L77) C273418w.A0D(this.A01.A0H)).A02();
    }

    @Override // p000X.InterfaceC30136E9w
    public void CSw() {
        C39195Iiq c39195Iiq = this.A01;
        C273418w.A0G(c39195Iiq.A0F);
        C6F3 c6f3 = new C6F3();
        Integer numA10 = AbstractC93734aB.A10();
        c6f3.A00 = numA10;
        c6f3.A01 = numA10;
        C39195Iiq.A02(c39195Iiq, new RequestPermissionsConfig(c6f3));
    }
}
