package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01892;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bwy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25460Bwy extends AbstractC63432tz {
    public static final EnumC41571rt A05 = EnumC41571rt.A1H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;
    public C89744Gn A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A04;

    public C25460Bwy() {
        super("FigCheckBoxComponent");
        this.A01 = -10723742;
    }

    public static BWl A05(C41681s6 c41681s6) {
        C25460Bwy c25460Bwy = new C25460Bwy();
        BWl bWl = new BWl(c25460Bwy, c41681s6, 0, 0);
        bWl.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        bWl.A02 = bitSetA1D;
        bWl.A00 = c25460Bwy;
        bWl.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bWl;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        FbUserSession fbUserSession = this.A02;
        Boolean bool = this.A04;
        int iA03 = this.A00;
        int i = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        Context context = c41681s6.A0C;
        Resources resourcesA0F = C18N.A0F(context);
        Drawable drawable = resourcesA0F.getDrawable(C01892.abc_btn_check_to_on_mtrl_015);
        Drawable drawable2 = resourcesA0F.getDrawable(C01892.abc_btn_check_to_on_mtrl_000);
        int intrinsicHeight = drawable.getIntrinsicHeight();
        BWm bWmA05 = C25468Bx6.A05(c41681s6);
        C25468Bx6 c25468Bx6 = bWmA05.A00;
        c25468Bx6.A09 = fbUserSession;
        BitSet bitSet = bWmA05.A02;
        bitSet.set(zA0Q ? 1 : 0);
        c25468Bx6.A06 = drawable;
        bitSet.set(0);
        c25468Bx6.A07 = drawable2;
        bitSet.set(2);
        if (iA03 == 0) {
            iA03 = AbstractC22353AkE.A03(context, A05);
        }
        C25468Bx6 c25468Bx62 = bWmA05.A00;
        c25468Bx62.A01 = iA03;
        c25468Bx62.A05 = i;
        c25468Bx62.A0B = bool;
        c25468Bx62.A02 = intrinsicHeight;
        c25468Bx62.A0C = false;
        C1GB c1gb = c41681s6.A02;
        c25468Bx62.A0A = c1gb == null ? null : ((C25460Bwy) c1gb).A03;
        AbstractC88894Cm.A03(bWmA05.A02, bWmA05.A03);
        bWmA05.A0D();
        C25468Bx6 c25468Bx63 = bWmA05.A00;
        C24750yX.A0C(c25468Bx63);
        return c25468Bx63;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, Integer.valueOf(this.A00), this.A02, C18N.A0g(), null, Integer.valueOf(this.A01)};
    }
}
