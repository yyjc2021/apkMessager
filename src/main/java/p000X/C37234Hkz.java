package p000X;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;
import com.facebook.common.dextricks.StringTreeSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.Hkz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37234Hkz extends View {
    public float A00;
    public int A01;
    public C36995Hgk A02;
    public List A03;
    public static final int A05 = Color.argb(StringTreeSet.OFFSET_BASE_ENCODING, 255, 255, 255);
    public static final int A04 = Color.argb(20, 255, 255, 255);

    /* JADX WARN: Removed duplicated region for block: B:9:0x0060  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        boolean z;
        C24750yX.A0G(canvas, 0);
        List list = this.A03;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        for (Object obj : list) {
            J3L j3l = (J3L) obj;
            if (AbstractC165607oQ.A01(j3l.A00, this.A00) < 5.0f) {
                PointF pointF = j3l.A01;
                C36995Hgk c36995Hgk = this.A02;
                PointF pointF2 = (PointF) c36995Hgk.A01;
                z = true;
                if (((float) Math.sqrt(((float) Math.pow(pointF.x - pointF2.x, 2.0d)) + ((float) Math.pow((pointF.y / 0.5625f) - (pointF2.y / 0.5625f), 2.0d)))) >= c36995Hgk.A00) {
                    z = false;
                }
            }
            ((List) AbstractC22361AkM.A0n(Boolean.valueOf(z), linkedHashMapA10)).add(obj);
        }
        List<J3L> list2 = (List) linkedHashMapA10.get(AnonymousClass001.A0K());
        if (list2 == null) {
            list2 = C17700kr.A00;
        }
        List list3 = (List) linkedHashMapA10.get(false);
        if (list3 == null) {
            list3 = C17700kr.A00;
        }
        float fA04 = AbstractC36435HSq.A04(this) * ((PointF) this.A02.A01).x;
        float fA05 = AbstractC36435HSq.A05(this) * ((PointF) this.A02.A01).y;
        float fA042 = AbstractC36435HSq.A04(this) * this.A02.A00;
        Integer numA0r = AbstractC22354AkF.A0r();
        RadialGradient radialGradient = new RadialGradient(fA04, fA05, fA042, AbstractC12100Xa.A18(AbstractC16250gj.A1H(numA0r, numA0r, Integer.valueOf(A05), Integer.valueOf(A04))), (float[]) null, Shader.TileMode.CLAMP);
        Paint paintA0U = AbstractC36435HSq.A0U();
        paintA0U.setShader(radialGradient);
        paintA0U.setStrokeWidth(4.0f);
        Paint.Cap cap = Paint.Cap.ROUND;
        paintA0U.setStrokeCap(cap);
        paintA0U.setAlpha(178);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            PointF pointF3 = ((J3L) it.next()).A01;
            AbstractC11850Vz.A05(AbstractC16250gj.A1H(Float.valueOf(pointF3.x * AbstractC36435HSq.A04(this)), Float.valueOf(pointF3.y * AbstractC36435HSq.A05(this))), arrayListA0t);
        }
        canvas.drawPoints(AbstractC12100Xa.A17(arrayListA0t), paintA0U);
        for (J3L j3l2 : list2) {
            float f = this.A00 - j3l2.A00;
            float fExp = (float) Math.exp(((-1.0f) / 2.5f) * f * f);
            float f2 = (1.0f + (2.0f * fExp)) * 4.0f;
            Paint paintA0U2 = AbstractC36435HSq.A0U();
            paintA0U2.setShader(radialGradient);
            paintA0U2.setStrokeWidth(f2);
            paintA0U2.setStrokeCap(cap);
            AbstractC36435HSq.A1P((0.3f * fExp) + 0.7f, 255.0f, paintA0U2);
            PointF pointF4 = j3l2.A01;
            canvas.drawPoint(pointF4.x * AbstractC36435HSq.A04(this), pointF4.y * AbstractC36435HSq.A05(this), paintA0U2);
            float f3 = fExp * 1.5f * 4.0f;
            paintA0U2.setStrokeWidth(f2 / 2.0f);
            canvas.drawLines(AbstractC12100Xa.A17(AbstractC16250gj.A1H(Float.valueOf((pointF4.x * AbstractC36435HSq.A04(this)) - f3), Float.valueOf(pointF4.y * AbstractC36435HSq.A05(this)), Float.valueOf((pointF4.x * AbstractC36435HSq.A04(this)) + f3), Float.valueOf(pointF4.y * AbstractC36435HSq.A05(this)))), paintA0U2);
            canvas.drawLines(AbstractC12100Xa.A17(AbstractC16250gj.A1H(Float.valueOf(pointF4.x * AbstractC36435HSq.A04(this)), Float.valueOf((pointF4.y * AbstractC36435HSq.A05(this)) - f3), Float.valueOf(pointF4.x * AbstractC36435HSq.A04(this)), Float.valueOf((pointF4.y * AbstractC36435HSq.A05(this)) + f3))), paintA0U2);
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1112218047);
        super.onAttachedToWindow();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        valueAnimatorOfFloat.setDuration(20000L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(2);
        AbstractC36437HSs.A1B(valueAnimatorOfFloat);
        C36458HTw.A03(valueAnimatorOfFloat, this, 19);
        C0ID.A00(valueAnimatorOfFloat);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        c03gA0x.element = AbstractC41096Jc5.A01((PointF) this.A02.A01);
        C23950we c23950we = new C23950we();
        c23950we.element = AbstractC41096Jc5.A00(this.A02.A00);
        C10700Qz c10700Qz = new C10700Qz();
        c10700Qz.element = AbstractC08010Dg.A01.A09(1200L, 1600L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(c10700Qz.element);
        valueAnimatorOfFloat2.setRepeatCount(-1);
        valueAnimatorOfFloat2.addUpdateListener(new C42067Jus(1, c03gA0x, c23950we, this));
        valueAnimatorOfFloat2.addListener(new C42046JuX(this, c23950we, c10700Qz, c03gA0x));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(2.0f, 0.5f);
        valueAnimatorOfFloat3.setDuration(1000L);
        C36458HTw.A03(valueAnimatorOfFloat3, this, 20);
        HUM.A00(valueAnimatorOfFloat3, valueAnimatorOfFloat2, 9);
        C0ID.A00(valueAnimatorOfFloat3);
        C0DX.A0C(731979659, iA06);
    }
}
