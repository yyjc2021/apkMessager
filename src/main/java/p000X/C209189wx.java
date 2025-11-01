package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.9wx */
/* loaded from: classes5.dex */
public final class C209189wx {
    public C6T9 A00;
    public final C145286qN A01;
    public final InterfaceC187048r6 A02;
    public final Context A03;
    public final FbUserSession A04;
    public final AbstractC90674Kz A05;
    public final C186188pa A06;
    public final ThreadViewColorScheme A07;
    public final boolean A08;

    public C209189wx(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, boolean z) {
        C24750yX.A0G(abstractC90674Kz, 2);
        this.A03 = context;
        this.A02 = (InterfaceC187048r6) AbstractC272018e.A07(context, 65720);
        this.A07 = (ThreadViewColorScheme) AbstractC272018e.A07(context, 66153);
        this.A06 = (C186188pa) AbstractC272018e.A05(168);
        this.A01 = (C145286qN) AbstractC272018e.A05(49374);
        this.A05 = abstractC90674Kz;
        this.A04 = fbUserSession;
        this.A08 = z;
    }

    public final void A00(Context context, C0X0 c0x0) {
        this.A01.A0A(context);
        AbstractC272018e.A05(100171);
        C186188pa c186188pa = (C186188pa) AbstractC272018e.A05(163);
        FbUserSession fbUserSession = this.A04;
        C6T5 c6t5A07 = c186188pa.A07(context, fbUserSession);
        boolean z = this.A08;
        AE8 ae8 = new AE8();
        ae8.A01 = fbUserSession;
        ae8.A00 = context;
        ae8.A03 = C273318u.A01(context, 68234);
        ae8.A02 = C273518x.A00(131870);
        ae8.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C6T9 c6t9A09 = this.A06.A09(context, fbUserSession, this.A05, new C35553GuG(), c6t5A07, ae8, C6T8.A02);
        this.A00 = c6t9A09;
        c6t9A09.A00 = c0x0;
        c6t9A09.A06 = true;
        this.A02.CxP(this.A07);
    }
}
