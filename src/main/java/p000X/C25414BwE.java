package p000X;

import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwE */
/* loaded from: classes6.dex */
public final class C25414BwE extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public S2B A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A05;

    public C25414BwE() {
        super("PIIM4MigPrimaryButton");
    }

    public static BX2 A05(C41681s6 c41681s6) {
        C25414BwE c25414BwE = new C25414BwE();
        BX2 bx2 = new BX2(c25414BwE, c41681s6, 0, 0);
        bx2.A03 = new String[]{"businessColor", "fbUserSession", "migColorScheme", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        bx2.A02 = bitSetA1D;
        bx2.A01 = c25414BwE;
        bx2.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bx2;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            S2B s2b = ((C25414BwE) c4aq).A03;
            if (s2b != null) {
                s2b.onClick(view);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C94074al c94074al;
        FbUserSession fbUserSession = this.A02;
        CharSequence charSequence = this.A05;
        int i = this.A00;
        MigColorScheme migColorScheme = this.A04;
        int i2 = this.A01;
        C48174MvI c48174MvI = (C48174MvI) AbstractC272018e.A05(132705);
        int dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
        if (c48174MvI.A01) {
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A0H();
            c2heA05.A2q(charSequence);
            c2heA05.A2n(EnumC84673wg.A05);
            c2heA05.A2b();
            c2heA05.A2p(migColorScheme);
            AbstractC165617oR.A1D(c2heA05, EnumC45451zD.A05);
            c2heA05.A1a(c41681s6.A0B(C25414BwE.class, "PIIM4MigPrimaryButton"));
            c94074al = c2heA05;
        } else {
            C94074al c94074alA05 = C94064ak.A05(c41681s6);
            c94074alA05.A2Y(fbUserSession);
            C94064ak c94064ak = c94074alA05.A01;
            c94064ak.A00 = dimensionPixelSize;
            c94074alA05.A0i(100.0f);
            c94074alA05.A2R(48.0f);
            AbstractC22355AkG.A1R(c94074alA05, EnumC45451zD.A03);
            c94074alA05.A2b(charSequence);
            AbstractC22356AkH.A1G(c94074alA05, C2IH.A06);
            c94074alA05.A2d(false);
            c94074alA05.A2M(true);
            c94064ak.A0C = ((AbstractC88894Cm) c94074alA05).A02.A0A(i2);
            c94074alA05.A2X(AbstractC50172Iv.A03(dimensionPixelSize, i, i));
            AbstractC165607oQ.A1N(c94074alA05, c41681s6, C25414BwE.class, "PIIM4MigPrimaryButton");
            c94074alA05.A2W(-1);
            c94074al = c94074alA05;
        }
        C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
        c26uA0Q.A0q(100.0f);
        c26uA0Q.A2P(c94074al.A2N());
        AbstractC93744aC.A1D(c26uA0Q, EnumC45451zD.A03);
        AbstractC165617oR.A1D(c26uA0Q, EnumC45451zD.A09);
        AbstractC165617oR.A1B(c26uA0Q, EnumC45451zD.A04);
        return c26uA0Q.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A03, this.A02, Integer.valueOf(this.A01), AnonymousClass001.A0K(), this.A04, this.A05};
    }
}
