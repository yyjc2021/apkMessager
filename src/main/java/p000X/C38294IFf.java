package p000X;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import java.util.Arrays;

/* renamed from: X.IFf */
/* loaded from: classes8.dex */
public final class C38294IFf extends C0JW implements InterfaceC30089E8a {
    public final float A00;
    public final float A01;
    public final float A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final C22901AtZ A06;
    public final InterfaceC44122KrS A07;
    public final float[] A08;
    public final InterfaceC44123KrT A09;

    public C38294IFf(C22901AtZ c22901AtZ, InterfaceC44122KrS interfaceC44122KrS, InterfaceC44123KrT interfaceC44123KrT, float[] fArr, float f, float f2, float f3, int i, int i2, int i3) {
        this.A09 = interfaceC44123KrT;
        this.A07 = interfaceC44122KrS;
        this.A03 = i;
        this.A06 = c22901AtZ;
        this.A01 = f;
        this.A04 = i2;
        this.A05 = i3;
        this.A02 = f2;
        this.A08 = fArr;
        this.A00 = f3;
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x011f  */
    @Override // p000X.InterfaceC30089E8a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void APS(Canvas canvas, C41722JmS c41722JmS) {
        C24750yX.A0G(c41722JmS, 1);
        Paint paintA0V = c41722JmS.A02;
        if (paintA0V == null) {
            paintA0V = AbstractC36435HSq.A0V(7);
            AbstractC36435HSq.A1Q(paintA0V);
            c41722JmS.A02 = paintA0V;
        }
        C22901AtZ c22901AtZ = this.A06;
        C38294IFf c38294IFf = c41722JmS.A05;
        if (!C24750yX.areEqual(c22901AtZ, c38294IFf != null ? c38294IFf.A06 : null)) {
            if (c22901AtZ != null) {
                paintA0V.setShadowLayer(c22901AtZ.A02, c22901AtZ.A00, c22901AtZ.A01, c22901AtZ.A03);
            } else {
                paintA0V.clearShadowLayer();
            }
        }
        int i = this.A03;
        C38294IFf c38294IFf2 = c41722JmS.A05;
        if (c38294IFf2 == null || i != c38294IFf2.A03) {
            TRV.A01(i, paintA0V);
        }
        InterfaceC44122KrS interfaceC44122KrS = this.A07;
        C38294IFf c38294IFf3 = c41722JmS.A05;
        if (!C24750yX.areEqual(interfaceC44122KrS, c38294IFf3 != null ? c38294IFf3.A07 : null)) {
            if (interfaceC44122KrS instanceof IFo) {
                if (paintA0V.getShader() != null) {
                    paintA0V.setShader(null);
                }
                int color = paintA0V.getColor();
                int i2 = ((IFo) interfaceC44122KrS).A00;
                if (color != i2) {
                    paintA0V.setColor(i2);
                }
            } else {
                if (!(interfaceC44122KrS instanceof IFn)) {
                    throw C18N.A16();
                }
                paintA0V.setShader(((IFn) interfaceC44122KrS).A00.DFC());
            }
        }
        float f = this.A01;
        C38294IFf c38294IFf4 = c41722JmS.A05;
        if (c38294IFf4 != null) {
            float f2 = c38294IFf4.A01;
            if (Float.valueOf(f2) == null || f != f2) {
                if (paintA0V.getStrokeWidth() != f) {
                    paintA0V.setStrokeWidth(f);
                }
            }
        }
        float f3 = this.A02;
        C38294IFf c38294IFf5 = c41722JmS.A05;
        if (c38294IFf5 != null) {
            float f4 = c38294IFf5.A02;
            if (Float.valueOf(f4) == null || f3 != f4) {
                if (paintA0V.getStrokeMiter() != f3) {
                    paintA0V.setStrokeMiter(f3);
                }
            }
        }
        int i3 = this.A04;
        C38294IFf c38294IFf6 = c41722JmS.A05;
        if (c38294IFf6 == null || i3 != c38294IFf6.A04) {
            Paint.Cap cap = i3 == 0 ? Paint.Cap.BUTT : i3 == 1 ? Paint.Cap.ROUND : Paint.Cap.SQUARE;
            if (paintA0V.getStrokeCap() != cap) {
                paintA0V.setStrokeCap(cap);
            }
        }
        int i4 = this.A05;
        C38294IFf c38294IFf7 = c41722JmS.A05;
        if (c38294IFf7 == null || i4 != c38294IFf7.A05) {
            Paint.Join join = i4 == 0 ? Paint.Join.MITER : i4 == 1 ? Paint.Join.ROUND : Paint.Join.BEVEL;
            if (paintA0V.getStrokeJoin() != join) {
                paintA0V.setStrokeJoin(join);
            }
        }
        float[] fArr = this.A08;
        if (fArr != null) {
            C38294IFf c38294IFf8 = c41722JmS.A05;
            if (Arrays.equals(fArr, c38294IFf8 != null ? c38294IFf8.A08 : null)) {
                float f5 = this.A00;
                C38294IFf c38294IFf9 = c41722JmS.A05;
                if (c38294IFf9 != null) {
                    float f6 = c38294IFf9.A00;
                    if (Float.valueOf(f6) == null || f5 != f6) {
                        paintA0V.setPathEffect(new DashPathEffect(fArr, this.A00));
                    }
                }
            }
        } else if (paintA0V.getPathEffect() != null) {
            paintA0V.setPathEffect(null);
        }
        c41722JmS.A05 = this;
        InterfaceC44123KrT interfaceC44123KrT = this.A09;
        if (interfaceC44123KrT instanceof IFp) {
            canvas.drawPath(c41722JmS.A00((IFp) interfaceC44123KrT, null), paintA0V);
        } else {
            if (!(interfaceC44123KrT instanceof L6N)) {
                throw C18N.A16();
            }
            ((L6N) interfaceC44123KrT).APQ(canvas, paintA0V);
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.primitive.canvas.model.CanvasStroke");
                C38294IFf c38294IFf = (C38294IFf) obj;
                if (C24750yX.areEqual(this.A09, c38294IFf.A09) && C24750yX.areEqual(this.A07, c38294IFf.A07) && this.A03 == c38294IFf.A03 && C24750yX.areEqual(this.A06, c38294IFf.A06) && this.A01 == c38294IFf.A01 && this.A04 == c38294IFf.A04 && this.A05 == c38294IFf.A05 && this.A02 == c38294IFf.A02) {
                    float[] fArr = this.A08;
                    float[] fArr2 = c38294IFf.A08;
                    if (fArr != null) {
                        if (fArr2 != null && Arrays.equals(fArr, fArr2)) {
                        }
                    } else if (fArr2 != null) {
                        return false;
                    }
                    if (this.A00 == c38294IFf.A00) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (AnonymousClass002.A03(this.A07, C18N.A06(this.A09)) + this.A03) * 31;
        C22901AtZ c22901AtZ = this.A06;
        int iA01 = C18N.A01((((C18N.A01((iA03 + (c22901AtZ != null ? c22901AtZ.hashCode() : 0)) * 31, this.A01) + this.A04) * 31) + this.A05) * 31, this.A02);
        float[] fArr = this.A08;
        return AbstractC36435HSq.A0B((iA01 + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31, this.A00);
    }
}
