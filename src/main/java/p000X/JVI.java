package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JVI {
    public final C273418w A00 = C273518x.A00(32821);

    public final JY2 A00(Context context, InterfaceC44620Kze interfaceC44620Kze) {
        C18P.A1I(context, interfaceC44620Kze);
        C53472Zx c53472Zx = (C53472Zx) AbstractC272018e.A07(context, 16802);
        C4KU c4ku = (C4KU) C273418w.A0D(this.A00);
        AbstractC22360AkL.A1O(c53472Zx, c4ku);
        JY2 jy2 = new JY2();
        jy2.A04 = c53472Zx;
        QXI qxi = new QXI();
        float[] fArr = qxi.A07;
        fArr[0] = 0.5f;
        fArr[1] = 0.5f;
        int iA00 = C0CS.A00(context, 32.0f);
        int iA002 = C0CS.A00(context, 2.0f);
        int i = iA00 + (iA002 * 2);
        int i2 = i / 2;
        c53472Zx.A08(context);
        c53472Zx.A0C(true);
        int i3 = i - iA002;
        c53472Zx.A04.setBounds(iA002, iA002, i3, i3);
        Drawable drawable = c53472Zx.A03;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i);
        }
        C2D2 c2d2A03 = c4ku.A03(i, i);
        jy2.A02 = c2d2A03;
        Bitmap bitmapA0D = AbstractC22353AkE.A0D(c2d2A03);
        jy2.A00 = bitmapA0D;
        bitmapA0D.setHasAlpha(true);
        Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapA0D);
        jy2.A01 = canvasA0S;
        Paint paintA0U = AbstractC36435HSq.A0U();
        paintA0U.setColor(AbstractC36435HSq.A0H(context));
        paintA0U.setAntiAlias(true);
        float f = i2;
        canvasA0S.drawCircle(f, f, f, paintA0U);
        jy2.A03 = interfaceC44620Kze.A6b(qxi);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jy2;
    }
}
