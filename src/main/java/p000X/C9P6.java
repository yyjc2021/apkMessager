package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;

/* renamed from: X.9P6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9P6 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    public C9P6() {
        super("ProfileImageBadgeOverlay");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        FbUserSession fbUserSession = this.A02;
        C1GB c1gb = this.A03;
        String str = this.A05;
        MigColorScheme migColorScheme = this.A04;
        int i = this.A00;
        int i2 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18O.A1M(fbUserSession, 1, migColorScheme);
        Context contextA00 = C41681s6.A00(c41681s6);
        int iA00 = C0CS.A00(contextA00, i);
        float dimension = contextA00.getResources().getDimension(C01882._name_removed__res_0x7f190008);
        int iA002 = C0CS.A00(contextA00, dimension);
        C53512a1 c53512a1 = new C53512a1(null, null, new PicSquare(new PicSquareUrlWithSize(iA00, str)), EnumC53502a0.PIC_SQUARE, null, EnumC51172Oe.A0T, null, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke(iA002, migColorScheme.BHB());
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2P(c1gb);
        C53482Zy c53482ZyA05 = C53462Zw.A05(c41681s6, 0);
        C53462Zw c53462Zw = c53482ZyA05.A01;
        c53462Zw.A0G = false;
        c53462Zw.A0F = true;
        c53482ZyA05.A0z(dimension);
        c53482ZyA05.A1Q(gradientDrawable);
        c53482ZyA05.A19(iA00);
        c53482ZyA05.A2P(c53512a1);
        c53482ZyA05.A12(i2);
        c53482ZyA05.A1v(AnonymousClass277.RIGHT, 0.0f);
        c53482ZyA05.A0R();
        c53462Zw.A05 = iA00;
        c53482ZyA05.A1J(iA00);
        return AbstractC165607oQ.A0X(c26uA01, c53482ZyA05.A2N());
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A03, this.A04, this.A02, this.A05};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C9P6 c9p6 = (C9P6) super.makeShallowCopy();
        c9p6.A03 = AbstractC93754aD.A0R(c9p6.A03);
        return c9p6;
    }
}
