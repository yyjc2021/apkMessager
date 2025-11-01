package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Bow, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25005Bow extends C1H4 {
    public static final CallerContext A05 = CallerContext.A0B("CommunityProfileHeaderComponentSpec");
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C53C c53cA0F = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0), C0RG.A0Y, C2GD.RELATIVE, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str = this.A02;
        Uri uriA04 = null;
        if (str != null) {
            C53G c53gA0E = AbstractC165607oQ.A0E();
            C41681s6 c41681s63 = c2h4A0V2.A00;
            AbstractC22362AkN.A16(AbstractC165607oQ.A09(c41681s63), c53gA0E, C01882._name_removed__res_0x7f19000a);
            c53gA0E.A02(AbstractC41929Jru.A00(AbstractC480329m.A00(c2h4A0V2), EnumC41571rt.A1C));
            c53gA0E.A0L = true;
            C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
            C53E c53eA06 = C53C.A06(c41681s63);
            if (!AbstractC18130li.A0Q(str)) {
                try {
                    uriA04 = C0C4.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused) {
                    uriA04 = null;
                }
            }
            c53eA06.A2P(uriA04);
            c53eA06.A0q(94.0f);
            c53eA06.A0a(128.0f);
            c53eA06.A2R(c53fA0G);
            c53eA06.A2T(A05);
            c53eA06.A0R();
            c53eA06.A17(2132020901);
            c53cA0F = AbstractC22352AkD.A0F(c53eA06);
        }
        c2h4A0V2.A00(c53cA0F);
        String str2 = this.A04;
        MigColorScheme migColorScheme = this.A01;
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V2);
        C53G c53gA0F = AbstractC22364AkP.A0F();
        ((HTF) c53gA0F).A04 = new JZA(C0CS.A00(AbstractC480329m.A00(c2h4A0V2), 4.0f), 0.0f, migColorScheme.AeB(), true);
        AbstractC165617oR.A18(c53eA0L, c53gA0F);
        c53eA0L.A0p(108.0f);
        c53eA0L.A0a(108.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c53eA0L.A1s(anonymousClass277, str != null ? 74 : 52);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        c53eA0L.A1s(anonymousClass2772, 2.0f);
        AbstractC22354AkF.A1G(c53eA0L, str2);
        c53eA0L.A2T(A05);
        c53eA0L.A2H(true);
        c53eA0L.A17(2132020908);
        AbstractC165627oS.A1E(c53eA0L, c2h4A0V2);
        AbstractC22354AkF.A1K(c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, zA1b);
        AbstractC22356AkH.A1P(c2heA0o, this.A03);
        c2heA0o.A2U();
        c2heA0o.A2g(2);
        c2heA0o.A14(zA1b ? 1 : 0);
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A0q(100.0f);
        c2heA0o.A2Q();
        c2heA0o.A10(8.0f);
        c2heA0o.A1t(anonymousClass277, 8.0f);
        c2heA0o.A1t(anonymousClass2772, 8.0f);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0o);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0d);
    }
}
