package p000X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.Choreographer;
import android.view.View;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.LinkedList;

/* renamed from: X.Hl8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37238Hl8 extends View {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public float A0A;
    public float A0B;
    public float A0C;
    public float A0D;
    public float A0E;
    public int A0F;
    public LinearGradient A0G;
    public Matrix A0H;
    public Matrix A0I;
    public Paint A0J;
    public Path A0K;
    public Path A0L;
    public RadialGradient A0M;
    public RadialGradient A0N;
    public ChoreographerFrameCallbackC42172Jyr A0O;
    public C41773JnJ A0P;
    public C41773JnJ A0Q;
    public Integer A0R;
    public LinkedList A0S;
    public boolean A0T;
    public float[] A0U;
    public float[] A0V;
    public float A0W;
    public float A0X;
    public int A0Y;
    public long A0Z;
    public static final int[] A0e = {Color.rgb(1, 126, 221), Color.rgb(95, 250, 193), Color.rgb(95, 250, 193), Color.rgb(8, 167, 242), Color.rgb(0, 95, 227), Color.rgb(236, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS, 217), Color.rgb(252, 145, 217), Color.rgb(228, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, 216), Color.rgb(68, 109, 223), Color.rgb(1, 85, 221)};
    public static final float[] A0b = {0.03f, 0.31f, 0.36f, 0.41f, 0.57f, 0.64f, 0.66f, 0.7f, 0.84f, 0.95f};
    public static final int[] A0d = {0, 0, Color.argb(100, 255, 255, 255), 0, Color.argb(100, 255, 255, 255)};
    public static final float[] A0a = {0.0f, 0.7f, 0.7f, 0.85f, 1.0f};
    public static final int[] A0f = {0, 0, Color.argb(65, 0, 97, 229), 0};
    public static final float[] A0c = {0.0f, 0.7f, 0.85f, 1.0f};

    public static final void A00(AbstractC37238Hl8 abstractC37238Hl8) {
        int[] iArr = A0e;
        float[] fArr = A0b;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        abstractC37238Hl8.A0G = new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, iArr, fArr, tileMode);
        abstractC37238Hl8.A0M = new RadialGradient(0.0f, 0.0f, 50.0f, A0d, A0a, tileMode);
        abstractC37238Hl8.A0N = new RadialGradient(0.0f, 0.0f, 50.0f, A0f, A0c, tileMode);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(AbstractC37238Hl8 abstractC37238Hl8, long j) {
        int i;
        Integer num;
        float f;
        float f2;
        int i2;
        float f3;
        int iRint;
        float f4;
        float f5;
        long j2 = abstractC37238Hl8.A0Z;
        if (j2 == 0) {
            abstractC37238Hl8.A0Z = j;
            j2 = j;
        }
        long j3 = j - j2;
        abstractC37238Hl8.A0Z = j;
        C41773JnJ c41773JnJ = abstractC37238Hl8.A0P;
        C41773JnJ c41773JnJ2 = abstractC37238Hl8.A0Q;
        c41773JnJ.A05 = AbstractC40481JGa.A00(c41773JnJ2.A05, c41773JnJ.A05, 0.01f, j3);
        c41773JnJ.A00 = AbstractC40481JGa.A00(c41773JnJ2.A00, c41773JnJ.A00, 0.01f, j3);
        c41773JnJ.A02 = AbstractC40481JGa.A00(c41773JnJ2.A02, c41773JnJ.A02, 0.1f, j3);
        c41773JnJ.A03 = AbstractC40481JGa.A00(c41773JnJ2.A03, c41773JnJ.A03, 0.01f, j3);
        c41773JnJ.A08 = AbstractC40481JGa.A00(c41773JnJ2.A08, c41773JnJ.A08, 0.1f, j3);
        c41773JnJ.A01 = AbstractC40481JGa.A00(c41773JnJ2.A01, c41773JnJ.A01, 0.1f, j3);
        c41773JnJ.A04 = AbstractC40481JGa.A00(c41773JnJ2.A04, c41773JnJ.A04, 0.04f, j3);
        float fA00 = AbstractC40481JGa.A00(c41773JnJ2.A06, c41773JnJ.A06, 0.01f, j3);
        c41773JnJ.A06 = fA00;
        float fA002 = AbstractC40481JGa.A00(c41773JnJ2.A07, c41773JnJ.A07, 0.1f, j3);
        c41773JnJ.A07 = fA002;
        float f6 = abstractC37238Hl8.A0B;
        if (f6 >= 12.0f) {
            abstractC37238Hl8.A0C = -1.0f;
        } else if (f6 <= 0.01f) {
            abstractC37238Hl8.A0C = 1.0f;
        }
        float f7 = j3;
        abstractC37238Hl8.A0B = AbstractC36437HSs.A01((((f6 + (abstractC37238Hl8.A0C * fA00)) * fA002) * f7) / 1.6666667E7f, 0.01f, 12.0f);
        abstractC37238Hl8.A03 = AbstractC40481JGa.A00(Math.min((abstractC37238Hl8.A04 * 0.18f) + 0.82f + abstractC37238Hl8.A0A, 1.0f), abstractC37238Hl8.A03, 0.002f, j3);
        abstractC37238Hl8.A00 = (abstractC37238Hl8.A03 * ((AbstractC36435HSq.A04(abstractC37238Hl8) / 2.0f) * 0.82f)) / 50.0f;
        float f8 = abstractC37238Hl8.A0D + (((c41773JnJ.A08 + abstractC37238Hl8.A0B) * f7) / 1.6666667E7f);
        abstractC37238Hl8.A0D = f8;
        abstractC37238Hl8.A01 += (c41773JnJ.A01 * f7) / 1.6666667E7f;
        float f9 = abstractC37238Hl8.A06;
        if (f9 < 75.0f) {
            if (f9 <= -75.0f) {
                abstractC37238Hl8.A07 = 1.0f;
            }
            i = abstractC37238Hl8.A0Y;
            if (i >= 2 && ((int) (f8 / 180.0f)) != ((int) (abstractC37238Hl8.A0X / 180.0f))) {
                i++;
                abstractC37238Hl8.A0Y = i;
            }
            abstractC37238Hl8.A0X = f8;
            if (i > 4) {
                abstractC37238Hl8.A0Y = 0;
                i = 0;
            }
            float f10 = c41773JnJ.A02;
            num = abstractC37238Hl8.A0R;
            if (num != C0RG.A0N) {
                float fPow = ((float) Math.pow((float) Math.sin((float) ((f9 * 3.141592653589793d) / 75.0d)), 2.0d)) + 0.5f;
                if (i >= 2) {
                    f10 *= fPow;
                    f2 = 50.0f;
                    i2 = 1;
                    abstractC37238Hl8.A06 = AbstractC40481JGa.A00(0.0f, f9, Math.max(f10, 1.0f), j3);
                } else {
                    f = abstractC37238Hl8.A07 * fPow;
                    abstractC37238Hl8.A06 = Math.max(Math.min(f9 + (((f * f10) * f7) / 1.6666667E7f), 75.0f), -75.0f);
                    f2 = 50.0f;
                    i2 = 1;
                }
            } else {
                if (num != C0RG.A0j && f10 != 0.0f) {
                    f = abstractC37238Hl8.A07;
                    abstractC37238Hl8.A06 = Math.max(Math.min(f9 + (((f * f10) * f7) / 1.6666667E7f), 75.0f), -75.0f);
                    f2 = 50.0f;
                    i2 = 1;
                }
                f2 = 50.0f;
                i2 = 1;
                abstractC37238Hl8.A06 = AbstractC40481JGa.A00(0.0f, f9, Math.max(f10, 1.0f), j3);
            }
            Path path = abstractC37238Hl8.A0L;
            path.reset();
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(0.0f, 0.0f, 35.0f, direction);
            Path path2 = abstractC37238Hl8.A0K;
            path2.reset();
            path2.addCircle(0.0f, 0.0f, f2, direction);
            float f11 = (abstractC37238Hl8.A04 * 0.25f * 0.4f) + (abstractC37238Hl8.A0E * 0.25f * 16.0f);
            float f12 = c41773JnJ.A04;
            float fMin = Math.min((f11 * f12) + 1.0f, 1.25f);
            float f13 = (f12 * 0.14999998f) + 1.0f;
            f3 = abstractC37238Hl8.A0W;
            if (f3 < 2.0f) {
                abstractC37238Hl8.A02 = -1.0f;
            } else if (f3 <= 0.0f) {
                abstractC37238Hl8.A02 = 1.0f;
            }
            abstractC37238Hl8.A0W = f3 + (abstractC37238Hl8.A02 * 0.01f);
            iRint = (int) Math.rint(r1);
            float[] fArr = abstractC37238Hl8.A0V;
            if (iRint == 0) {
                fArr[0] = f13;
                if (iRint != i2) {
                    fArr[i2] = f13;
                    fArr[2] = fMin;
                    float[] fArr2 = abstractC37238Hl8.A0U;
                    fArr2[0] = AbstractC40481JGa.A00(fArr[0], fArr2[0], 0.01f, j3);
                    fArr2[i2] = AbstractC40481JGa.A00(fArr[i2], fArr2[i2], 0.01f, j3);
                    fArr2[2] = AbstractC40481JGa.A00(fArr[2], fArr2[2], 0.01f, j3);
                    f4 = abstractC37238Hl8.A0A;
                    if (f4 <= abstractC37238Hl8.A08) {
                        f5 = f4 <= 0.001f ? 1.0f : -1.0f;
                        abstractC37238Hl8.A0A = f4 + (abstractC37238Hl8.A09 * abstractC37238Hl8.A0P.A03);
                    }
                    abstractC37238Hl8.A09 = f5;
                    abstractC37238Hl8.A0A = f4 + (abstractC37238Hl8.A09 * abstractC37238Hl8.A0P.A03);
                }
                fArr[i2] = fMin;
            } else {
                fArr[0] = fMin;
                fArr[i2] = f13;
            }
            fArr[2] = f13;
            float[] fArr22 = abstractC37238Hl8.A0U;
            fArr22[0] = AbstractC40481JGa.A00(fArr[0], fArr22[0], 0.01f, j3);
            fArr22[i2] = AbstractC40481JGa.A00(fArr[i2], fArr22[i2], 0.01f, j3);
            fArr22[2] = AbstractC40481JGa.A00(fArr[2], fArr22[2], 0.01f, j3);
            f4 = abstractC37238Hl8.A0A;
            if (f4 <= abstractC37238Hl8.A08) {
            }
            abstractC37238Hl8.A09 = f5;
            abstractC37238Hl8.A0A = f4 + (abstractC37238Hl8.A09 * abstractC37238Hl8.A0P.A03);
        }
        abstractC37238Hl8.A07 = -1.0f;
        abstractC37238Hl8.A0Y++;
        i = abstractC37238Hl8.A0Y;
        if (i >= 2) {
            i++;
            abstractC37238Hl8.A0Y = i;
        }
        abstractC37238Hl8.A0X = f8;
        if (i > 4) {
        }
        float f102 = c41773JnJ.A02;
        num = abstractC37238Hl8.A0R;
        if (num != C0RG.A0N) {
        }
        Path path3 = abstractC37238Hl8.A0L;
        path3.reset();
        Path.Direction direction2 = Path.Direction.CW;
        path3.addCircle(0.0f, 0.0f, 35.0f, direction2);
        Path path22 = abstractC37238Hl8.A0K;
        path22.reset();
        path22.addCircle(0.0f, 0.0f, f2, direction2);
        float f112 = (abstractC37238Hl8.A04 * 0.25f * 0.4f) + (abstractC37238Hl8.A0E * 0.25f * 16.0f);
        float f122 = c41773JnJ.A04;
        float fMin2 = Math.min((f112 * f122) + 1.0f, 1.25f);
        float f132 = (f122 * 0.14999998f) + 1.0f;
        f3 = abstractC37238Hl8.A0W;
        if (f3 < 2.0f) {
        }
        abstractC37238Hl8.A0W = f3 + (abstractC37238Hl8.A02 * 0.01f);
        iRint = (int) Math.rint(r1);
        float[] fArr3 = abstractC37238Hl8.A0V;
        if (iRint == 0) {
        }
        fArr3[2] = f132;
        float[] fArr222 = abstractC37238Hl8.A0U;
        fArr222[0] = AbstractC40481JGa.A00(fArr3[0], fArr222[0], 0.01f, j3);
        fArr222[i2] = AbstractC40481JGa.A00(fArr3[i2], fArr222[i2], 0.01f, j3);
        fArr222[2] = AbstractC40481JGa.A00(fArr3[2], fArr222[2], 0.01f, j3);
        f4 = abstractC37238Hl8.A0A;
        if (f4 <= abstractC37238Hl8.A08) {
        }
        abstractC37238Hl8.A09 = f5;
        abstractC37238Hl8.A0A = f4 + (abstractC37238Hl8.A09 * abstractC37238Hl8.A0P.A03);
    }

    public final void A02() {
        if (this.A0T) {
            Choreographer.getInstance().removeFrameCallback(this.A0O);
            this.A0T = false;
        }
    }

    public final void A03(Integer num) {
        C41773JnJ c41773JnJ;
        C24750yX.A0G(num, 0);
        if (this.A0R != num) {
            this.A0R = num;
            switch (num.intValue()) {
                case 2:
                    c41773JnJ = new C41773JnJ(1.0f, 0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0013f, 0.0f, 1.0f);
                    break;
                case 3:
                    c41773JnJ = new C41773JnJ(1.0f, 0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.25f);
                    break;
                case 4:
                    c41773JnJ = new C41773JnJ(1.0f, 0.3f, 2.0f, 0.0f, 0.0f, 3.0f, 0.001f, 1.0f, 1.0f);
                    break;
                case 5:
                    c41773JnJ = new C41773JnJ(1.0f, 0.0f, 4.0f, 0.3f, 1.0f, 0.0f, 0.001f, 0.0f, 1.0f);
                    break;
                default:
                    c41773JnJ = new C41773JnJ(0.5f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
                    break;
            }
            this.A0Q = c41773JnJ;
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1297412515);
        super.onDetachedFromWindow();
        A02();
        C0DX.A0C(-1665155838, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        C43378KeQ c43378KeQ = new C43378KeQ(canvas, this, AbstractC36435HSq.A04(this) / 2.0f, AbstractC36436HSr.A02(this), (this.A0P.A04 * 0.05f) + 1.0f);
        AbstractC36437HSs.A1C(canvas);
        c43378KeQ.invoke();
        canvas.restore();
        this.A0I.reset();
        this.A0H.reset();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1428374511);
        super.onSizeChanged(i, i2, i3, i4);
        A01(this, this.A0Z);
        A00(this);
        invalidate();
        C0DX.A0C(-1743219331, iA06);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        if (!isShown()) {
            A02();
        } else {
            if (this.A0T) {
                return;
            }
            Choreographer.getInstance().postFrameCallback(this.A0O);
            this.A0T = true;
        }
    }
}
