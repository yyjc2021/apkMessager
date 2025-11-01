package p000X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import android.view.View;
import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Taj */
/* loaded from: classes11.dex */
public final class C58672Taj implements InterfaceC60154UBb {
    public static final AtomicBoolean A0K = new AtomicBoolean(true);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public Paint A09;
    public boolean A0A;
    public float A0B;
    public Matrix A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public final RenderNode A0H;
    public final C58320T9o A0I;
    public final C58667Tae A0J;

    public /* synthetic */ C58672Taj(View view) {
        C58320T9o c58320T9o = new C58320T9o();
        C58667Tae c58667Tae = new C58667Tae();
        this.A0I = c58320T9o;
        this.A0J = c58667Tae;
        RenderNode renderNodeCreate = RenderNode.create("Compose", view);
        this.A0H = renderNodeCreate;
        this.A07 = 0L;
        this.A06 = 0L;
        if (A0K.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            renderNodeCreate.setAmbientShadowColor(renderNodeCreate.getAmbientShadowColor());
            renderNodeCreate.setSpotShadowColor(renderNodeCreate.getSpotShadowColor());
            this.A0H.discardDisplayList();
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        renderNodeCreate.setClipToBounds(false);
        RenderNode renderNode = this.A0H;
        renderNode.setLayerType(0);
        renderNode.setLayerPaint(this.A09);
        renderNode.setHasOverlappingRendering(true);
        this.A04 = 3;
        this.A00 = 1.0f;
        this.A02 = 1.0f;
        this.A03 = 1.0f;
        long j = TVs.A01;
        this.A05 = j;
        this.A08 = j;
        this.A01 = 8.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x000a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x000d A[PHI: r1
      0x000d: PHI (r1v3 boolean) = (r1v0 boolean), (r1v4 boolean) binds: [B:26:0x000b, B:24:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0028 A[PHI: r1
      0x0028: PHI (r1v1 boolean) = (r1v0 boolean), (r1v3 boolean) binds: [B:26:0x000b, B:28:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00() {
        boolean z;
        boolean z2;
        boolean z3 = this.A0A;
        if (z3) {
            z = true;
            if (this.A0F) {
                z = false;
                if (z3) {
                    z2 = this.A0F;
                }
            }
        }
        if (z != this.A0D) {
            this.A0D = z;
            this.A0H.setClipToBounds(z);
        }
        if (z2 != this.A0E) {
            this.A0E = z2;
            this.A0H.setClipToOutline(z2);
        }
    }

    @Override // p000X.InterfaceC60154UBb
    public Matrix ADB() {
        Matrix matrixA0T = this.A0C;
        if (matrixA0T == null) {
            matrixA0T = AbstractC36435HSq.A0T();
            this.A0C = matrixA0T;
        }
        this.A0H.getMatrix(matrixA0T);
        return matrixA0T;
    }

    @Override // p000X.InterfaceC60154UBb
    public void AOb() {
        this.A0H.discardDisplayList();
    }

    @Override // p000X.InterfaceC60154UBb
    public void APT(UB7 ub7) {
        DisplayListCanvas displayListCanvasA00 = AbstractC58481TIl.A00(ub7);
        C24750yX.A0K(displayListCanvasA00, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        displayListCanvasA00.drawRenderNode(this.A0H);
    }

    @Override // p000X.InterfaceC60154UBb
    public float AYi() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60154UBb
    public long AYm() {
        return this.A05;
    }

    @Override // p000X.InterfaceC60154UBb
    public int Abj() {
        return this.A04;
    }

    @Override // p000X.InterfaceC60154UBb
    public float AdZ() {
        return this.A01;
    }

    @Override // p000X.InterfaceC60154UBb
    public boolean Ar0() {
        return this.A0H.isValid();
    }

    @Override // p000X.InterfaceC60154UBb
    public float BBm() {
        return this.A02;
    }

    @Override // p000X.InterfaceC60154UBb
    public float BBn() {
        return this.A03;
    }

    @Override // p000X.InterfaceC60154UBb
    public float BDU() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC60154UBb
    public long BF4() {
        return this.A08;
    }

    @Override // p000X.InterfaceC60154UBb
    public void ClN(GraphicsLayer graphicsLayer, InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv, Function1 function1) {
        RenderNode renderNode = this.A0H;
        long j = this.A07;
        long j2 = this.A06;
        Canvas canvasStart = renderNode.start(Math.max((int) (j >> 32), (int) (j2 >> 32)), Math.max((int) (j & KeyPairVersion.UINT32MAX), (int) (KeyPairVersion.UINT32MAX & j2)));
        try {
            C58649TaM c58649TaM = this.A0I.A00;
            Canvas canvas = c58649TaM.A00;
            c58649TaM.A00 = canvasStart;
            C58667Tae c58667Tae = this.A0J;
            long jA00 = AbstractC57430Sn9.A00(this.A07);
            UBM ubm = c58667Tae.A03;
            C58666Tad c58666Tad = (C58666Tad) ubm;
            C58450TGl c58450TGl = c58666Tad.A02.A02;
            InterfaceC60178UCi interfaceC60178UCi2 = c58450TGl.A02;
            EnumC56738STv enumC56738STv2 = c58450TGl.A03;
            UB7 ub7 = c58450TGl.A01;
            long j3 = c58450TGl.A00;
            GraphicsLayer graphicsLayer2 = c58666Tad.A00;
            ubm.CyP(interfaceC60178UCi);
            UBM.A00(c58649TaM, ubm, enumC56738STv, jA00);
            c58666Tad.A00 = graphicsLayer;
            c58649TaM.CtZ();
            try {
                function1.invoke(c58667Tae);
                c58649TaM.CsS();
                ubm.CyP(interfaceC60178UCi2);
                UBM.A00(ub7, ubm, enumC56738STv2, j3);
                c58666Tad.A00 = graphicsLayer2;
                c58649TaM.A00 = canvas;
            } catch (Throwable th) {
                c58649TaM.CsS();
                ubm.CyP(interfaceC60178UCi2);
                UBM.A00(ub7, ubm, enumC56738STv2, j3);
                c58666Tad.A00 = graphicsLayer2;
                throw th;
            }
        } finally {
            renderNode.end(canvasStart);
        }
    }

    @Override // p000X.InterfaceC60154UBb
    public void Cw7(float f) {
        this.A00 = f;
        this.A0H.setAlpha(f);
    }

    @Override // p000X.InterfaceC60154UBb
    public void CwA(long j) {
        this.A05 = j;
        this.A0H.setAmbientShadowColor(TSS.A01(j));
    }

    @Override // p000X.InterfaceC60154UBb
    public void Cwg(int i) {
        if (this.A04 != i) {
            this.A04 = i;
            Paint paint = this.A09;
            if (paint == null) {
                paint = new Paint();
                this.A09 = paint;
            }
            paint.setXfermode(new PorterDuffXfermode(THg.A01(i)));
            boolean z = this.A04 != 3;
            RenderNode renderNode = this.A0H;
            renderNode.setLayerType(z ? 2 : 0);
            renderNode.setLayerPaint(this.A09);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // p000X.InterfaceC60154UBb
    public void Cwz(float f) {
        this.A01 = f;
        this.A0H.setCameraDistance(-f);
    }

    @Override // p000X.InterfaceC60154UBb
    public void CxM(boolean z) {
        this.A0A = z;
        A00();
    }

    @Override // p000X.InterfaceC60154UBb
    public void D2L(Outline outline, long j) {
        this.A06 = j;
        this.A0H.setOutline(outline);
        this.A0F = AnonymousClass001.A1S(outline);
        A00();
    }

    @Override // p000X.InterfaceC60154UBb
    public void D2q(long j) {
        RenderNode renderNode;
        float fA04;
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            this.A0G = true;
            renderNode = this.A0H;
            renderNode.setPivotX(((int) (this.A07 >> 32)) / 2.0f);
            fA04 = ((int) (this.A07 & KeyPairVersion.UINT32MAX)) / 2.0f;
        } else {
            this.A0G = false;
            renderNode = this.A0H;
            renderNode.setPivotX(AbstractC36439HSu.A01(j));
            fA04 = AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX);
        }
        renderNode.setPivotY(fA04);
    }

    @Override // p000X.InterfaceC60154UBb
    public void D3C(int i, int i2, long j) {
        RenderNode renderNode = this.A0H;
        int iA0A = AbstractC56224RyX.A0A(j);
        int iA07 = AbstractC36437HSs.A07(j);
        renderNode.setLeftTopRightBottom(i, i2, iA0A + i, iA07 + i2);
        if (this.A07 != j) {
            if (this.A0G) {
                renderNode.setPivotX(iA0A / 2.0f);
                renderNode.setPivotY(iA07 / 2.0f);
            }
            this.A07 = j;
        }
    }

    @Override // p000X.InterfaceC60154UBb
    public void D4H(float f) {
        this.A02 = f;
        this.A0H.setScaleX(f);
    }

    @Override // p000X.InterfaceC60154UBb
    public void D4I(float f) {
        this.A03 = f;
        this.A0H.setScaleY(f);
    }

    @Override // p000X.InterfaceC60154UBb
    public void D4Y(float f) {
        this.A0B = f;
        this.A0H.setElevation(f);
    }

    @Override // p000X.InterfaceC60154UBb
    public void D4r(long j) {
        this.A08 = j;
        this.A0H.setSpotShadowColor(TSS.A01(j));
    }
}
