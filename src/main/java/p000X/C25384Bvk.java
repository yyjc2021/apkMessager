package p000X;

import android.content.Context;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bvk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25384Bvk extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27315CsV A02;

    public C25384Bvk() {
        super("MigHScrollListItemLayout");
        this.A00 = 80;
    }

    public static BZE A05(C41681s6 c41681s6) {
        C25384Bvk c25384Bvk = new C25384Bvk();
        BZE bze = new BZE(c25384Bvk, c41681s6, 0, 0);
        bze.A03 = AbstractC93744aC.A1b();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bze.A02 = bitSetA1D;
        bze.A01 = c25384Bvk;
        bze.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bze;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2GF c2gfA0C;
        C5CQ c5cqA2N;
        FbUserSession fbUserSession = this.A01;
        C27315CsV c27315CsV = this.A02;
        int i = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1I(fbUserSession, c27315CsV);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        E7D e7d = c27315CsV.A02;
        boolean z = c27315CsV.A04;
        MigColorScheme migColorScheme = c27315CsV.A03;
        boolean z2 = c27315CsV.A00;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C5CP c5cpA05 = C5CO.A05(c41681s6);
        c5cpA05.A2P(fbUserSession);
        c5cpA05.A2Q(e7d);
        c5cpA05.A2R(AbstractC26657ChR.A00);
        anonymousClass273A01.A2P(c5cpA05.A2N());
        if (z) {
            Context contextA00 = C41681s6.A00(c41681s6);
            int iA00 = C0CS.A00(contextA00, 20.0f);
            int iA002 = ((int) (AbstractC22788Arf.A00 * C0CS.A00(contextA00, 56.0f))) - (iA00 / 2);
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2T(contextA00.getDrawable(C01892.messenger_icons_close_10));
            c2ggA05.A1Q(AbstractC22357AkI.A0D(contextA00, 10.0f, migColorScheme.AeB()));
            AbstractC22354AkF.A1C(c2ggA05, migColorScheme);
            c2ggA05.A0R();
            c2ggA05.A22(AnonymousClass277.TOP, iA002);
            c2ggA05.A22(AnonymousClass277.END, iA002);
            c2ggA05.A1H(iA00);
            c2ggA05.A19(iA00);
            c2ggA05.A0z(5.0f);
            c2ggA05.A0l(4.0f);
            C2OE c2oeA01 = C2OD.A01();
            if (c2oeA01 != null) {
                c2ggA05.A1T(c2oeA01);
            }
            c2gfA0C = AbstractC165617oR.A0C(c2ggA05);
        } else {
            c2gfA0C = null;
        }
        anonymousClass273A01.A2P(c2gfA0C);
        if (z2) {
            AbstractC165617oR.A1G(anonymousClass273A01, EnumC45451zD.A05);
        }
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        InterfaceC162287iU interfaceC162287iU = c27315CsV.A01;
        if (interfaceC162287iU == null) {
            c5cqA2N = null;
        } else {
            C5CR c5crA05 = C5CQ.A05(c41681s6);
            c5crA05.A2P(fbUserSession);
            c5crA05.A2Q(interfaceC162287iU);
            Context contextA002 = C41681s6.A00(c41681s6);
            C29T c29t = C29T.A02;
            c5crA05.A2R(new C5CG(AbstractC49822Hj.A04(c29t).A00(contextA002), Layout.Alignment.ALIGN_CENTER, AbstractC49822Hj.A03(c29t).textSizeSp, migColorScheme.CsG(C29V.A09), 1, true));
            AbstractC165617oR.A1H(c5crA05, EnumC45451zD.A07);
            c5cqA2N = c5crA05.A2N();
        }
        c26uA01.A2P(c5cqA2N);
        c26uA01.A2U();
        c26uA01.A0p(i);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        c26uA01.A1s(anonymousClass277, 8.0f);
        c26uA01.A1t(anonymousClass277, 4.0f);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, Integer.valueOf(this.A00), this.A02};
    }
}
