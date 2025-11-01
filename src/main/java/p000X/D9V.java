package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* loaded from: classes6.dex */
public abstract class D9V {
    public static final CallerContext A00 = CallerContext.A0B("AiBotImmersiveTabHeader");

    /* JADX WARN: Removed duplicated region for block: B:33:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AnonymousClass271 A00(C2ON c2on, FbUserSession fbUserSession, C45761zk c45761zk, InterfaceC881248q interfaceC881248q, BRI bri, EB1 eb1, BQB bqb, MigColorScheme migColorScheme) {
        String strA0r;
        int i;
        C2GF c2gfA0C;
        boolean zA1W = AbstractC93744aC.A1W(fbUserSession);
        AbstractC22363AkO.A1V(migColorScheme, c45761zk, bqb, bri, eb1);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, zA1W ? 1 : 0, AbstractC165627oS.A0G());
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        Context context = c41681s62.A0C;
        if (!AbstractC31971Xk.A00(context)) {
            boolean zA00 = AbstractC26268Cad.A00(c2on);
            int i2 = bqb.A00;
            C2GG c2ggA05 = C2GF.A05(c41681s62);
            c2ggA05.A2P(i2);
            c2ggA05.A1o(c28u);
            c2ggA05.A1t(AnonymousClass277.END, 12.0f);
            if (zA00) {
                c2ggA05.A17(2132023752);
                c2ggA05.A2S(c45761zk.A00());
                AbstractC165617oR.A1L(c2ggA05, C29967E3i.A00(eb1, 47));
                c2gfA0C = AbstractC165617oR.A0C(c2ggA05);
            } else {
                c2ggA05.A17(2132023752);
                C24750yX.A0C(context);
                AbstractC165617oR.A16(c2ggA05, AbstractC49292Ff.A00(context) ? EnumC34131dQ.A1u : EnumC34131dQ.A1t, c45761zk);
                AbstractC165617oR.A1L(c2ggA05, C29967E3i.A00(eb1, 48));
                c2gfA0C = AbstractC165617oR.A0C(c2ggA05);
            }
            c2h4A0V2.A00(c2gfA0C);
        }
        C29X c29xA0P = AbstractC22361AkM.A0P(null, C29967E3i.A00(eb1, 42));
        Integer num = C0RG.A01;
        C29X c29xA0V = AbstractC22360AkL.A0V(AbstractC165637oT.A0P(c29xA0P, num, zA1W ? 1 : 0), C29967E3i.A00(eb1, 43));
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        Uri uri = bri.A01;
        C53F c53fA0C = AbstractC22362AkN.A0C();
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C53E c53eA06 = AbstractC22354AkF.A06(uri, c41681s63);
        c53eA06.A0L();
        c53eA06.A0V(1.0f);
        c53eA06.A2R(c53fA0C);
        c53eA06.A2T(A00);
        AbstractC22356AkH.A1E(c53eA06);
        c53eA06.A1o(c28u);
        c53eA06.A0t(10.0f);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V3);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        String str = bri.A06;
        boolean z = bqb.A01;
        C29T c29t = C29T.A0D;
        C29V c29v = !z ? C29V.A0A : C29V.A09;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, 1, true, zA1W, true, zA1W, zA1W, zA1W, zA1W));
        C271818c c271818cA00 = C271818c.A00(67762);
        String str2 = bri.A05;
        C2H1 c2h1 = null;
        if (str2 == null) {
            strA0r = null;
        } else if (bri.A03 == EnumC25990CMk.YES) {
            c271818cA00.get();
            if (C18N.A1X(C1CO.A05(fbUserSession), 72340890082941057L)) {
                i = 2132023756;
            } else if (C18N.A1X(AbstractC22353AkE.A0i((C34781ei) c271818cA00.get()), 72340211481580035L)) {
                i = 2132023757;
                if (bri.A02 != EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED) {
                    i = 2132023740;
                }
            }
            strA0r = AbstractC480029j.A09(c2h4A0V4, str2, i);
        }
        if (bri.A04 != null) {
            c271818cA00.get();
            strA0r = C18N.A1X(C1CO.A03(), 72342406204498684L) ? AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c2h4A0V4.A00), bri.A00, R.plurals._name_removed__res_0x7f12004f) : AbstractC480029j.A08(c2h4A0V4, 2132023742);
        }
        if (strA0r != null) {
            c2h1 = new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, z ? C29V.A0B : C29V.A0D, null, C29T.A04, migColorScheme, null, strA0r, null, null, 1.0f, Float.MAX_VALUE, 1, true, zA1W, true, zA1W, zA1W, zA1W, zA1W);
        }
        AbstractC165627oS.A1G(c2h1, c41681s63, c2h4A0V4, c2h4A0V3);
        AbstractC22359AkK.A1I(C2H5.A0W(c41681s62, c2h4A0V3, c29xA0V), c41681s6, c2h4A0V2, c2h4A0V);
        return AbstractC165607oQ.A0c(A02(c45761zk, c2h4A0V, eb1, bqb, migColorScheme, num, bri.A07), c41681s6AgU, c2h4A0V, c29xA00);
    }

    public static final AnonymousClass271 A01(FbUserSession fbUserSession, C45761zk c45761zk, InterfaceC881248q interfaceC881248q, EB1 eb1, BQB bqb, MigColorScheme migColorScheme, boolean z) {
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, c45761zk, bqb);
        C24750yX.A0G(eb1, 6);
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A06, 0, AbstractC165627oS.A0G());
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        AnonymousClass207 anonymousClass207A05 = AnonymousClass206.A05(c2h4A0V.A00);
        anonymousClass207A05.A2P(fbUserSession);
        anonymousClass207A05.A2R(migColorScheme);
        anonymousClass207A05.A2S(AbstractC480029j.A08(c2h4A0V, 2132023755));
        anonymousClass207A05.A2Q(DPO.A00);
        c2h4A0V.A00(anonymousClass207A05.A2N());
        return AbstractC165607oQ.A0c(A02(c45761zk, c2h4A0V, eb1, bqb, migColorScheme, C0RG.A00, z), c41681s6AgU, c2h4A0V, c29xA0Q);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AnonymousClass271 A02(C45761zk c45761zk, InterfaceC881248q interfaceC881248q, EB1 eb1, BQB bqb, MigColorScheme migColorScheme, Integer num, boolean z) {
        C94034ah c94034ahA05;
        C94024ag c94024agA2N;
        C24750yX.A0G(num, 7);
        C29Y c29y = C29X.A02;
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(AbstractC22361AkM.A0O(AbstractC93754aD.A0S(num2, 100.0f, 0), num2, 1), C0RG.A0C, 0.0f, 1);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        if (bqb.A03) {
            int i = bqb.A00;
            C94034ah c94034ahA052 = C94024ag.A05(c2h4A0V.A00);
            c94034ahA052.A2T(migColorScheme);
            c94034ahA052.A2C("audio_button_transition_key");
            c94034ahA052.A25(C2GD.RELATIVE);
            AbstractC165607oQ.A1M(c94034ahA052);
            c94034ahA052.A2P(36.0f);
            c94034ahA052.A2R(i);
            AbstractC22355AkG.A1H(c94034ahA052, C29967E3i.A00(eb1, 45));
            AbstractC22353AkE.A1F(z ? EnumC34131dQ.A0o : EnumC34131dQ.A0p, c45761zk, c94034ahA052);
            DSI.A02(c94034ahA052, eb1, 19);
            c94034ahA052.A01.A09 = true;
            c94034ahA052.A0Z(0.0f);
            c2h4A0V.A00(c94034ahA052.A2N());
        }
        if (bqb.A02) {
            int i2 = bqb.A00;
            if (num == num2) {
                EnumC34131dQ enumC34131dQ = C18N.A1X(AbstractC22353AkE.A0i((C34781ei) C272118f.A01(67762)), 72340211487478320L) ? EnumC34131dQ.A2D : EnumC34131dQ.A46;
                C94034ah c94034ahA053 = C94024ag.A05(c2h4A0V.A00);
                c94034ahA053.A2T(migColorScheme);
                DSI.A02(c94034ahA053, eb1, 18);
                c94034ahA053.A25(C2GD.RELATIVE);
                AbstractC165607oQ.A1M(c94034ahA053);
                c94034ahA053.A2P(36.0f);
                AbstractC22355AkG.A1H(c94034ahA053, C29967E3i.A00(eb1, 44));
                c94034ahA053.A2R(i2);
                AbstractC22353AkE.A1F(enumC34131dQ, c45761zk, c94034ahA053);
                c94034ahA053.A01.A09 = true;
                c94034ahA053.A0Z(0.0f);
                c2h4A0V.A00(c94034ahA053.A2N());
            }
        }
        if (!bqb.A04) {
            if (bqb.A05) {
                int i3 = bqb.A00;
                c94034ahA05 = C94024ag.A05(c2h4A0V.A00);
                c94034ahA05.A2T(migColorScheme);
                DSI.A02(c94034ahA05, eb1, 20);
                c94034ahA05.A25(C2GD.RELATIVE);
                AbstractC165607oQ.A1M(c94034ahA05);
                AbstractC22355AkG.A1H(c94034ahA05, C29967E3i.A00(eb1, 46));
                c94034ahA05.A2P(36.0f);
                c94034ahA05.A2R(i3);
                AbstractC22353AkE.A1F(EnumC34131dQ.A2o, c45761zk, c94034ahA05);
                c94034ahA05.A01.A09 = true;
                c94034ahA05.A0Z(0.0f);
            }
            return C2H5.A0n(c41681s6AgU, c2h4A0V, c29xA00, enumC49622Gn);
        }
        int i4 = bqb.A00;
        C272118f.A01(67762);
        if (!C18N.A1X(C1CO.A03(), 72340211480269310L)) {
            c94024agA2N = null;
            c2h4A0V.A00(c94024agA2N);
            return C2H5.A0n(c41681s6AgU, c2h4A0V, c29xA00, enumC49622Gn);
        }
        c94034ahA05 = C94024ag.A05(c2h4A0V.A00);
        c94034ahA05.A2T(migColorScheme);
        c94034ahA05.A25(C2GD.RELATIVE);
        AbstractC165607oQ.A1M(c94034ahA05);
        c94034ahA05.A2P(36.0f);
        c94034ahA05.A2R(i4);
        AbstractC22353AkE.A1F(EnumC34131dQ.A6L, c45761zk, c94034ahA05);
        c94034ahA05.A01.A09 = true;
        c94034ahA05.A27("background-call-button");
        c94034ahA05.A0Z(0.0f);
        DSI.A02(c94034ahA05, eb1, 21);
        c94034ahA05.A2M(false);
        c94024agA2N = c94034ahA05.A2N();
        c2h4A0V.A00(c94024agA2N);
        return C2H5.A0n(c41681s6AgU, c2h4A0V, c29xA00, enumC49622Gn);
    }
}
