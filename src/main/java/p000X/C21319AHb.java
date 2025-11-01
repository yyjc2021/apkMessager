package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.AHb, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21319AHb implements InterfaceC53942ai {
    public C45761zk A00;
    public MigColorScheme A01;

    @Override // p000X.InterfaceC53942ai
    public Drawable AJZ(Context context, C53612aB c53612aB) {
        C24750yX.A0G(context, 0);
        Drawable drawableA09 = this.A00.A09(EnumC34131dQ.A73);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable.getPaint();
        MigColorScheme migColorScheme = this.A01;
        paint.setColor(migColorScheme.B3Y());
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
        shapeDrawable2.getPaint().setColor(migColorScheme.Az7());
        shapeDrawable2.getPaint().setStyle(Paint.Style.STROKE);
        shapeDrawable2.getPaint().setStrokeWidth(AbstractC165617oR.A00(C18N.A0F(context), AbstractC165607oQ.A02(EnumC45451zD.A09)));
        int iRound = Math.round(AbstractC165617oR.A00(C18N.A0F(context), 24.0f));
        shapeDrawable.setIntrinsicWidth(iRound);
        shapeDrawable.setIntrinsicHeight(iRound);
        shapeDrawable2.setIntrinsicWidth(iRound);
        shapeDrawable2.setIntrinsicHeight(iRound);
        int iRound2 = Math.round(AbstractC165617oR.A00(C18N.A0F(context), AbstractC165607oQ.A02(EnumC45451zD.A07)));
        int iRound3 = Math.round(AbstractC165617oR.A00(C18N.A0F(context), 6.0f));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, shapeDrawable2, drawableA09});
        layerDrawable.setLayerInset(0, iRound2, iRound2, iRound2, iRound2);
        layerDrawable.setLayerInset(1, iRound2, iRound2, iRound2, iRound2);
        layerDrawable.setLayerInset(2, iRound3, iRound3, iRound3, iRound3);
        return layerDrawable;
    }

    @Override // p000X.InterfaceC53942ai
    public int Ab1() {
        return 0;
    }

    @Override // p000X.InterfaceC53942ai
    public float Ab2() {
        return 4.0f;
    }
}
