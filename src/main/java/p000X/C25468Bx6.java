package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bx6 */
/* loaded from: classes6.dex */
public final class C25468Bx6 extends AbstractC63432tz {
    public static final EnumC41571rt A0E = EnumC41571rt.A1H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImageView.ScaleType A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A09;
    public C89744Gn A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    public C25468Bx6() {
        super("FigCompoundButtonComponent");
        this.A00 = C01903.fig_toggle_button_off_background;
        this.A02 = C01882._name_removed__res_0x7f190015;
        this.A03 = C01882._name_removed__res_0x7f190030;
        this.A04 = C01903.fig_toggle_button_off_background;
        this.A05 = -10723742;
    }

    public static BWm A05(C41681s6 c41681s6) {
        C25468Bx6 c25468Bx6 = new C25468Bx6();
        BWm bWm = new BWm(c25468Bx6, c41681s6, 0, 0);
        bWm.A03 = new String[]{"checkedDrawable", "fbUserSession", "uncheckedDrawable"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        bWm.A02 = bitSetA1D;
        bWm.A00 = c25468Bx6;
        bWm.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bWm;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        FbUserSession fbUserSession = this.A09;
        Drawable drawable = this.A06;
        Drawable drawable2 = this.A07;
        boolean z = this.A0C;
        Boolean bool = this.A0B;
        int i = this.A00;
        int i2 = this.A04;
        int iA03 = this.A01;
        int i3 = this.A05;
        ImageView.ScaleType scaleType = this.A08;
        int dimensionPixelSize = this.A02;
        int i4 = this.A03;
        boolean z2 = this.A0D;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        if (dimensionPixelSize == 2132344841) {
            dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(dimensionPixelSize);
        }
        C23986BWi c23986BWiA05 = C25441Bwf.A05(c41681s6);
        C25441Bwf c25441Bwf = c23986BWiA05.A00;
        c25441Bwf.A0C = fbUserSession;
        BitSet bitSet = c23986BWiA05.A02;
        bitSet.set(zA0Q ? 1 : 0);
        c25441Bwf.A08 = drawable;
        bitSet.set(0);
        c25441Bwf.A0A = drawable2;
        bitSet.set(2);
        c25441Bwf.A0E = bool;
        if (iA03 == 0) {
            iA03 = AbstractC22353AkE.A03(c41681s6.A0C, A0E);
        }
        C25441Bwf c25441Bwf2 = c23986BWiA05.A00;
        c25441Bwf2.A01 = iA03;
        C41731sB c41731sB = ((AbstractC88894Cm) c23986BWiA05).A02;
        c25441Bwf2.A00 = c41731sB.A08(R.attr._name_removed__res_0x7f04048e, 0);
        C25441Bwf c25441Bwf3 = c23986BWiA05.A00;
        c25441Bwf3.A06 = i3;
        c25441Bwf3.A05 = c41731sB.A08(R.attr._name_removed__res_0x7f04048e, 0);
        c23986BWiA05.A00.A07 = c41731sB.A0A(i);
        c23986BWiA05.A00.A09 = c41731sB.A0A(i2);
        c23986BWiA05.A00.A02 = c41731sB.A01(4.0f);
        C25441Bwf c25441Bwf4 = c23986BWiA05.A00;
        c25441Bwf4.A0B = scaleType;
        c25441Bwf4.A03 = dimensionPixelSize;
        c25441Bwf4.A04 = c41731sB.A05(i4);
        C25441Bwf c25441Bwf5 = c23986BWiA05.A00;
        c25441Bwf5.A0G = z;
        c25441Bwf5.A0H = z2;
        C1GB c1gb = c41681s6.A02;
        c25441Bwf5.A0D = c1gb == null ? null : ((C25468Bx6) c1gb).A0A;
        AbstractC88894Cm.A03(c23986BWiA05.A02, c23986BWiA05.A03);
        c23986BWiA05.A0D();
        C25441Bwf c25441Bwf6 = c23986BWiA05.A00;
        C24750yX.A0C(c25441Bwf6);
        return c25441Bwf6;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0B, Integer.valueOf(this.A00), this.A06, Integer.valueOf(this.A01), null, this.A09, Integer.valueOf(this.A02), Boolean.valueOf(this.A0C), Boolean.valueOf(this.A0D), this.A08, Integer.valueOf(this.A03), Integer.valueOf(this.A04), this.A07, Integer.valueOf(this.A05), null};
    }
}
