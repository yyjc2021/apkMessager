package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Boy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25007Boy extends C1H4 {
    public static final CallerContext A05 = CallerContext.A0B("CutoutStyleComponent");
    public FbUserSession A00;
    public BTS A01;
    public C29X A02;
    public MigColorScheme A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A03;
        Drawable drawable = (Drawable) C29691Dwk.A00(c479229a, this, new Object[]{migColorScheme}, 35);
        BTS bts = this.A01;
        int iA00 = AbstractC22359AkK.A00(c479229a, C29691Dwk.A01(this, c479229a, 34), new Object[]{bts});
        float fA00 = AbstractC22358AkJ.A00(c479229a, new C29674DwT(this, 10), new Object[]{bts});
        C53G c53gA0E = AbstractC165607oQ.A0E();
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC165607oQ.A1J(c53gA0E, AbstractC165607oQ.A09(c41681s6).getDimension(C01882._name_removed__res_0x7f19001b));
        c53gA0E.A07(drawable);
        C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
        C29X c29x = this.A02;
        C1287664v c1287664vA01 = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A2P((Uri) bts.A00);
        c53eA06.A2T(A05);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c53eA06.A1t(anonymousClass277, fA00);
        boolean z = this.A04;
        if (z) {
            Resources resourcesA09 = AbstractC165607oQ.A09(c41681s62);
            int iBOc = migColorScheme.BOc();
            Integer numValueOf = Integer.valueOf(iBOc);
            C1287564u c1287564u = new C1287564u(c41681s62);
            AbstractC22355AkG.A1B(c1287564u, AbstractC22359AkK.A0o(c1287564u, c2h4A0V, anonymousClass277, numValueOf, iBOc), anonymousClass277, ((int) resourcesA09.getDimension(C01882._name_removed__res_0x7f190008)) | 9221401712017801216L);
            c1287564u.A04(AbstractC165617oR.A02(c2h4A0V, ((int) resourcesA09.getDimension(C01882._name_removed__res_0x7f19001b)) | 9221401712017801216L));
            c1287664vA01 = c1287564u.A01();
        }
        c53eA06.A1U(c1287664vA01);
        c53eA06.A1Q(drawable);
        c53eA06.A2R(c53fA0G);
        c53eA06.A1J(iA00);
        c53eA06.A19(iA00);
        AbstractC22356AkH.A1B(c53eA06, c2h4A0V);
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        Resources resourcesA092 = AbstractC165607oQ.A09(c41681s62);
        int iOrdinal = ((EnumC25919CJr) bts.A01).ordinal();
        if (iOrdinal == 1) {
            i = 2132027092;
        } else if (iOrdinal == 0) {
            i = 2132027093;
        } else {
            if (iOrdinal != 3 && iOrdinal != 2) {
                throw C18N.A16();
            }
            i = 2132027094;
        }
        c2heA05.A2q(resourcesA092.getText(i));
        c2heA05.A2Z();
        AbstractC165617oR.A1D(c2heA05, EnumC45451zD.A05);
        c2heA05.A2n(z ? C29V.A09 : C29V.A05);
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA05);
        return C2H5.A0E(c41681s6, c2h4A0V, c29x);
    }
}
