package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.8ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188528ud extends C1H4 {
    public final Context A00;
    public final InterfaceC22237AiH A01;
    public final InterfaceC22182AhB A02;
    public final InterfaceC164647mX A03;
    public final InterfaceC21908AcS A04;
    public final int A05;
    public final int A06;
    public final C1GB A07;
    public final C28u A08;

    public C188528ud(Context context, C1GB c1gb, InterfaceC22237AiH interfaceC22237AiH, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX, InterfaceC21908AcS interfaceC21908AcS, C28u c28u, int i, int i2) {
        this.A08 = c28u;
        this.A03 = interfaceC164647mX;
        this.A04 = interfaceC21908AcS;
        this.A07 = c1gb;
        this.A01 = interfaceC22237AiH;
        this.A02 = interfaceC22182AhB;
        this.A00 = context;
        this.A05 = i;
        this.A06 = i2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        long jA05;
        long jA052;
        C1GB c1gbA0C;
        C24750yX.A0G(c479229a, 0);
        InterfaceC22237AiH interfaceC22237AiH = this.A01;
        Context contextA00 = AbstractC480329m.A00(c479229a);
        InterfaceC164647mX interfaceC164647mX = this.A03;
        InterfaceC22182AhB interfaceC22182AhB = this.A02;
        int iB2p = interfaceC22237AiH.B2p(contextA00, interfaceC22182AhB, interfaceC164647mX);
        C2JG c2jgA00 = C2JB.A00(c479229a, C188548uf.A00);
        C187078r9 c187078r9 = new C187078r9(c2jgA00);
        C2JI.A00(c479229a, new C188018sx(18, c187078r9, this), new Object[]{C0Es.A00});
        if (!AbstractC165627oS.A1Y(c2jgA00)) {
            C28u c28u = this.A08;
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            c2h4A0V.A00(this.A07);
            return C2H5.A0j(c41681s6, c2h4A0V, null, c28u);
        }
        C41681s6 c41681s62 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s62.A0C);
        C28u c28u2 = this.A08;
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A0Y, C187118rD.A00(this, 19));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        c2h4A0V3.A00(this.A07);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(C61692qy.A01(null, num, c28u2, 1), C0RG.A1O, 0, AbstractC480029j.A02(c2h4A0V3));
        if (((AbstractC187088rA) interfaceC164647mX).A0F) {
            jA05 = AbstractC480029j.A05(c2h4A0V3, 0);
            jA052 = AbstractC480029j.A05(c2h4A0V3, this.A06);
        } else {
            jA05 = AbstractC480029j.A05(c2h4A0V3, this.A05);
            jA052 = AbstractC480029j.A05(c2h4A0V3, 0);
        }
        C29X c29xA0M = AbstractC165637oT.A0M(c29xA00, AbstractC165607oQ.A0s(C0RG.A09, 0, jA05), 0, jA052);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        EnumC78663l7 enumC78663l7Avx = interfaceC22237AiH.Avx();
        if (enumC78663l7Avx != null) {
            C41681s6 c41681s65 = c2h4A0V4.A00;
            AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
            Context context = this.A00;
            C24750yX.A0H(context, 1, interfaceC22182AhB);
            int iB2v = interfaceC22182AhB.B2v(context);
            interfaceC22237AiH.B2p(context, interfaceC22182AhB, interfaceC164647mX);
            AbstractC165607oQ.A1O(c41681s65);
            Drawable drawableA00 = C86N.A00(enumC78663l7Avx, C0RG.A0C, num);
            C2GG c2ggA05 = C2GF.A05(c41681s65);
            c2ggA05.A2P(iB2v);
            c2ggA05.A2T(drawableA00);
            c2ggA05.A21(anonymousClass277, C01882._name_removed__res_0x7f190008);
            c2ggA05.A1K(C01882._name_removed__res_0x7f19000e);
            c2ggA05.A1A(C01882._name_removed__res_0x7f19000e);
            c2ggA05.A0G();
            c1gbA0C = AbstractC165617oR.A0C(c2ggA05);
        } else {
            c1gbA0C = null;
        }
        c2h4A0V4.A00(c1gbA0C);
        CharSequence charSequenceB2u = interfaceC22237AiH.B2u(fbUserSessionA0G, this.A04);
        C29X c29xA0T = AbstractC165637oT.A0T(null, C0RG.A1G, C187128rE.A00(this, fbUserSessionA0G, 20));
        boolean zBZD = interfaceC22237AiH.BZD();
        long jA0G = AbstractC165627oS.A0G();
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V4.A00, charSequenceB2u, 0, iB2p);
        AbstractC165637oT.A1D(c2h4A0V4, c2imA0Y, zBZD ? 1 : 0, jA0G);
        AbstractC165647oU.A0r(typeface, c2h4A0V4, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A16(c2imA0Y, 1, false);
        AbstractC165637oT.A1E(c2h4A0V4, c2imA0Y, jA04);
        AbstractC165637oT.A1F(c2imA0Y);
        AbstractC165637oT.A14(null, c2h4A0V4, c29xA0T, c2imA0Y);
        AbstractC165627oS.A1G(C2H5.A0Y(c41681s64, c2h4A0V4, c29xA0M), c41681s63, c2h4A0V3, c2h4A0V2);
        return C2H5.A0j(c41681s62, c2h4A0V2, c29xA0Y, c28u2);
    }
}
