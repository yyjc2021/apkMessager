package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.Bq3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25074Bq3 extends C1H4 {
    public static final CallerContext A08 = CallerContext.A0B("CoplayDrawerAppGridItemComponent");
    public int A00;
    public int A01;
    public int A02;
    public CM9 A03;
    public FbUserSession A04;
    public BOE A05;
    public Integer A06;
    public String A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C53C c53cA0F;
        BOD bodA0w;
        String strA0t;
        HT4 ht4A0J;
        String strA0n;
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273318u.A00(83310);
        BOE boe = this.A05;
        AnonymousClass271 anonymousClass271A0J = null;
        C2JI.A00(c479229a, C29677DwW.A00(this, c273418wA00, 4), new Object[]{boe != null ? boe.A0m() : null});
        if (boe == null || boe.A0m() == null) {
            return null;
        }
        C29Y c29y = C29X.A02;
        C29706Dwz c29706Dwz = new C29706Dwz(19, c273418wA00, this);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, num, c29706Dwz);
        long jA0F = AbstractC165627oS.A0F();
        C29X c29xA0K = AbstractC165637oT.A0K(c29xA0Y, AbstractC165607oQ.A0r(0, jA0F), 0, AbstractC165627oS.A0B());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0P = AbstractC22361AkM.A0P(null, new C29706Dwz(20, c2h4A0V, this));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s62, 0);
        c1287564uA0K.A02(12.0f);
        c1287564uA0K.A07(AnonymousClass277.ALL, 0.0f);
        C29X c29xA01 = C61692qy.A01(c29xA0P, C0RG.A01, c1287564uA0K.A01(), 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        BOD bodA0w2 = boe.A0w();
        if (bodA0w2 == null || (strA0t = bodA0w2.A0t(-737588058)) == null) {
            c53cA0F = null;
        } else {
            C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V2);
            AbstractC22358AkJ.A19(c53eA0L, AbstractC165627oS.A0P(), C53U.A00(C0CS.A00(AbstractC480329m.A00(c2h4A0V2), 12.0f)));
            AbstractC22353AkE.A1H(c53eA0L, c2h4A0V2, 2132020991);
            BOD bodA0w3 = boe.A0w();
            if (bodA0w3 != null && (ht4A0J = C18N.A0J(bodA0w3, C23525BBq.class, 961256200, -590081990)) != null && (strA0n = ht4A0J.A0n()) != null) {
                strA0t = strA0n;
            }
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA0t);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c53eA0L.A2P(uriA04);
            c53eA0L.A2T(A08);
            c53eA0L.A2O(0.66871166f);
            c53cA0F = AbstractC22352AkD.A0F(c53eA0L);
        }
        c2h4A0V2.A00(c53cA0F);
        BOE boe2 = this.A05;
        if (boe2 != null && (bodA0w = boe2.A0w()) != null && bodA0w.getBooleanValue(296874887)) {
            C64X c64x = new C64X(-16777216);
            c64x.CxJ(true);
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num2 = C0RG.A0Y;
            C29X c29xA0T = AbstractC165637oT.A0T(AbstractC22362AkN.A0V(C61692qy.A01(null, num2, c2gd, 1), AbstractC165607oQ.A0s(num2, 1, jA0F), 1, jA0F), num, c64x);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            anonymousClass271A0J = AbstractC165617oR.A0J(new IRE(SY2.A3o, EnumC40079Izt.SIZE_24, EnumC40081Izv.OUTLINE, EnumC41571rt.A1V, null), c41681s63, AbstractC165627oS.A0V(c41681s63), c29xA0T);
        }
        c2h4A0V2.A00(anonymousClass271A0J);
        return AbstractC165607oQ.A0Y(C2H5.A0e(c41681s62, c2h4A0V2, c29xA01), c41681s6, c2h4A0V, c29xA0K);
    }
}
