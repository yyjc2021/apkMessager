package p000X;

import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVQ extends AbstractC63432tz {
    public static final Rect A08 = new Rect(0, 0, 0, 0);
    public static final RectF A09 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_TEXT)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A04;
    public C89744Gn A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    public IVQ() {
        super("ReactionTab");
    }

    public static IJI A05(C41681s6 c41681s6) {
        IVQ ivq = new IVQ();
        IJI iji = new IJI(ivq, c41681s6, 0, 0);
        iji.A03 = new String[]{"index", "isSelected", "selectedTabBackgroundColor", "tabTextColor", "tabTextSize", "tabWidth", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        iji.A02 = bitSetA1D;
        iji.A01 = ivq;
        iji.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iji;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            View view = ((C4b5) obj).A00;
            int iA0N = AbstractC36437HSs.A0N(c89744Gn.A03, 0);
            C18O.A1K(c41681s6, 0, view);
            C1GB c1gb = c41681s6.A02;
            if (c1gb != null && (c89744Gn2 = ((IVQ) c1gb).A05) != null) {
                C40743JQm c40743JQm = new C40743JQm();
                c40743JQm.A01 = view;
                c40743JQm.A00 = iA0N;
                c89744Gn2.A00(c40743JQm);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A00;
        int i2 = this.A02;
        int i3 = this.A04;
        int i4 = this.A03;
        CharSequence charSequence = this.A06;
        boolean z = this.A07;
        String strA0O = c41681s6.A0O();
        boolean z2 = this.A07;
        int i5 = this.A01;
        J8W j8w = new J8W();
        j8w.A01 = strA0O;
        j8w.A02 = z2;
        j8w.A00 = i5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable drawable = (Drawable) c41681s6.A0N(j8w, strA0O, 0);
        Drawable drawable2 = drawable;
        if (drawable == null) {
            boolean z3 = this.A07;
            int i6 = this.A01;
            ShapeDrawable shapeDrawable = null;
            if (z3) {
                float[] fArr = new float[8];
                int i7 = 0;
                do {
                    fArr[i7] = 49.0f;
                    i7++;
                } while (i7 < 8);
                ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(fArr, A09, null));
                shapeDrawable2.setPadding(A08);
                shapeDrawable2.mutate();
                shapeDrawable2.setColorFilter(i6, PorterDuff.Mode.SRC_IN);
                shapeDrawable = shapeDrawable2;
            }
            c41681s6.A0U(j8w, shapeDrawable, strA0O, 0);
            drawable2 = shapeDrawable;
        }
        C24750yX.A0G(charSequence, 5);
        C5EU c5eu = (C5EU) AbstractC272018e.A05(67704);
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        AbstractC165607oQ.A1M(c2imA05);
        c2imA05.A0G();
        c2imA05.A1Q(drawable2);
        AbstractC36436HSr.A1P(c2imA05, c41681s6, IVQ.class, "ReactionTab", AnonymousClass001.A1Z(i));
        c2imA05.A0L();
        c2imA05.A2l(1);
        c2imA05.A11(4.0f);
        c2imA05.A2J(z);
        c2imA05.A34(c5eu.getTransformation(charSequence, null));
        c2imA05.A2o(i2);
        c2imA05.A2s(i4);
        c2imA05.A1x(AnonymousClass277.ALL, 16.0f);
        c2imA05.A2v(C43911wQ.A00(c41681s6.A0C, null, C0RG.A00, C0RG.A0N));
        if (i3 > 0) {
            c2imA05.A1J(i3);
        }
        return c2imA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Boolean.valueOf(this.A07), Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), Integer.valueOf(this.A04), this.A06};
    }
}
