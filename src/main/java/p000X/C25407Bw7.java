package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bw7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25407Bw7 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5D2 A02;

    public C25407Bw7() {
        super("CircularIconTileLayout");
    }

    public static BY1 A05(C41681s6 c41681s6) {
        C25407Bw7 c25407Bw7 = new C25407Bw7();
        BY1 by1 = new BY1(c25407Bw7, c41681s6, 0, 0);
        by1.A03 = AbstractC93744aC.A1b();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        by1.A02 = bitSetA1D;
        by1.A01 = c25407Bw7;
        by1.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return by1;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Integer num;
        C5D2 c5d2 = this.A02;
        int i = this.A00;
        C24750yX.A0H(c41681s6, 0, c5d2);
        ShapeDrawable shapeDrawableA0G = AbstractC22358AkJ.A0G();
        shapeDrawableA0G.setIntrinsicWidth(i);
        shapeDrawableA0G.setIntrinsicHeight(i);
        shapeDrawableA0G.getPaint().setColor(c5d2.A00);
        C27592CyD c27592CyD = c5d2.A01;
        Context contextA00 = C41681s6.A00(c41681s6);
        Drawable drawable = c27592CyD.A01;
        if (drawable == null && (num = c27592CyD.A02) != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                throw AnonymousClass001.A0L("Failed requirement.");
            }
            drawable = contextA00.getDrawable(iIntValue);
        }
        Drawable drawableA03 = C45801zo.A03.A03(C18N.A0F(contextA00), drawable, c27592CyD.A00);
        if (drawableA03 == null) {
            return null;
        }
        int minimumWidth = (i - drawableA03.getMinimumWidth()) / 2;
        int minimumHeight = (i - drawableA03.getMinimumHeight()) / 2;
        LayerDrawable layerDrawableA0F = AbstractC22358AkJ.A0F(shapeDrawableA0G, drawableA03);
        layerDrawableA0F.setLayerInset(1, minimumWidth, minimumHeight, minimumWidth, minimumHeight);
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(layerDrawableA0F, c41681s6, 0);
        c49312FhA0g.A2L(c5d2.A02);
        c49312FhA0g.A1B(0);
        return c49312FhA0g.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        int iA04 = AbstractC22364AkP.A04(c41681s6);
        if (Integer.valueOf(iA04) != null) {
            this.A00 = iA04;
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return C18O.A1a(this.A01, this.A02, this.A00);
    }
}
