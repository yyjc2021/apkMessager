package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.WeakHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.D0c */
/* loaded from: classes6.dex */
public final class C27693D0c {
    public static CVR A00(Context context, FbUserSession fbUserSession, C62082rd c62082rd, GLS gls, C28045DJq c28045DJq) {
        int iA03 = AbstractC22357AkI.A03(fbUserSession, c28045DJq, 1);
        CVR cvr = new CVR();
        cvr.A00 = fbUserSession;
        cvr.A03 = gls;
        cvr.A01 = AbstractC93734aB.A0d();
        cvr.A02 = AbstractC165607oQ.A0P();
        C1071251k c1071251kA00 = C1071251k.A00();
        cvr.A06 = c1071251kA00;
        cvr.A05 = new ELJ(c62082rd);
        gls.A03(c28045DJq, 0, 250L);
        C0Js c0Js = (C0Js) C273418w.A0D(cvr.A02);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C273418w.A0D(cvr.A01);
        C24750yX.A0G(c0Js, 4);
        C24750yX.A0G(interfaceC17960lN, iA03);
        C28540DcU c28540DcU = new C28540DcU();
        c28540DcU.A01 = fbUserSession;
        c28540DcU.A00 = context;
        c28540DcU.A04 = gls;
        c28540DcU.A03 = c0Js;
        c28540DcU.A02 = interfaceC17960lN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C28346DVp c28346DVp = new C28346DVp();
        c28346DVp.A01 = c1071251kA00;
        c28346DVp.A00 = c28540DcU;
        c28346DVp.A02 = new WeakHashMap();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        cvr.A04 = c28346DVp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cvr;
    }
}
