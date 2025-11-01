package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ctp */
/* loaded from: classes6.dex */
public final class C27376Ctp {
    public long A00;
    public Context A01;
    public FbUserSession A02;
    public C23J A03;
    public C23J A04;
    public C23J A05;
    public C23J A06;
    public C118805ie A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public InterfaceC880948m A0C;
    public boolean A0D;

    public static final void A00(C27376Ctp c27376Ctp) {
        AbstractC22357AkI.A0G(c27376Ctp.A09).A01(c27376Ctp.A06, EnumC25896CIu.A03);
        if (!C18N.A1V(AbstractC62132rj.A03(), AbstractC22357AkI.A0V(c27376Ctp.A08).A06(), 36315726621780056L)) {
            AbstractC22357AkI.A0G(c27376Ctp.A09).A01(c27376Ctp.A03, C25684C3v.A00);
            return;
        }
        InterfaceC880948m interfaceC880948m = c27376Ctp.A0C;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        c27376Ctp.A00 = 30L;
        C22G c22gA0G = AbstractC22357AkI.A0G(c27376Ctp.A09);
        C23J c23j = c27376Ctp.A03;
        long j = c27376Ctp.A00;
        C25683C3u c25683C3u = new C25683C3u();
        c25683C3u.A00 = j;
        c25683C3u.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c22gA0G.A01(c23j, c25683C3u);
        c27376Ctp.A0C = AbstractC42681u7.A02(null, null, new C22448Alo(c27376Ctp, null, 41), AbstractC93754aD.A10(), 3);
    }
}
