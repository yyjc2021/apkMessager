package p000X;

import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.66K, reason: invalid class name */
/* loaded from: classes4.dex */
public class C66K implements InterfaceC90054Ia {
    public C105094wT A00;

    public C66K(C105094wT c105094wT) {
        SystemClock.uptimeMillis();
        this.A00 = c105094wT;
    }

    @Override // p000X.InterfaceC876145y
    public void CMZ(String str, String str2, String str3) {
    }

    @Override // p000X.InterfaceC876145y
    public void CMb(String str, String str2, Map map) {
    }

    @Override // p000X.InterfaceC876145y
    public void CMd(String str, String str2, Throwable th, Map map) {
    }

    @Override // p000X.InterfaceC876145y
    public void CMf(String str, String str2, Map map) {
    }

    @Override // p000X.InterfaceC876145y
    public void CMh(String str, String str2) {
    }

    @Override // p000X.InterfaceC90054Ia
    public void CPX(String str) {
    }

    @Override // p000X.InterfaceC90054Ia
    public void CPj(C2CD c2cd, String str, Throwable th, boolean z) {
        C40899JXc c40899JXc;
        if (this instanceof C6Q0) {
            C24750yX.A0G(c2cd, 0);
            C24750yX.A0G(th, 2);
            C39242IkF c39242IkF = ((C6Q0) this).A00;
            String message = th.getMessage();
            C38775IYn c38775IYn = new C38775IYn();
            c38775IYn.A01 = false;
            c38775IYn.A00 = message;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c39242IkF.A0A = c38775IYn;
            JQ7 jq7 = c39242IkF.A09;
            if (jq7 != null) {
                Object tag = c39242IkF.getTag();
                JVP jvp = jq7.A01.A07;
                if (jvp != null) {
                    int i = jq7.A00;
                    C40995JaQ c40995JaQ = jvp.A00;
                    if (c40995JaQ.A0B != null && (c40995JaQ.A01 == i || !C18N.A1X(C1CO.A03(), 72340744051889989L))) {
                        View viewA02 = c40995JaQ.A02(c40995JaQ.A03.A0I());
                        Object tag2 = viewA02 != null ? viewA02.getTag() : null;
                        if ((tag == null || tag.equals(tag2)) && (c40899JXc = c40995JaQ.A0B) != null) {
                            c40899JXc.A01(c38775IYn);
                        }
                    }
                }
            }
            ThreadKey threadKey = c39242IkF.A0D;
            if (threadKey == null || threadKey.A15()) {
                C273418w.A0G(c39242IkF.A05);
                Uri uri = c2cd.A05;
                C24750yX.A0C(uri);
                String queryParameter = uri.getQueryParameter("rl");
                if (queryParameter != null && Integer.parseInt(queryParameter) != 2) {
                    return;
                }
            }
            ((C1CI) C272118f.A01(16424)).A06(new RunnableC42929KRh(c39242IkF));
        }
    }

    @Override // p000X.InterfaceC90054Ia
    public void CPq(C2CD c2cd, Object obj, String str, boolean z) {
    }

    @Override // p000X.InterfaceC90054Ia
    public void CPs(C2CD c2cd, String str, boolean z) {
    }

    @Override // p000X.InterfaceC876145y
    public void Cbt(String str, String str2, boolean z) {
    }

    @Override // p000X.InterfaceC876145y
    public boolean Cri(String str) {
        return false;
    }
}
