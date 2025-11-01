package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.BwC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25412BwC extends AbstractC63432tz {
    public static final int A04 = AbstractC22353AkE.A01() * 2;
    public static final int A05 = AbstractC22353AkE.A02() * 2;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C25412BwC() {
        super("PartialNuxProfilePicComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        View view;
        View.OnClickListener onClickListener;
        int i = c89744Gn.A01;
        if (i != -1760520986) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 342968920) {
                C4AQ c4aq = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                onClickListener = ((C25412BwC) c4aq).A00;
            }
            return null;
        }
        C4AQ c4aq2 = c89744Gn.A00.A01;
        view = ((C4b5) obj).A00;
        onClickListener = ((C25412BwC) c4aq2).A01;
        onClickListener.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        MigColorScheme migColorScheme = this.A03;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        Context context = c41681s6.A0C;
        boolean z = context.getResources().getBoolean(R.bool._name_removed__res_0x7f050002);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA012.A2R(c28u);
        if (z) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2Q();
            c49312FhA05.A0s(67.0f);
            c49312FhA05.A2S(context.getDrawable(C01892.profilepic));
            c26uA012.A2P(c49312FhA05.A2N());
        }
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n.A2v(false);
        c2heA0n.A2h(2132029743);
        c2heA0n.A2o(C29T.A06);
        c2heA0n.A2D(true);
        c2heA0n.A2U();
        c2heA0n.A0s(A04);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        float f = A05;
        c2heA0n.A1s(anonymousClass277, f);
        c2heA0n.A2Q();
        AbstractC165607oQ.A1L(c26uA012, c2heA0n);
        C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n2.A2v(false);
        c2heA0n2.A2h(2132029738);
        c2heA0n2.A2c();
        c2heA0n2.A2V();
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        AbstractC93744aC.A1E(c2heA0n2, enumC45451zD);
        c2heA0n2.A1s(anonymousClass277, f);
        c2heA0n2.A2Q();
        AbstractC165607oQ.A1L(c26uA012, c2heA0n2);
        C26u c26uA06 = C22826AsK.A06(c26uA012, c41681s6, c28u);
        c26uA06.A2S(z ? EnumC49622Gn.FLEX_START : EnumC49622Gn.CENTER);
        c26uA06.A0K();
        AbstractC22352AkD.A1G(c26uA06, c26uA01);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        C18O.A13(c26uA013, enumC45451zD2, anonymousClass277);
        c26uA013.A0L();
        C22824AsI c22824AsIA06 = C22824AsI.A06(c41681s6, migColorScheme);
        c22824AsIA06.A2Q(2132029737);
        AbstractC93744aC.A1E(c22824AsIA06, enumC45451zD2);
        AbstractC22354AkF.A1H(c22824AsIA06, c41681s6, C25412BwC.class, "PartialNuxProfilePicComponent", 342968920);
        c26uA013.A2P(c22824AsIA06.A2N());
        C22978Aup c22978AupA05 = C22977Auo.A05(c41681s6);
        c22978AupA05.A2P(2132029742);
        c22978AupA05.A2Q(migColorScheme);
        AbstractC22362AkN.A1N(c22978AupA05, enumC45451zD, enumC45451zD2);
        AbstractC22354AkF.A1H(c22978AupA05, c41681s6, C25412BwC.class, "PartialNuxProfilePicComponent", -1760520986);
        AbstractC22355AkG.A1C(c26uA013, c26uA01, c22978AupA05.A2N());
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A03, this.A02, this.A01};
    }
}
