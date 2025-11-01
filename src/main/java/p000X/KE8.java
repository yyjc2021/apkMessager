package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.runtimepermissions.RequestPermissionsConfig;

/* loaded from: classes8.dex */
public final class KE8 implements UBW {

    /* renamed from: $t */
    public final int f2401$t;
    public final Object A00;

    public KE8(Object obj, int i) {
        this.f2401$t = i;
        this.A00 = obj;
    }

    @Override // p000X.UBW
    public void onClick(View view) {
        if (this.f2401$t != 0) {
            C38822Iac c38822Iac = (C38822Iac) this.A00;
            C6F3 c6f3 = new C6F3();
            c6f3.A03 = c38822Iac.requireContext().getString(2132034276);
            c6f3.A00 = 2;
            RequestPermissionsConfig requestPermissionsConfig = new RequestPermissionsConfig(c6f3);
            InterfaceC165107nL interfaceC165107nL = c38822Iac.A03;
            if (interfaceC165107nL == null) {
                C24750yX.A0O("runtimePermissionsManager");
                throw C0RU.createAndThrow();
            }
            interfaceC165107nL.AHe(requestPermissionsConfig, new C39007Ief(c38822Iac, 2), AbstractC105624xc.A00);
            return;
        }
        C38821Iab c38821Iab = (C38821Iab) this.A00;
        C0M4 c0m4 = c38821Iab.A06;
        c38821Iab.A04 = !((C41736Jmh) c0m4.get()).A02();
        C41736Jmh c41736Jmh = (C41736Jmh) c0m4.get();
        FbUserSession fbUserSession = c38821Iab.A00;
        AnonymousClass066.A00(fbUserSession);
        c41736Jmh.A00(fbUserSession, c38821Iab.A04);
        JXV jxv = c38821Iab.A03;
        FbUserSession fbUserSession2 = c38821Iab.A00;
        boolean z = c38821Iab.A04;
        C62112rg c62112rgA0A = C18O.A0A(jxv.A01(), C18M.A00(1033));
        if (c62112rgA0A.isSampled()) {
            AbstractC36436HSr.A1I(c62112rgA0A);
            C37684Hux c37684Hux = new C37684Hux();
            c37684Hux.A03("opt_in", Boolean.valueOf(z));
            AbstractC36439HSu.A1H(c37684Hux, c62112rgA0A, fbUserSession2);
            JXV.A00(c62112rgA0A, jxv);
        }
        c38821Iab.A1d();
    }
}
