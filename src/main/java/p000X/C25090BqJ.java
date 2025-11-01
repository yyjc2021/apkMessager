package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import redex.C$StoreFenceHelper;

/* renamed from: X.BqJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25090BqJ extends C1H4 {
    public static final CallerContext A09 = CallerContext.A0B("CommunityEditingProfilePhotosComponent");
    public C0X0 A00;
    public FbUserSession A01;
    public UBW A02;
    public MigColorScheme A03;
    public User A04;
    public ParcelableSecondaryData A05;
    public String A06;
    public String A07;
    public String A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str = this.A06;
        MigColorScheme migColorScheme = this.A03;
        C1GB c1gbA0F = null;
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
            c53eA06.A0q(100.0f);
            c53eA06.A0a(128.0f);
            c53eA06.A2R(c53fA0G);
            c53eA06.A2T(A09);
            c53eA06.A0R();
            c53eA06.A17(2132020901);
            c1gbA0F = AbstractC22352AkD.A0F(c53eA06);
        }
        c2h4A0V2.A00(c1gbA0F);
        String str2 = this.A08;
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
        c53eA0L.A0R();
        AbstractC22354AkF.A1G(c53eA0L, str2);
        c53eA0L.A2T(A09);
        c53eA0L.A2H(true);
        c53eA0L.A17(2132020908);
        AbstractC165627oS.A1E(c53eA0L, c2h4A0V2);
        FbUserSession fbUserSession = this.A01;
        User user = this.A04;
        ParcelableSecondaryData parcelableSecondaryData = this.A05;
        C0X0 c0x0 = this.A00;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29979E3u.A00(parcelableSecondaryData, fbUserSession, user, c0x0, 19));
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(null, num, C28u.FLEX_END, 1), C0RG.A0Y, C2GD.RELATIVE, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(88.0d);
        Integer num2 = C0RG.A0A;
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA01, num2, 0, jDoubleToRawLongBits), C0RG.A15, 1, AbstractC22363AkO.A03());
        C24750yX.A0G(fbUserSession, 1);
        C24341BeE c24341BeE = new C24341BeE();
        c24341BeE.A00 = fbUserSession;
        c24341BeE.A03 = migColorScheme;
        c24341BeE.A01 = c49332FjA0b;
        c24341BeE.A02 = c29xA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24341BeE);
        C49332Fj c49332FjA0b2 = AbstractC165607oQ.A0b(new C22419AlJ(13, user, fbUserSession, parcelableSecondaryData, c0x0, this.A02));
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num, c28u, 1), num2, 0, AbstractC22358AkJ.A08()), C0RG.A0E, 0, Double.doubleToRawLongBits(50.0d));
        C24342BeF c24342BeF = new C24342BeF();
        c24342BeF.A00 = fbUserSession;
        c24342BeF.A03 = migColorScheme;
        c24342BeF.A01 = c49332FjA0b2;
        c24342BeF.A02 = c29xA003;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22359AkK.A1K(c24342BeF, c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, false);
        AbstractC22356AkH.A1P(c2heA0o, this.A07);
        c2heA0o.A2U();
        c2heA0o.A2g(2);
        c2heA0o.A14(0);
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
