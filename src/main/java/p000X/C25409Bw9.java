package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01892;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bw9 */
/* loaded from: classes6.dex */
public final class C25409Bw9 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    public C25409Bw9() {
        super("FigRadioButtonComponent");
    }

    public static C23988BWn A05(C41681s6 c41681s6) {
        C25409Bw9 c25409Bw9 = new C25409Bw9();
        C23988BWn c23988BWn = new C23988BWn(c25409Bw9, c41681s6, 0, 0);
        c23988BWn.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c23988BWn.A02 = bitSetA1D;
        c23988BWn.A00 = c25409Bw9;
        c23988BWn.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23988BWn;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A02;
        boolean z2 = this.A03;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s6);
        Drawable drawable = resourcesA0E.getDrawable(C01892.abc_btn_radio_to_on_mtrl_015);
        Drawable drawable2 = resourcesA0E.getDrawable(C01892.abc_btn_radio_to_on_mtrl_000);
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
        c25468Bx6.A0B = Boolean.valueOf(z);
        c25468Bx6.A0C = z2;
        C1GB c1gb = c41681s6.A02;
        c25468Bx6.A0A = c1gb == null ? null : ((C25409Bw9) c1gb).A01;
        c25468Bx6.A0D = zA0Q;
        c25468Bx6.A02 = intrinsicHeight;
        c25468Bx6.A08 = ImageView.ScaleType.CENTER;
        AbstractC88894Cm.A03(bitSet, bWmA05.A03);
        bWmA05.A0D();
        C25468Bx6 c25468Bx62 = bWmA05.A00;
        C24750yX.A0C(c25468Bx62);
        return c25468Bx62;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A02), this.A00, Boolean.valueOf(this.A03)};
    }
}
