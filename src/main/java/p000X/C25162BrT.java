package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BrT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25162BrT extends C1H4 {
    public static final long A04 = AbstractC165617oR.A06();
    public FbUserSession A00;
    public MemoryViewModel A01;
    public D9D A02;
    public MigColorScheme A03;

    public static final C26T A05(EnumC34131dQ enumC34131dQ, InterfaceC881248q interfaceC881248q, MigColorScheme migColorScheme, String str, Function0 function0) {
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC22361AkM.A0P(C61682qx.A00(null, C0RG.A0B, 0, A04), C29965E3g.A00(function0, 13));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        AbstractC22353AkE.A1D(enumC34131dQ, c45761zkA0O, c49312FhA05, migColorScheme.BOc());
        c49312FhA05.A0a(36.0f);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6, str, 0);
        c2heA0f.A2T();
        c2heA0f.A2W();
        c2heA0f.A2g(1);
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0f);
        return C2H5.A0E(c41681s6AgU, c2h4A0V, c29xA0P);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA08;
        EnumC34131dQ enumC34131dQ;
        Function0 function0A00;
        float f;
        int iBOc;
        int iAbe;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29341Dr4.A00);
        C29X c29xA0P = AbstractC165637oT.A0P(AbstractC22362AkN.A0F(AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC22357AkI.A06()), 0, AbstractC165627oS.A0B())), C0RG.A00, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A03;
        MemoryViewModel memoryViewModel = this.A01;
        D9D d9d = this.A02;
        AbstractC272018e.A05(67996);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00(A05(EnumC34131dQ.A3Z, c2h4A0V2, migColorScheme, AbstractC480029j.A08(c2h4A0V2, 2132022854), C22496Ama.A00(memoryViewModel, this, d9d, 46)));
        C24750yX.A0G(this.A00, 0);
        if (AbstractC22361AkM.A1U()) {
            strA08 = AbstractC480029j.A08(c2h4A0V2, 2132021179);
            enumC34131dQ = EnumC34131dQ.A4r;
            function0A00 = C29691Dwk.A01(memoryViewModel, d9d, 25);
        } else {
            strA08 = AbstractC480029j.A08(c2h4A0V2, 2132032558);
            enumC34131dQ = EnumC34131dQ.A2q;
            function0A00 = C22496Ama.A00(memoryViewModel, this, d9d, 47);
        }
        AbstractC22359AkK.A1H(A05(enumC34131dQ, c2h4A0V2, migColorScheme, strA08, function0A00), c41681s62, c2h4A0V2, c2h4A0V);
        FbUserSession fbUserSession = this.A00;
        int iA00 = C0CS.A00(C41681s6.A00(c41681s62), 30.0f);
        C94074al c94074alA05 = C94064ak.A05(c41681s62);
        c94074alA05.A2Y(fbUserSession);
        C94064ak c94064ak = c94074alA05.A01;
        c94064ak.A00 = iA00;
        c94074alA05.A2R(40.0f);
        AbstractC22356AkH.A1G(c94074alA05, C2IH.A07);
        c94074alA05.A2d(false);
        c94064ak.A05 = 1;
        c94064ak.A0E = DFJ.A01(fbUserSession, c2jgA00, this, 23);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            c94074alA05.A2M(false);
            c94074alA05.A2b(AbstractC480029j.A08(c2h4A0V, 2132025546));
            c94074alA05.A2W(migColorScheme.Ak8());
            f = iA00;
            iBOc = migColorScheme.BCJ();
            iAbe = migColorScheme.B7P();
        } else {
            c94074alA05.A2M(true);
            c94074alA05.A2b(AbstractC480029j.A08(c2h4A0V, 2132025545));
            c94074alA05.A2W(migColorScheme.Abh());
            f = iA00;
            iBOc = migColorScheme.BOc();
            iAbe = migColorScheme.Abe();
        }
        c94074alA05.A2X(AbstractC50172Iv.A03(f, iBOc, iAbe));
        c2h4A0V.A00(c94074alA05.A2N());
        return C2H5.A0X(c41681s6, c2h4A0V, c29xA0P);
    }
}
