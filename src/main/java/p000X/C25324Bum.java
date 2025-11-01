package p000X;

import android.graphics.drawable.ShapeDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Bum, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25324Bum extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27269Crh A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    public C25324Bum() {
        super("CustomerFeedbackNumericRatingItem");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        int iA07 = AbstractC22360AkL.A07(c89744Gn.A03);
        C27269Crh c27269Crh = ((C25324Bum) c4aq).A02;
        C24750yX.A0G(c27269Crh, 1);
        C25496BxY.A07(c27269Crh.A01, c27269Crh.A02, c27269Crh.A03, iA07, AnonymousClass001.A1P(iA07, c27269Crh.A00));
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A03;
        String str = this.A04;
        boolean z = this.A05;
        int i = this.A00;
        C24750yX.A0H(c41681s6, 0, migColorScheme);
        ShapeDrawable shapeDrawableA05 = AbstractC50172Iv.A05(AbstractC165607oQ.A09(c41681s6).getDimension(C01882._name_removed__res_0x7f19000d), z ? migColorScheme.B7L() : migColorScheme.BCJ());
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        AbstractC22357AkI.A1F(c2heA0n);
        c2heA0n.A2q(str);
        c2heA0n.A1N(C01882._name_removed__res_0x7f190004);
        c2heA0n.A2Q();
        c2heA0n.A2n(z ? C29V.A0G : C29V.A09);
        c2heA0n.A2X();
        c2heA0n.A1Q(shapeDrawableA05);
        c2heA0n.A1a(c41681s6.A0F(C25324Bum.class, "CustomerFeedbackNumericRatingItem", AnonymousClass001.A1Z(i)));
        return c2heA0n.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, Integer.valueOf(this.A00), Boolean.valueOf(this.A05), this.A02, this.A04};
    }
}
