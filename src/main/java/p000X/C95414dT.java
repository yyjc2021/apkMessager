package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Collections;
import redex.C$StoreFenceHelper;

/* renamed from: X.4dT */
/* loaded from: classes4.dex */
public final class C95414dT implements InterfaceC12750aj {
    public Context A00;
    public C95214d3 A01;
    public AnonymousClass469 A02;
    public InterfaceC12750aj A03;
    public InterfaceC12750aj A04;
    public InterfaceC12750aj A05;
    public InterfaceC12750aj A06;

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        Context context = this.A00;
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(context, 65552));
        InterfaceC12750aj interfaceC12750aj = this.A04;
        NCU ncu = (NCU) interfaceC12750aj.get();
        AnonymousClass469 anonymousClass469 = this.A02;
        C95214d3 c95214d3 = this.A01;
        C7S5 c7s5 = new C7S5();
        c7s5.A01 = fbUserSessionA08;
        c7s5.A06 = anonymousClass469;
        c7s5.A02 = c95214d3;
        c7s5.A00 = context;
        c7s5.A05 = new C271918d(context, 66264);
        c7s5.A03 = C271818c.A00(131993);
        c7s5.A04 = new C27801Bb(context, 131985);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        N0O n0oA0A = C95914eP.A0A();
        NOo nOo = new NOo();
        N2K n2k = new N2K();
        n2k.A00 = c7s5;
        n2k.A03 = ncu;
        n2k.A02 = n0oA0A;
        n2k.A01 = nOo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C18P.A1I(fbUserSessionA08, context);
        C159847eT c159847eT = new C159847eT();
        c159847eT.A01 = fbUserSessionA08;
        c159847eT.A00 = context;
        c159847eT.A02 = C273518x.A00(132001);
        InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
        O1L o1l = (O1L) C273418w.A0D(c159847eT.A02);
        O1K o1k = new O1K();
        o1k.A00 = interfaceC12540aGA0K;
        o1k.A01 = o1l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c159847eT.A03 = o1k;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MXW mxw = new MXW();
        mxw.A00 = context;
        mxw.A02 = c159847eT;
        mxw.A01 = C273318u.A01(context, 65552);
        mxw.A03 = Collections.synchronizedMap(AnonymousClass001.A0w());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC12750aj.get();
        MQP mqp = new MQP();
        mqp.A01 = AnonymousClass001.A0w();
        mqp.A00 = mxw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C46756MOk c46756MOk = (C46756MOk) this.A06.get();
        NND nnd = new NND();
        nnd.A00 = mqp;
        nnd.A01 = c46756MOk;
        nnd.A02 = c159847eT;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC46915MWd abstractC46915MWd = (AbstractC46915MWd) this.A05.get();
        C47992Mri c47992Mri = (C47992Mri) this.A03.get();
        NCU ncu2 = (NCU) interfaceC12750aj.get();
        N0O n0oA0A2 = C95914eP.A0A();
        N3L n3l = new N3L();
        n3l.A00 = context;
        n3l.A07 = n2k;
        n3l.A08 = abstractC46915MWd;
        n3l.A04 = c159847eT;
        n3l.A06 = c47992Mri;
        n3l.A02 = nnd;
        n3l.A01 = nnd;
        n3l.A03 = mxw;
        n3l.A0A = ncu2;
        n3l.A09 = n0oA0A2;
        MPW mpw = new MPW();
        mpw.A00 = n2k;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        n3l.A05 = mpw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return n3l;
    }
}
