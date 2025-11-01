package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import java.util.Iterator;

/* renamed from: X.8JA */
/* loaded from: classes5.dex */
public final class C8JA extends AbstractC191428zf {
    public final C273418w A00;
    public final C273418w A01;
    public final C191448zo A02;

    public C8JA(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 68177);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 66479);
        this.A01 = c273418wA02;
        C191448zo c191448zo = new C191448zo(this, 3);
        this.A02 = c191448zo;
        ((C40611px) c273418wA02.A00.get()).A0C(c191448zo);
        A00(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C8JA c8ja) {
        boolean z;
        C0M4 c0m4 = c8ja.A00.A00;
        CallModel callModelA01 = C8QN.A01(((C40561pr) c0m4.get()).A01());
        if (((C40611px) c8ja.A01.A00.get()).A0H() || (callModelA01 != null && callModelA01.inCallState == 6)) {
            z = C8R2.A0D(callModelA01) ? false : true;
        }
        if (((AbstractC191428zf) c8ja).A00 != z) {
            ((AbstractC191428zf) c8ja).A00 = z;
            Iterator it = ((AbstractC191428zf) c8ja).A01.iterator();
            while (it.hasNext()) {
                ((InterfaceC21961AdK) it.next()).CD7();
            }
        }
        ((C40561pr) c0m4.get()).A04(EnumC175668Hv.A0C);
    }
}
