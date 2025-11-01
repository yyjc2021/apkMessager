package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9Nf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196369Nf extends C1H4 {
    public FbUserSession A00;
    public C1GB A01;
    public FbSharedPreferences A02;
    public InterfaceC22237AiH A03;
    public InterfaceC22237AiH A04;
    public InterfaceC22182AhB A05;
    public InterfaceC164647mX A06;
    public InterfaceC21908AcS A07;
    public C28u A08;

    @NeverInline
    public static final boolean A05(C196369Nf c196369Nf, InterfaceC164647mX interfaceC164647mX, boolean z) {
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        return C24750yX.areEqual(abstractC187088rA.A08, AbstractC93754aD.A0q(c196369Nf.A02, C1DM.A5n)) || C169447vx.A03.A09(c196369Nf.A00, abstractC187088rA.A0F, z, false);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6;
        C1GB c1gbA0e;
        C24750yX.A0G(c479229a, 0);
        C169447vx c169447vx = C169447vx.A03;
        FbUserSession fbUserSession = this.A00;
        InterfaceC164647mX interfaceC164647mX = this.A06;
        C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.text.TextMessage");
        C5W2 c5w2 = (C5W2) interfaceC164647mX;
        boolean zA08 = c169447vx.A08(fbUserSession, c5w2.A03);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22430AlU(12, this, zA08));
        C2JI.A00(c479229a, new C22431AlV(10, c2jgA00, this, zA08), new Object[]{c5w2.A08});
        if (!AbstractC165627oS.A1Y(c2jgA00)) {
            return this.A01;
        }
        if (zA08) {
            String strA08 = AbstractC480029j.A08(c479229a, 2132022059);
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(null, C0RG.A09, 0, AbstractC165627oS.A0B());
            int iB2p = this.A03.B2p(AbstractC480329m.A00(c479229a), this.A05, interfaceC164647mX);
            long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190030);
            Typeface typeface = Typeface.DEFAULT;
            long jA04 = AbstractC165617oR.A04();
            c41681s6 = c479229a.A06;
            C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, strA08, 0, iB2p);
            AbstractC165637oT.A1D(c479229a, c2imA0Y, 0, jA05);
            AbstractC165647oU.A0r(typeface, c479229a, c2imA0Y, jA04);
            c2imA0Y.A30(null);
            AbstractC165647oU.A16(c2imA0Y, 1, false);
            AbstractC165637oT.A1E(c479229a, c2imA0Y, jA04);
            AbstractC165637oT.A1F(c2imA0Y);
            c1gbA0e = AbstractC165627oS.A0Z(c29xA00, c2imA0Y);
        } else {
            C29Y c29y2 = C29X.A02;
            C29X c29xA002 = C61682qx.A00(C61682qx.A00(null, C0RG.A1O, 0, AbstractC480029j.A02(c479229a)), C0RG.A0B, 0, Double.doubleToRawLongBits(c5w2.A0F ? 8.0d : 0.0d));
            c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            InterfaceC22237AiH interfaceC22237AiH = this.A03;
            InterfaceC21908AcS interfaceC21908AcS = this.A07;
            CharSequence charSequenceB2u = interfaceC22237AiH.B2u(fbUserSession, interfaceC21908AcS);
            C29X c29xA003 = C61682qx.A00(null, C0RG.A0G, 0, AbstractC165627oS.A0F());
            Context contextA00 = AbstractC480329m.A00(c2h4A0V);
            InterfaceC22182AhB interfaceC22182AhB = this.A05;
            int iB2p2 = interfaceC22237AiH.B2p(contextA00, interfaceC22182AhB, interfaceC164647mX);
            long jA052 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190030);
            Typeface typeface2 = Typeface.DEFAULT;
            long jA042 = AbstractC165617oR.A04();
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s62, charSequenceB2u, 0, iB2p2);
            AbstractC165637oT.A1D(c2h4A0V, c2imA0Y2, 0, jA052);
            AbstractC165647oU.A0r(typeface2, c2h4A0V, c2imA0Y2, jA042);
            c2imA0Y2.A30(null);
            AbstractC165647oU.A16(c2imA0Y2, 1, false);
            AbstractC165637oT.A1E(c2h4A0V, c2imA0Y2, jA042);
            AbstractC165637oT.A1F(c2imA0Y2);
            AbstractC165637oT.A14(null, c2h4A0V, c29xA003, c2imA0Y2);
            InterfaceC22237AiH interfaceC22237AiH2 = this.A04;
            CharSequence charSequenceB2u2 = interfaceC22237AiH2.B2u(fbUserSession, interfaceC21908AcS);
            C29X c29xA0T = AbstractC165637oT.A0T(null, C0RG.A1G, new E3Z(this, 44));
            int iB2p3 = interfaceC22237AiH2.B2p(AbstractC480329m.A00(c2h4A0V), interfaceC22182AhB, interfaceC164647mX);
            long jA053 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190030);
            C2IM c2imA0Y3 = AbstractC165637oT.A0Y(c41681s62, charSequenceB2u2, 0, iB2p3);
            AbstractC165637oT.A1D(c2h4A0V, c2imA0Y3, 1, jA053);
            AbstractC165647oU.A0r(typeface2, c2h4A0V, c2imA0Y3, jA042);
            c2imA0Y3.A30(null);
            AbstractC165647oU.A16(c2imA0Y3, 1, false);
            AbstractC165637oT.A1E(c2h4A0V, c2imA0Y3, jA042);
            AbstractC165637oT.A1F(c2imA0Y3);
            AbstractC165637oT.A14(null, c2h4A0V, c29xA0T, c2imA0Y3);
            c1gbA0e = C2H5.A0e(c41681s6, c2h4A0V, c29xA002);
        }
        C28u c28u = this.A08;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V2.A00(this.A01);
        c2h4A0V2.A00(c1gbA0e);
        return C2H5.A0P(c41681s6, c2h4A0V2, c28u);
    }
}
