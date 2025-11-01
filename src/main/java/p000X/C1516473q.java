package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Iterator;

/* renamed from: X.73q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1516473q {
    public static final C03R A08 = new C03R(0, null);
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C1516273o A04;
    public final HeterogeneousMap A05;
    public final C1516373p A06;
    public final boolean A07;

    public C1516473q(Context context, FbUserSession fbUserSession, C1516273o c1516273o, HeterogeneousMap heterogeneousMap, C1516373p c1516373p, boolean z) {
        this.A00 = context;
        this.A07 = z;
        this.A01 = fbUserSession;
        this.A05 = heterogeneousMap;
        this.A04 = c1516273o;
        this.A06 = c1516373p;
        this.A03 = C273318u.A01(context, 67097);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 67022);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C142566lf A00(InterfaceC161547hI interfaceC161547hI, C1516473q c1516473q, int i) {
        if (interfaceC161547hI != 0) {
            ECS ecs = (ECS) interfaceC161547hI;
            Iterator it = AbstractC066207a.A09(0, ecs.mResultSet.getCount()).iterator();
            while (it.hasNext()) {
                int iA00 = ((AbstractC09700Me) it).A00();
                if (ecs.mResultSet.getInteger(iA00, 2) == i) {
                    C142566lf c142566lfA01 = ((C209029wc) C273418w.A0D(c1516473q.A02)).A01(interfaceC161547hI, iA00);
                    if (c142566lfA01.A01 != 10015) {
                        return c142566lfA01;
                    }
                }
            }
        }
        return null;
    }
}
