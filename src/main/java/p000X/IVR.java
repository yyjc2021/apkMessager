package p000X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes8.dex */
public final class IVR extends AbstractC63432tz {
    public static final CallerContext A0E;
    public static final InterfaceC84623wX A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CallerContext A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC84623wX A09;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0A;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0D;

    static {
        CallerContext.A0F("FigListItemComponentSpec");
        A0E = new CallerContext((ContextChain) null, "FigListItemComponentSpec", "fig_list_item", "fig_list_item", "fig_list_item");
        A0F = InterfaceC84623wX.A05;
    }

    public IVR() {
        super("FigListItemComponent");
        this.A00 = 3;
        this.A08 = A0E;
        this.A01 = 3;
        this.A02 = 3;
        this.A03 = 3;
        this.A09 = A0F;
        this.A04 = 2;
        this.A05 = 0;
    }

    public static C38379IJc A05(C41681s6 c41681s6) {
        IVR ivr = new IVR();
        C38379IJc c38379IJc = new C38379IJc(ivr, c41681s6, 0, 0);
        c38379IJc.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c38379IJc.A02 = bitSetA1D;
        c38379IJc.A00 = ivr;
        c38379IJc.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38379IJc;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2II c2iiA2N;
        FbUserSession fbUserSession = this.A07;
        CharSequence charSequence = this.A0D;
        CharSequence charSequence2 = this.A0C;
        C1GB c1gb = this.A0B;
        Drawable drawable = this.A06;
        CallerContext callerContext = this.A08;
        int i = this.A03;
        int i2 = this.A01;
        int i3 = this.A04;
        InterfaceC84623wX interfaceC84623wX = this.A09;
        int i4 = this.A05;
        int i5 = this.A00;
        C1GB c1gb2 = this.A0A;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93744aC.A1L(fbUserSession, 1, callerContext);
        C24750yX.A0G(interfaceC84623wX, 16);
        C272118f.A01(115091);
        int i6 = AbstractC40575JJr.A01[i3];
        if (charSequence2 == null || charSequence2.length() == 0) {
            c2iiA2N = null;
        } else {
            C2IJ c2ijA05 = C2II.A05(c41681s6, AbstractC40575JJr.A00[i5]);
            C2II c2ii = c2ijA05.A00;
            c2ii.A0a = false;
            c2ijA05.A2R(i2);
            c2ijA05.A2V(TextUtils.TruncateAt.END);
            c2ijA05.A2W(charSequence2);
            c2ii.A0Z = true;
            c2ijA05.A2A("list_item_body");
            c2iiA2N = c2ijA05.A2N();
        }
        C38388IJl c38388IJlA05 = IVM.A05(c41681s6);
        C1GB c1gbA2N = null;
        if (c1gb != null) {
            c1gbA2N = c1gb;
        } else if (drawable != null) {
            c1gbA2N = AbstractC165607oQ.A0g(drawable, c41681s6, 0).A2N();
        }
        c38388IJlA05.A2S(c1gbA2N);
        c38388IJlA05.A2Q(i6);
        C2IJ c2ijA052 = C2II.A05(c41681s6, AbstractC40575JJr.A03[i4]);
        C2II c2ii2 = c2ijA052.A00;
        c2ii2.A0a = false;
        c2ijA052.A2R(i);
        c2ijA052.A2V(TextUtils.TruncateAt.END);
        c2ii2.A0S = AbstractC43861wL.A03;
        c2ijA052.A2W(charSequence);
        c2ijA052.A2A("list_item_title");
        c38388IJlA05.A2R(c2ijA052.A2N());
        c38388IJlA05.A2R(c2iiA2N);
        c38388IJlA05.A2H(true);
        c38388IJlA05.A00.A03 = AbstractC165627oS.A0U(c1gb2);
        C28u c28u = C28u.CENTER;
        IVM ivm = c38388IJlA05.A00;
        ivm.A05 = c28u;
        C41731sB c41731sB = c38388IJlA05.A02;
        ivm.A00 = c41731sB.A05(C01882._name_removed__res_0x7f19001b);
        c38388IJlA05.A00.A01 = c41731sB.A05(C01882._name_removed__res_0x7f19001b);
        c38388IJlA05.A16(C01903.fig_white_background_with_pressed_state);
        c38388IJlA05.A16(C01903.fig_white_background_with_pressed_state);
        c38388IJlA05.A0D();
        IVM ivm2 = c38388IJlA05.A00;
        C24750yX.A0F(ivm2);
        return ivm2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0A, this.A0C, Integer.valueOf(this.A00), this.A08, this.A07, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), null, 0, false, null, this.A0B, this.A06, null, null, this.A09, Integer.valueOf(this.A04), null, null, this.A0D, Integer.valueOf(this.A05), false};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        IVR ivr = (IVR) super.makeShallowCopy();
        ivr.A0A = AbstractC22356AkH.A0L(ivr.A0A);
        C1GB c1gb = ivr.A0B;
        ivr.A0B = c1gb != null ? c1gb.makeShallowCopy() : null;
        return ivr;
    }
}
