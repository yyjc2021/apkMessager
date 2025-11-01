package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SGr extends AbstractC878046y {
    public static final TSA A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        TSA tsa = new TSA();
        tsa.A03 = fbUserSessionA0A;
        tsa.A04 = AbstractC93754aD.A0Q(163891);
        tsa.A06 = AbstractC93754aD.A0Q(163892);
        tsa.A05 = C273318u.A00(163932);
        List listSynchronizedList = Collections.synchronizedList(AnonymousClass001.A0t());
        C24750yX.A0C(listSynchronizedList);
        tsa.A0D = listSynchronizedList;
        List listSynchronizedList2 = Collections.synchronizedList(AnonymousClass001.A0t());
        C24750yX.A0C(listSynchronizedList2);
        tsa.A0C = listSynchronizedList2;
        tsa.A0A = C18N.A0c();
        tsa.A09 = Capabilities.A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tsa;
    }
}
