package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public final class AMF implements InterfaceC22066Af2 {
    public final C273418w A00;
    public final FbUserSession A01;
    public final ThreadKey A02;

    public AMF(FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1I(threadKey, fbUserSession);
        this.A02 = threadKey;
        this.A01 = fbUserSession;
        this.A00 = C273318u.A00(69191);
    }

    @Override // p000X.InterfaceC22066Af2
    public void Ct1(S3Y s3y, InterfaceC164647mX interfaceC164647mX, Function2 function2) {
        Set setA1B;
        List list;
        C24750yX.A0I(s3y, interfaceC164647mX);
        C186288pk c186288pkA0U = AbstractC165607oQ.A0U(interfaceC164647mX, C5WI.A00);
        if (c186288pkA0U == null || (list = (List) c186288pkA0U.A00) == null) {
            setA1B = C18170lm.A00;
        } else {
            setA1B = AbstractC165607oQ.A1B();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                setA1B.add(((C7JL) it.next()).A02);
            }
        }
        ((C27529Cwl) C273418w.A0D(this.A00)).A00(this.A02, s3y, setA1B);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC12100Xa.A12(sbA0k, ", ", C18N.A0t(s3y.getContext(), 2132035549), "", setA1B, null, -1);
        s3y.announceForAccessibility(sbA0k);
    }
}
