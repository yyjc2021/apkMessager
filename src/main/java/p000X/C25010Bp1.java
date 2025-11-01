package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bp1 */
/* loaded from: classes6.dex */
public final class C25010Bp1 extends C1H4 {
    public static final ArrayList A05 = AnonymousClass001.A0v(AbstractC165617oR.A0y("UNSUPPORTED_GAME_TAKEN_DOWN", "UNSUPPORTED_GENERIC"));
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public N3O A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA00;
        C28u c28u;
        C2H9 c2h9A0g;
        C2H9 c2h9A2N;
        C24750yX.A0G(c479229a, 0);
        Object objA01 = C28231Dh.A01(AbstractC480329m.A00(c479229a), 115099);
        C27791Ba.A02(AbstractC480329m.A00(c479229a), 497);
        C273418w c273418wA00 = C273518x.A00(132785);
        AnonymousClass271 anonymousClass271A0K = null;
        if (objA01 == null) {
            return null;
        }
        ArrayList arrayList = A05;
        N3O n3o = this.A04;
        if (arrayList.contains(n3o.A00())) {
            FbUserSession fbUserSession = this.A02;
            GraphQLTextWithEntities graphQLTextWithEntities = n3o.A00;
            String str = n3o.A09;
            String str2 = n3o.A07;
            String str3 = n3o.A0A;
            String str4 = n3o.A05;
            View.OnClickListener onClickListener = this.A01;
            View.OnClickListener onClickListener2 = this.A00;
            C24750yX.A0G(fbUserSession, 1);
            IQB iqb = new IQB();
            iqb.A02 = fbUserSession;
            iqb.A03 = graphQLTextWithEntities;
            iqb.A06 = str;
            iqb.A05 = str2;
            iqb.A07 = str3;
            iqb.A04 = str4;
            iqb.A01 = onClickListener;
            iqb.A00 = onClickListener2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return iqb;
        }
        C273418w.A0G(c273418wA00);
        boolean zA05 = NPR.A05();
        C29Y c29y = C29X.A02;
        if (zA05) {
            c29xA00 = C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A03)), C0RG.A08, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190014));
            c28u = null;
        } else {
            c29xA00 = C61682qx.A00(AbstractC22362AkN.A0f(null, C0RG.A00, C41601rw.A02.A00(AbstractC480329m.A00(c479229a))), C0RG.A08, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190060));
            c28u = C28u.CENTER;
        }
        String str5 = n3o.A0B;
        GraphQLTextWithEntities graphQLTextWithEntities2 = n3o.A00;
        String strA0T = graphQLTextWithEntities2 != null ? graphQLTextWithEntities2.A0T(3556653) : null;
        String str6 = n3o.A05;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (str5 == null || str5.length() == 0) {
            c2h9A0g = null;
        } else {
            C41681s6 c41681s62 = c2h4A0V.A00;
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(AbstractC22364AkP.A0L(c41681s62));
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s62, migColorSchemeA0o, 0);
            c2heA0n.A2v(false);
            c2heA0n.A2q(str5);
            c2heA0n.A2a();
            c2heA0n.A2U();
            c2h9A0g = AbstractC22353AkE.A0g(migColorSchemeA0o, c2heA0n);
        }
        c2h4A0V.A00(c2h9A0g);
        if (strA0T == null || strA0T.length() == 0) {
            c2h9A2N = null;
        } else {
            C41681s6 c41681s63 = c2h4A0V.A00;
            MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(AbstractC22364AkP.A0L(c41681s63));
            C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s63, migColorSchemeA0o2, 0);
            c2heA0n2.A2v(false);
            AbstractC22358AkJ.A1R(c2heA0n2, strA0T);
            c2heA0n2.A2p(migColorSchemeA0o2);
            c2heA0n2.A1z(AnonymousClass277.TOP, 2132344837);
            c2h9A2N = c2heA0n2.A2N();
        }
        c2h4A0V.A00(c2h9A2N);
        if (str6 != null && str6.length() != 0) {
            C41681s6 c41681s64 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s64);
            C41681s6 c41681s65 = c2h4A0V2.A00;
            MigColorScheme migColorSchemeA0o3 = AbstractC165627oS.A0o(AbstractC22364AkP.A0L(c41681s65));
            C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s65);
            c22765ArHA05.A2T(str6);
            c22765ArHA05.A2L("");
            c22765ArHA05.A2R(migColorSchemeA0o3);
            c22765ArHA05.A2L("");
            AbstractC165607oQ.A1M(c22765ArHA05);
            c22765ArHA05.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f19001b);
            AbstractC165617oR.A1L(c22765ArHA05, C29976E3r.A01(this, 33));
            anonymousClass271A0K = AbstractC22355AkG.A0K(c22765ArHA05.A2N(), c41681s64, c2h4A0V2);
        }
        c2h4A0V.A00(anonymousClass271A0K);
        return C2H5.A0L(c41681s6, c2h4A0V, c29xA00, c28u, enumC49622Gn);
    }
}
