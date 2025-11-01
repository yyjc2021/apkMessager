package p000X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import com.meta.metaai.shared.litho.p129ui.particlering.ParticleRingView$updateToSparkleType$1;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hl4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37237Hl4 extends View {
    public float A00;
    public float A01;
    public Paint A02;
    public Paint A03;
    public Path A04;
    public RectF A05;
    public EnumC39751IuK A06;
    public EnumC39841Ivm A07;
    public List A08;
    public List A09;
    public C4D0 A0A;
    public InterfaceC880948m A0B;
    public InterfaceC880948m A0C;
    public boolean A0D;
    public float[] A0E;
    public int[] A0F;
    public PointF[] A0G;
    public JZ4[][] A0H;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final C03R A00(EnumC39841Ivm enumC39841Ivm) {
        int i = 6;
        int i2 = 24;
        switch (enumC39841Ivm.ordinal()) {
            case 0:
                i = 12;
                return C18O.A0y(Integer.valueOf(i), i2);
            case 1:
                i = 0;
                i2 = 12;
                return C18O.A0y(Integer.valueOf(i), i2);
            case 2:
                i = 0;
                return C18O.A0y(Integer.valueOf(i), i2);
            case 3:
                i = -1;
                i2 = -1;
                return C18O.A0y(Integer.valueOf(i), i2);
            case 4:
                i = 0;
                i2 = 6;
                return C18O.A0y(Integer.valueOf(i), i2);
            case 5:
                i2 = 12;
                return C18O.A0y(Integer.valueOf(i), i2);
            case 6:
                i = 13;
                i2 = 18;
                return C18O.A0y(Integer.valueOf(i), i2);
            case 7:
                i = 19;
                return C18O.A0y(Integer.valueOf(i), i2);
            default:
                throw C18N.A16();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(PointF pointF, C37237Hl4 c37237Hl4, int i, int i2, boolean z) {
        boolean z2;
        float f;
        Iterator it = new C066307b(0, 3).iterator();
        while (it.hasNext()) {
            int iA03 = AbstractC22352AkD.A03(it);
            Iterator it2 = new C066307b(0, 24).iterator();
            while (it2.hasNext()) {
                int iA032 = AbstractC22352AkD.A03(it2);
                JZ4[][] jz4Arr = c37237Hl4.A0H;
                JZ4 jz4 = jz4Arr[iA03][iA032];
                if (i <= iA032) {
                    z2 = iA032 <= i2;
                }
                if (z2 == jz4.A02) {
                    f = jz4.A00;
                } else {
                    f = c37237Hl4.A00 + (iA03 * c37237Hl4.A01 * (z2 ? pointF.x : pointF.y));
                }
                EnumC39750IuJ enumC39750IuJ = z2 ? (EnumC39750IuJ) ((List) c37237Hl4.A09.get(iA03)).get(iA032) : z ? EnumC39750IuJ.A02 : jz4.A01;
                JZ4[] jz4Arr2 = jz4Arr[iA03];
                if (!z) {
                    z2 = jz4.A02;
                }
                C24750yX.A0G(enumC39750IuJ, 1);
                JZ4 jz42 = new JZ4();
                jz42.A00 = f;
                jz42.A01 = enumC39750IuJ;
                jz42.A02 = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                jz4Arr2[iA032] = jz42;
            }
        }
        c37237Hl4.invalidate();
    }

    public final void A02() {
        if (this.A0D) {
            this.A0D = false;
            AbstractC22357AkI.A1V(this.A0C);
            A03(EnumC39751IuK.A02, EnumC39841Ivm.A06, 300L, false);
        }
    }

    public final void A03(EnumC39751IuK enumC39751IuK, EnumC39841Ivm enumC39841Ivm, long j, boolean z) {
        boolean zA0V = C24750yX.A0V(enumC39841Ivm, enumC39751IuK);
        if (this.A07 == enumC39841Ivm) {
            EnumC39751IuK enumC39751IuK2 = this.A06;
            z = enumC39751IuK2 != enumC39751IuK;
            if (enumC39751IuK2 == enumC39751IuK) {
                return;
            }
        }
        InterfaceC880948m interfaceC880948m = this.A0B;
        if ((interfaceC880948m != null && interfaceC880948m.BV1() == zA0V) || z) {
            AbstractC22357AkI.A1V(this.A0B);
            C03R c03rA00 = A00(this.A07);
            A01((PointF) AbstractC061004r.A03(this.A0G), this, AbstractC22357AkI.A04(c03rA00), AbstractC22356AkH.A04(c03rA00), zA0V);
            if (z) {
                this.A06 = enumC39751IuK;
                return;
            }
        }
        this.A07 = enumC39841Ivm;
        this.A06 = enumC39751IuK;
        C03R c03rA002 = A00(enumC39841Ivm);
        int iA04 = AbstractC22357AkI.A04(c03rA002);
        int iA042 = AbstractC22356AkH.A04(c03rA002);
        if (z) {
            this.A0B = AbstractC42681u7.A02(null, null, new ParticleRingView$updateToSparkleType$1(this, null, iA04, iA042, j), this.A0A, 3);
        } else {
            A01((PointF) AbstractC061004r.A03(this.A0G), this, iA04, iA042, zA0V);
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-167162208);
        super.onAttachedToWindow();
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        this.A0A = AbstractC42831uN.A02(C0AQ.A02(AbstractC42631u1.A00, new C42451tj(null)));
        C0DX.A0C(1528476605, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(932230716);
        super.onDetachedFromWindow();
        AbstractC42831uN.A04(null, this.A0A);
        InterfaceC880948m interfaceC880948m = this.A0B;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A0B = null;
        A02();
        A02();
        A03(EnumC39751IuK.A02, EnumC39841Ivm.A06, 300L, false);
        C0DX.A0C(1460868931, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        int i = 0;
        for (Object obj : this.A08) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            List list = (List) obj;
            Paint paint = this.A06 == EnumC39751IuK.A03 ? this.A03 : this.A02;
            JZ4[] jz4Arr = this.A0H[i];
            int length = jz4Arr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                JZ4 jz4 = jz4Arr[i3];
                int i5 = i4 + 1;
                PointF pointF = (PointF) list.get(i4);
                float f = jz4.A00;
                float f2 = pointF.x - f;
                float f3 = pointF.y - f;
                if (jz4.A01 == EnumC39750IuJ.A02) {
                    canvas.drawCircle(f2 + f, f3 + f, f, paint);
                } else {
                    RectF rectF = this.A05;
                    float f4 = 2.0f * f;
                    rectF.set(f2, f3, f4 + f2, f4 + f3);
                    float fWidth = rectF.width() / 8.0f;
                    float fWidth2 = rectF.width() / 6.0f;
                    Path path = this.A04;
                    path.reset();
                    float f5 = rectF.left;
                    float f6 = fWidth / 2.0f;
                    float fCenterY = rectF.centerY() - f6;
                    path.arcTo(f5, fCenterY, f5 + fWidth, fCenterY + fWidth, 180.0f, 45.0f, false);
                    float f7 = 2.0f * fWidth2;
                    path.lineTo(rectF.left + f7, rectF.top + f7);
                    float fCenterX = rectF.centerX() - f6;
                    path.lineTo(fCenterX, rectF.top + f6);
                    float f8 = rectF.top;
                    float f9 = fCenterX + fWidth;
                    path.arcTo(fCenterX, f8, f9, f8 + fWidth, 225.0f, 45.0f, false);
                    path.arcTo(fCenterX, f8, f9, f8 + fWidth, 270.0f, 45.0f, false);
                    path.lineTo(rectF.centerX() + fWidth2, rectF.top + f7);
                    float f10 = rectF.right - f6;
                    float f11 = fWidth / 1.8f;
                    float fCenterY2 = rectF.centerY() - f11;
                    path.lineTo(f10, fCenterY2);
                    float f12 = rectF.right - fWidth;
                    float f13 = fCenterY2 + fWidth;
                    path.arcTo(f12, fCenterY2, f12 + fWidth, f13, 315.0f, 45.0f, false);
                    path.arcTo(f12, fCenterY2, f12 + fWidth, f13, 0.0f, 45.0f, false);
                    path.lineTo(rectF.centerX() + fWidth2, rectF.bottom - f7);
                    path.lineTo(rectF.centerX() + f6, rectF.bottom - f6);
                    float fCenterX2 = rectF.centerX() - f6;
                    float f14 = rectF.bottom - fWidth;
                    float f15 = fCenterX2 + fWidth;
                    path.arcTo(fCenterX2, f14, f15, f14 + fWidth, 45.0f, 45.0f, false);
                    path.arcTo(fCenterX2, f14, f15, f14 + fWidth, 90.0f, 45.0f, false);
                    path.lineTo(rectF.centerX() - fWidth2, rectF.bottom - f7);
                    path.lineTo(rectF.left + f6, rectF.centerY() + f6);
                    float f16 = rectF.left;
                    float fCenterY3 = rectF.centerY() - f11;
                    path.arcTo(f16, fCenterY3, f16 + fWidth, fCenterY3 + fWidth, 135.0f, 45.0f, false);
                    canvas.drawPath(path, paint);
                }
                i3++;
                i4 = i5;
            }
            i = i2;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-844558817);
        super.onSizeChanged(i, i2, i3, i4);
        this.A00 = C09670Ly.A01(AbstractC36435HSq.A04(this) / 150.0f);
        this.A01 = C09670Ly.A01(AbstractC36435HSq.A04(this) / 200.0f);
        float height = (getHeight() * 3) / 4.0f;
        this.A02.setShader(new LinearGradient(height, AbstractC36435HSq.A05(this) - height, AbstractC36435HSq.A04(this) - height, height, this.A0F, this.A0E, Shader.TileMode.CLAMP));
        float fA05 = AbstractC36435HSq.A05(this) / 2.5f;
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        List list = this.A08;
        list.clear();
        float fA04 = AbstractC36435HSq.A04(this) / 25.0f;
        Iterator it = new C066307b(1, 4).iterator();
        while (it.hasNext()) {
            int iA03 = AbstractC22352AkD.A03(it);
            Iterator it2 = new C066307b(0, 7).iterator();
            while (it2.hasNext()) {
                fArr[AbstractC22352AkD.A03(it2)] = fA05 - ((iA03 - 1) * fA04);
            }
            float f = iA03 * fA04;
            RectF rectF = new RectF(f, f, AbstractC36435HSq.A04(this) - f, AbstractC36435HSq.A05(this) - f);
            Path pathA0W = AbstractC36435HSq.A0W();
            pathA0W.addRoundRect(rectF, fArr, Path.Direction.CW);
            boolean zA1N = AnonymousClass001.A1N(iA03 % 2);
            PointF[] pointFArr = new PointF[25];
            PathMeasure pathMeasure = new PathMeasure(pathA0W, false);
            PathMeasure pathMeasure2 = new PathMeasure(pathA0W, false);
            RectF rectFA0a = AbstractC36435HSq.A0a();
            pathA0W.computeBounds(rectFA0a, false);
            float length = pathMeasure2.getLength() / 25.0f;
            float fCenterX = rectFA0a.centerX();
            PointF pointFA0X = zA1N ? AbstractC36435HSq.A0X(fCenterX, rectFA0a.top) : AbstractC36435HSq.A0X(fCenterX + (length / 2.0f), rectFA0a.top);
            float[] fArr2 = {0.0f, 0.0f};
            float f2 = 0.0f;
            while (pointFA0X.x > fArr2[0]) {
                pathMeasure2.getPosTan(f2, fArr2, null);
                f2 += 1.0f;
            }
            float length2 = pathMeasure.getLength();
            float f3 = length2 / 25.0f;
            float[] fArr3 = {0.0f, 0.0f};
            int i5 = 0;
            do {
                pathMeasure.getPosTan(f2, fArr3, null);
                AbstractC36439HSu.A1Z(pointFArr, fArr3[0], fArr3[1], i5);
                i5++;
                f2 = (f2 + f3) % length2;
            } while (i5 < 25);
            list.add(AbstractC061004r.A0C(pointFArr));
        }
        C0DX.A0C(-1165878723, iA06);
    }
}
