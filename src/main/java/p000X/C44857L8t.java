package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;

/* renamed from: X.L8t, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44857L8t extends C4N4 {
    public static final String __redex_internal_original_name = "GetFcmTokenRegistrarJobLogic";
    public final C273418w A00;

    /* JADX WARN: Illegal instructions before constructor call */
    @NeverInline
    public C44857L8t() {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        super(contextA0H);
        this.A00 = C273318u.A00(65552);
    }

    @Override // p000X.C4N4
    public boolean A03(int i) {
        if (((C5JC) C272118f.A01(131152)).BbZ()) {
            return C0RG.A00 != C5JD.A00((C5JD) C272118f.A01(131156));
        }
        return false;
    }

    @Override // p000X.C4N4
    public boolean A04(Bundle bundle, InterfaceC50450OTf interfaceC50450OTf, int i) {
        Executor executorA0E;
        Runnable runnableC50159OEt;
        C24750yX.A0G(interfaceC50450OTf, 2);
        String string = bundle != null ? bundle.getString("serviceType") : null;
        String string2 = bundle != null ? bundle.getString("reason", "") : "";
        C32141Yf c32141Yf = (C32141Yf) C272118f.A01(16639);
        EnumC32161Yh enumC32161Yh = EnumC32161Yh.FCM;
        C5JF c5jfA01 = c32141Yf.A01(enumC32161Yh);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A00);
        if (string != null) {
            try {
                if (EnumC32161Yh.valueOf(string) == enumC32161Yh && ((C5JC) C272118f.A01(131152)).BbZ()) {
                    C5JD c5jd = (C5JD) C272118f.A01(131156);
                    if (i == R.id.jobscheduler_push_fcm_registrar_refresh_fcm_token_service) {
                        C24750yX.A0G(fbUserSessionA04, 0);
                        C24750yX.A0G(string2, 2);
                        executorA0E = C273418w.A0E(c5jd.A05);
                        runnableC50159OEt = new RunnableC50158OEs(fbUserSessionA04, interfaceC50450OTf, c5jd, string2);
                    } else {
                        if (C0RG.A00 == C5JD.A00(c5jd)) {
                            AbstractC58892l4.A02();
                            return false;
                        }
                        C24750yX.A0G(fbUserSessionA04, 0);
                        C24750yX.A0G(string2, 2);
                        executorA0E = C273418w.A0E(c5jd.A05);
                        runnableC50159OEt = new RunnableC50159OEt(fbUserSessionA04, interfaceC50450OTf, c5jd, string2);
                    }
                    executorA0E.execute(runnableC50159OEt);
                    AbstractC58892l4.A02();
                    return true;
                }
            } catch (IllegalArgumentException e) {
                String strA0x = AbstractC10760Rg.A0x("Got IllegalArgumentException serviceType: ", string, ", ", e.getMessage());
                C18960nH.A0Q(__redex_internal_original_name, e, strA0x);
                c5jfA01.A08(strA0x, string2);
                AbstractC58892l4.A01();
                return false;
            }
        }
        String strA0Z = AbstractC10760Rg.A0Z("serviceType is not FCM or FCM is not supported, serviceTypeString: ", string);
        C18960nH.A0E(__redex_internal_original_name, strA0Z);
        c5jfA01.A08(strA0Z, string2);
        AbstractC58892l4.A00();
        return false;
    }
}
