package p000X;

import android.content.res.Resources;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.ArrayList;

/* renamed from: X.7xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170497xh extends C1H4 {
    public final C186418px A00;
    public final MigColorScheme A01;
    public final int A02;
    public final FbUserSession A03;

    public C170497xh(FbUserSession fbUserSession, C186418px c186418px, MigColorScheme migColorScheme, int i) {
        C24750yX.A0G(migColorScheme, 2);
        this.A03 = fbUserSession;
        this.A01 = migColorScheme;
        this.A02 = i;
        this.A00 = c186418px;
    }

    private final AnonymousClass271 A05(C41681s6 c41681s6, InterfaceC881248q interfaceC881248q, int i, int i2) {
        int iAw9 = this.A01.Aw9();
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61682qx(C0RG.A0C, 0, Double.doubleToRawLongBits(2.0d)));
        C1287564u c1287564u = new C1287564u(c41681s6);
        c1287564u.A02(1.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c1287564u.A07(anonymousClass277, 1.0f);
        c1287564u.A08(anonymousClass277, iAw9);
        C1287664v c1287664vA01 = c1287564u.A01();
        Integer num = C0RG.A01;
        return C2H5.A0g(interfaceC881248q.AgU(), null, new C29X(new C29X(new C29X(new C29X(new C29X(c29x, new C61692qy(num, c1287664vA01, 1)), new C61672qw(num, 1.0f, 1)), new C61682qx(C0RG.A09, 0, Double.doubleToRawLongBits(i))), new C61682qx(C0RG.A0A, 0, Double.doubleToRawLongBits(EnumC45451zD.A09.A00()))), new C61682qx(C0RG.A0B, 0, Double.doubleToRawLongBits(i2))), null, null, null, null, null, false);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C170537xl.A00);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61682qx(C0RG.A07, 0, Double.doubleToRawLongBits(EnumC45451zD.A03.A00())));
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C41681s6 c41681s62 = c2h4.A00;
        c2h4.A00(A05(c41681s62, c2h4, 24, 0));
        int i = this.A02;
        C186418px c186418px = this.A00;
        boolean z = c186418px != null;
        Resources resources = c41681s62.A0C.getResources();
        C24750yX.A0C(resources);
        C0DK c0dk = new C0DK(resources);
        String quantityString = z ? resources.getQuantityString(R.plurals._name_removed__res_0x7f12013f, i, AnonymousClass001.A1Z(i)) : AbstractC480029j.A08(c2h4, 2132034907);
        if (quantityString == null) {
            C24750yX.A0F(quantityString);
        }
        if (c186418px == null) {
            c0dk.A03(quantityString);
        } else {
            String str = c186418px.A02;
            c0dk.A03(AbstractC480029j.A0A(c2h4, new Object[]{quantityString, str}, 2132034908));
            c0dk.A06(c186418px.A00, str, str, 33);
        }
        SpannableString spannableStringA00 = c0dk.A00();
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2p(this.A01);
        c2heA05.A2H(c186418px != null);
        c2heA05.A2v(false);
        c2heA05.A2q(spannableStringA00);
        c2heA05.A2L(spannableStringA00);
        c2heA05.A2o(C29T.A0A);
        c2heA05.A2n(C29V.A0B);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        c2heA05.A1s(anonymousClass277, enumC45451zD.A00());
        c2heA05.A1s(AnonymousClass277.END, enumC45451zD.A00());
        c2heA05.A1o(c28u);
        c2heA05.A1l(new C49332Fj(new C186678qR(5, c1075453gA00, this)));
        c2h4.A00(c2heA05.A2N());
        c2h4.A00(A05(c41681s62, c2h4, 0, 24));
        return C2H5.A0g(c41681s6, c2h4, c29x, null, c28u, c28u, null, null, false);
    }
}
