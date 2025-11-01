package p000X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tai */
/* loaded from: classes11.dex */
public final class C58671Tai implements InterfaceC60154UBb {
    public static final Canvas A0J = new C56350S2f();
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public Paint A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public float A0B;
    public int A0C;
    public int A0D;
    public final Resources A0E;
    public final Rect A0F;
    public final C58320T9o A0G;
    public final S3X A0H;
    public final C56361S3f A0I;

    public /* synthetic */ C58671Tai(C56361S3f c56361S3f) {
        C58320T9o c58320T9o = new C58320T9o();
        C58667Tae c58667Tae = new C58667Tae();
        this.A0I = c56361S3f;
        this.A0G = c58320T9o;
        ViewOutlineProvider viewOutlineProvider = S3X.A0A;
        S3X s3x = new S3X(c56361S3f.getContext());
        s3x.A01 = c56361S3f;
        s3x.A02 = c58320T9o;
        s3x.A03 = c58667Tae;
        s3x.setOutlineProvider(S3X.A0A);
        s3x.A08 = true;
        s3x.A05 = AbstractC57762Suk.A00;
        s3x.A06 = EnumC56738STv.A02;
        s3x.A07 = TKO.A00;
        s3x.setWillNotDraw(false);
        s3x.setClipBounds(null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0H = s3x;
        this.A0E = c56361S3f.getResources();
        this.A0F = AbstractC36435HSq.A0Y();
        c56361S3f.addView(s3x);
        s3x.setClipBounds(null);
        this.A05 = 0L;
        View.generateViewId();
        this.A03 = 3;
        this.A00 = 1.0f;
        this.A01 = 1.0f;
        this.A02 = 1.0f;
        long j = TVs.A01;
        this.A04 = j;
        this.A06 = j;
    }

    @Override // p000X.InterfaceC60154UBb
    public Matrix ADB() {
        return this.A0H.getMatrix();
    }

    @Override // p000X.InterfaceC60154UBb
    public void AOb() {
        this.A0I.removeViewInLayout(this.A0H);
    }

    @Override // p000X.InterfaceC60154UBb
    public void APT(UB7 ub7) {
        Rect rect;
        if (this.A08) {
            S3X s3x = this.A0H;
            if ((this.A09 || s3x.getClipToOutline()) && !this.A0A) {
                rect = this.A0F;
                rect.left = 0;
                rect.top = 0;
                rect.right = s3x.getWidth();
                rect.bottom = s3x.getHeight();
            } else {
                rect = null;
            }
            s3x.setClipBounds(rect);
        }
        if (AbstractC58481TIl.A00(ub7).isHardwareAccelerated()) {
            C56361S3f c56361S3f = this.A0I;
            S3X s3x2 = this.A0H;
            c56361S3f.A00(s3x2, ub7, s3x2.getDrawingTime());
        }
    }

    @Override // p000X.InterfaceC60154UBb
    public float AYi() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60154UBb
    public long AYm() {
        return this.A04;
    }

    @Override // p000X.InterfaceC60154UBb
    public int Abj() {
        return this.A03;
    }

    @Override // p000X.InterfaceC60154UBb
    public float AdZ() {
        return this.A0H.getCameraDistance() / this.A0E.getDisplayMetrics().densityDpi;
    }

    @Override // p000X.InterfaceC60154UBb
    public /* synthetic */ boolean Ar0() {
        return true;
    }

    @Override // p000X.InterfaceC60154UBb
    public float BBm() {
        return this.A01;
    }

    @Override // p000X.InterfaceC60154UBb
    public float BBn() {
        return this.A02;
    }

    @Override // p000X.InterfaceC60154UBb
    public float BDU() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC60154UBb
    public long BF4() {
        return this.A06;
    }

    @Override // p000X.InterfaceC60154UBb
    public void ClN(GraphicsLayer graphicsLayer, InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv, Function1 function1) {
        S3X s3x = this.A0H;
        if (s3x.getParent() == null) {
            this.A0I.addView(s3x);
        }
        s3x.A05 = interfaceC60178UCi;
        s3x.A06 = enumC56738STv;
        s3x.A07 = function1;
        s3x.A04 = graphicsLayer;
        if (s3x.isAttachedToWindow()) {
            s3x.setVisibility(4);
            s3x.setVisibility(0);
            try {
                C58320T9o c58320T9o = this.A0G;
                Canvas canvas = A0J;
                C58649TaM c58649TaM = c58320T9o.A00;
                Canvas canvas2 = c58649TaM.A00;
                c58649TaM.A00 = canvas;
                this.A0I.A00(s3x, c58649TaM, s3x.getDrawingTime());
                c58649TaM.A00 = canvas2;
            } catch (ClassCastException unused) {
            }
        }
    }

    @Override // p000X.InterfaceC60154UBb
    public void Cw7(float f) {
        this.A00 = f;
        this.A0H.setAlpha(f);
    }

    @Override // p000X.InterfaceC60154UBb
    public void CwA(long j) {
        this.A04 = j;
        this.A0H.setOutlineAmbientShadowColor(TSS.A01(j));
    }

    @Override // p000X.InterfaceC60154UBb
    public void Cwg(int i) {
        this.A03 = i;
        Paint paint = this.A07;
        if (paint == null) {
            paint = new Paint();
            this.A07 = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(THg.A01(i)));
        boolean z = this.A03 != 3;
        S3X s3x = this.A0H;
        s3x.setLayerType(z ? 2 : 0, this.A07);
        if (!s3x.A08) {
            s3x.A08 = true;
            s3x.invalidate();
        }
    }

    @Override // p000X.InterfaceC60154UBb
    public void Cwz(float f) {
        this.A0H.setCameraDistance(f * this.A0E.getDisplayMetrics().densityDpi);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0009  */
    @Override // p000X.InterfaceC60154UBb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CxM(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            z2 = this.A0A ? false : true;
        }
        this.A09 = z2;
        this.A08 = true;
        S3X s3x = this.A0H;
        if (z && this.A0A) {
            z3 = true;
        }
        s3x.setClipToOutline(z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0012  */
    @Override // p000X.InterfaceC60154UBb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D2L(Outline outline, long j) {
        boolean z;
        S3X s3x = this.A0H;
        s3x.A00 = outline;
        s3x.invalidateOutline();
        if (!this.A09) {
            z = s3x.getClipToOutline();
        }
        boolean z2 = false;
        if (z) {
            if (outline != null) {
                s3x.setClipToOutline(true);
                if (this.A09) {
                    this.A09 = false;
                    this.A08 = true;
                }
                z2 = true;
            }
        } else if (outline != null) {
            z2 = true;
        }
        this.A0A = z2;
    }

    @Override // p000X.InterfaceC60154UBb
    public void D2q(long j) {
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            this.A0H.resetPivot();
            return;
        }
        S3X s3x = this.A0H;
        s3x.setPivotX(AbstractC36439HSu.A01(j));
        s3x.setPivotY(AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX));
    }

    @Override // p000X.InterfaceC60154UBb
    public void D3C(int i, int i2, long j) {
        if (this.A05 == j) {
            int i3 = this.A0C;
            if (i3 != i) {
                this.A0H.offsetLeftAndRight(i - i3);
            }
            int i4 = this.A0D;
            if (i4 != i2) {
                this.A0H.offsetTopAndBottom(i2 - i4);
            }
        } else {
            if (this.A09 || this.A0H.getClipToOutline()) {
                this.A08 = true;
            }
            this.A0H.layout(i, i2, AbstractC56224RyX.A0A(j) + i, AbstractC36437HSs.A07(j) + i2);
            this.A05 = j;
        }
        this.A0C = i;
        this.A0D = i2;
    }

    @Override // p000X.InterfaceC60154UBb
    public void D4H(float f) {
        this.A01 = f;
        this.A0H.setScaleX(f);
    }

    @Override // p000X.InterfaceC60154UBb
    public void D4I(float f) {
        this.A02 = f;
        this.A0H.setScaleY(f);
    }

    @Override // p000X.InterfaceC60154UBb
    public void D4Y(float f) {
        this.A0B = f;
        this.A0H.setElevation(f);
    }

    @Override // p000X.InterfaceC60154UBb
    public void D4r(long j) {
        this.A06 = j;
        this.A0H.setOutlineSpotShadowColor(TSS.A01(j));
    }
}
