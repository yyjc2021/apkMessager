package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.8qo */
/* loaded from: classes5.dex */
public final class C186908qo extends AbstractC88894Cm {
    public C41681s6 A00;
    public C9Q3 A01;
    public BitSet A02;
    public String[] A03;

    public static C9Q3 A06(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC22170Agy interfaceC22170Agy, C181488gO c181488gO) {
        C186908qo c186908qoA05 = C9Q3.A05(c41681s6);
        c186908qoA05.A2P(fbUserSession);
        c186908qoA05.A2R(c181488gO);
        c186908qoA05.A2Q(interfaceC22170Agy);
        return c186908qoA05.A2N();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C9Q3 A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A00 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(InterfaceC22170Agy interfaceC22170Agy) {
        this.A01.A01 = interfaceC22170Agy;
        this.A02.set(0);
    }

    public void A2R(C181488gO c181488gO) {
        this.A01.A02 = c181488gO;
        this.A02.set(2);
    }
}
