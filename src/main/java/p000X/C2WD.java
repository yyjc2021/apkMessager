package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import java.util.HashMap;

/* renamed from: X.2WD */
/* loaded from: classes2.dex */
public final class C2WD {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final InterfaceC76223ei A04;
    public final HashMap A05;

    public C2WD(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66587);
        this.A03 = C273518x.A00(66115);
        this.A02 = C273518x.A00(82346);
        this.A05 = new HashMap();
        this.A04 = new C62622sW(this, 6);
    }

    public static final void A00(C2WD c2wd, Integer num) {
        C65352xc c65352xc = (C65352xc) C273418w.A0D(c2wd.A02);
        C05A.A0D(C18N.A17("presenceState", num.intValue() != 0 ? "IN_THREAD" : "NOT_IN_THREAD"), C18N.A17(TraceFieldType.Protocol, "UPI"));
        c65352xc.A00();
    }
}
