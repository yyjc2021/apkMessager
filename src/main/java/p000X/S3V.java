package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.Choreographer;
import android.view.View;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes11.dex */
public final class S3V extends View {
    public C56351S2g A00;
    public C41617JkX A01;
    public List A02;

    public static final void A00(S3V s3v) {
        if (s3v.getWidth() == 0 || s3v.getHeight() == 0) {
            return;
        }
        List<C57147Sgz> list = s3v.A02;
        for (C57147Sgz c57147Sgz : list) {
            C56351S2g c56351S2g = s3v.A00;
            RectF rectF = c57147Sgz.A01;
            float f = c57147Sgz.A00;
            List<TF6> list2 = c57147Sgz.A02;
            C24750yX.A0H(rectF, 0, list2);
            if (!c56351S2g.getBounds().isEmpty()) {
                Context context = c56351S2g.A01;
                int iA00 = C0CS.A00(context, 1200.0f);
                float fCenterX = ((c56351S2g.getBounds().centerX() - rectF.centerX()) / AbstractC22355AkG.A01(c56351S2g)) * 1.5f;
                float f2 = (rectF.left + rectF.right) / 2.0f;
                float f3 = (rectF.top + rectF.bottom) / 2.0f;
                HashMap mapA0w = AnonymousClass001.A0w();
                List<TD5> list3 = c56351S2g.A06;
                for (TD5 td5 : list3) {
                    mapA0w.put(td5.A03, td5);
                }
                float fA00 = C0CS.A00(context, -300.0f);
                float fA002 = C0CS.A00(context, -1000.0f);
                float fA003 = C0CS.A00(context, 700.0f);
                for (TF6 tf6 : list2) {
                    float f4 = 0.75f - 0.05f;
                    float fA02 = 0.05f + (AbstractC08010Dg.A01.A02() * f4);
                    Paint paint = new Paint();
                    paint.set(tf6.A01);
                    paint.setAlpha(255);
                    List list4 = c56351S2g.A07;
                    Object obj = mapA0w.get(tf6.A02.A03);
                    C24750yX.A0F(obj);
                    TF6 tf62 = new TF6(paint, (TD5) obj, tf6.A00);
                    TFF tff = tf62.A04;
                    TFF tff2 = tf6.A04;
                    float f5 = tff2.A05 + rectF.left;
                    float f6 = tff2.A06 + rectF.top;
                    float f7 = 1.0f - f;
                    tff.A05 = ((f2 - f5) * f7) + f5;
                    tff.A06 = ((f3 - f6) * f7) + f6;
                    tff.A03 = tff2.A03 * f;
                    tff.A04 = tff2.A04 * f;
                    tff.A02 = tff2.A02;
                    TG4 tg4 = tf62.A03;
                    tg4.A05 = fA02;
                    tg4.A06 = fA02;
                    tg4.A01 = iA00 * ((((fA02 - 0.05f) / f4) * (1.0f - 0.75f)) + 0.75f);
                    tg4.A04 = ((r18.A02() * (1.0f - (-1.0f))) - 1.0f) * 540.0f;
                    tg4.A08 = C0CS.A00(context, 200.0f) * (C56351S2g.A00(-1.0f, 1.0f) + fCenterX);
                    tg4.A09 = C56351S2g.A00(fA00, fA002);
                    tg4.A02 = fA003;
                    list4.add(tf62);
                }
                int iMax = Math.max(0, 66 - list2.size());
                for (int i = 0; i < iMax; i++) {
                    C08020Dh c08020Dh = AbstractC08010Dg.A00;
                    TD5 td52 = (TD5) AbstractC12100Xa.A0S(list3, c08020Dh);
                    AbstractC08010Dg abstractC08010Dg = AbstractC08010Dg.A01;
                    float f8 = 1.5f - 0.1f;
                    float fA022 = 0.1f + (abstractC08010Dg.A02() * f8);
                    float fA023 = 0.3f + (abstractC08010Dg.A02() * (0.6f - 0.3f));
                    List list5 = c56351S2g.A07;
                    TF6 tf63 = new TF6((Paint) AbstractC12100Xa.A0S(c56351S2g.A05, c08020Dh), td52, abstractC08010Dg.A07());
                    TFF tff3 = tf63.A04;
                    tff3.A05 = C56351S2g.A00(rectF.left, rectF.right);
                    tff3.A06 = C56351S2g.A00(rectF.top, rectF.bottom);
                    tff3.A03 = fA023;
                    tff3.A04 = fA023;
                    tff3.A02 = abstractC08010Dg.A02() * 360.0f;
                    TG4 tg42 = tf63.A03;
                    tg42.A01 = iA00 * ((((fA022 - 0.1f) / f8) * (1.0f - 0.75f)) + 0.75f);
                    tg42.A05 = fA022;
                    tg42.A06 = fA022;
                    int i2 = -1;
                    if (abstractC08010Dg.A0A()) {
                        i2 = 1;
                    }
                    tg42.A04 = i2 * (270.0f + (abstractC08010Dg.A02() * (540.0f - 270.0f)));
                    tg42.A08 = C0CS.A00(context, 200.0f) * (C56351S2g.A00(-1.0f, 1.0f) + fCenterX);
                    tg42.A09 = C56351S2g.A00(fA00, fA002);
                    tg42.A02 = fA003;
                    list5.add(tf63);
                }
                Choreographer choreographer = c56351S2g.A03;
                Choreographer.FrameCallback frameCallback = c56351S2g.A02;
                choreographer.removeFrameCallback(frameCallback);
                choreographer.postFrameCallback(frameCallback);
            }
        }
        list.clear();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        A00(this);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        C41617JkX.A00(this.A01);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        int iA06 = C0DX.A06(-1219045195);
        super.onWindowVisibilityChanged(i);
        C41617JkX c41617JkX = this.A01;
        c41617JkX.A00 = i;
        C41617JkX.A00(c41617JkX);
        C0DX.A0C(-215312546, iA06);
    }
}
