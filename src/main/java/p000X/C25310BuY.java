package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.BuY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25310BuY extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5DC A02;

    public C25310BuY() {
        super("RoundRectangularIconTileLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Context context;
        FbUserSession fbUserSession = this.A01;
        C5DC c5dc = this.A02;
        int i = this.A00;
        boolean zA1a = AbstractC22361AkM.A1a(c41681s6, fbUserSession, c5dc);
        float[] fArr = new float[8];
        int i2 = 0;
        do {
            float fA02 = AbstractC22353AkE.A02();
            context = c41681s6.A0C;
            fArr[i2] = TypedValue.applyDimension(zA1a ? 1 : 0, fA02, C18O.A08(context));
            i2++;
        } while (i2 < 8);
        ShapeDrawable shapeDrawableA0E = AbstractC165637oT.A0E(fArr);
        shapeDrawableA0E.setIntrinsicWidth(i);
        shapeDrawableA0E.setIntrinsicHeight(i);
        shapeDrawableA0E.getPaint().setColor(c5dc.A00);
        Drawable drawableA03 = C45801zo.A03.A03(C18N.A0F(context), context.getDrawable(c5dc.A02), c5dc.A01);
        int minimumWidth = (i - (drawableA03 != null ? drawableA03.getMinimumWidth() : 0)) / 2;
        int minimumHeight = (i - (drawableA03 != null ? drawableA03.getMinimumHeight() : 0)) / 2;
        LayerDrawable layerDrawableA0F = AbstractC22358AkJ.A0F(shapeDrawableA0E, drawableA03);
        layerDrawableA0F.setLayerInset(zA1a ? 1 : 0, minimumWidth, minimumHeight, minimumWidth, minimumHeight);
        return AbstractC165607oQ.A0g(layerDrawableA0F, c41681s6, 0).A2N();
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
