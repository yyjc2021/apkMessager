package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.LuE */
/* loaded from: classes9.dex */
public final class C46226LuE extends AbstractC39182Ii6 {
    public C0X0 A00;
    public FbUserSession A01;
    public C273418w A02;
    public LithoView A03;
    public InterfaceC161457h9 A04;
    public M27 A05;
    public MigColorScheme A06;

    public static final void A00(C46226LuE c46226LuE) {
        InterfaceC161457h9 interfaceC161457h9;
        C180208df c180208df;
        ThreadKey threadKey;
        if (c46226LuE.A00 == null || (interfaceC161457h9 = c46226LuE.A04) == null || (c180208df = ((C136696ax) interfaceC161457h9).A00.A0I) == null || (threadKey = c180208df.A01) == null) {
            return;
        }
        long j = threadKey.A02;
        C44827L7j c44827L7j = (C44827L7j) AbstractC272018e.A05(131714);
        N3I n3i = new N3I("com.bloks.www.bloks.biim.order_creation");
        n3i.A02("buyer_id", String.valueOf(j));
        Context contextA0B = AbstractC93734aB.A0B(c46226LuE);
        C0X0 c0x0 = c46226LuE.A00;
        if (c0x0 == null) {
            C24750yX.A0O("fragmentManager");
            throw C0RU.createAndThrow();
        }
        C44827L7j.A02(contextA0B, c0x0, null, c44827L7j, n3i.A00(), 90, 48);
    }

    public static final void A01(C46226LuE c46226LuE) {
        LithoView lithoView = c46226LuE.A03;
        C41681s6 c41681s6 = lithoView.A0A;
        Resources resources = c41681s6.A0C.getResources();
        int i = AbstractC93944aY.A00;
        DBA dba = new DBA("");
        dba.A03 = AbstractC93744aC.A0k(resources, 2132019170);
        dba.A0B(c46226LuE.A06);
        dba.A0A(new C49625Nrl(c46226LuE, 1));
        C93954aZ c93954aZA09 = dba.A09();
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2T(c46226LuE.A06);
        c93934aXA05.A2S(2132019171);
        c93934aXA05.A2U(EnumC34121dP.A04);
        LFS.A00(c93934aXA05, c46226LuE, 6);
        c93934aXA05.A2W(c93954aZA09);
        c93934aXA05.A2a(true);
        AbstractC22355AkG.A1M(lithoView, c93934aXA05);
    }

    @Override // p000X.AbstractC39182Ii6
    public void A0c(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        super.A0c(migColorScheme);
        if (migColorScheme.equals(this.A06)) {
            return;
        }
        this.A06 = migColorScheme;
        M27 m27 = this.A05;
        if (!migColorScheme.equals(m27.A02)) {
            m27.A02 = migColorScheme;
            M27.A00(m27.A00, m27);
        }
        A01(this);
    }
}
