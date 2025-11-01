package p000X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Tah */
/* loaded from: classes11.dex */
public final class C58670Tah implements InterfaceC60154UBb {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public Paint A08;
    public boolean A09;
    public float A0A;
    public Matrix A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public final RenderNode A0F;
    public final C58320T9o A0G;
    public final C58667Tae A0H;

    public /* synthetic */ C58670Tah() {
        C58320T9o c58320T9o = new C58320T9o();
        C58667Tae c58667Tae = new C58667Tae();
        this.A0G = c58320T9o;
        this.A0H = c58667Tae;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.A0F = renderNode;
        this.A06 = 0L;
        renderNode.setClipToBounds(false);
        renderNode.setUseCompositingLayer(false, this.A08);
        renderNode.setHasOverlappingRendering(true);
        this.A00 = 1.0f;
        this.A04 = 3;
        this.A02 = 1.0f;
        this.A03 = 1.0f;
        long j = TVs.A01;
        this.A05 = j;
        this.A07 = j;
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
        boolean z3 = this.A09;
        if (z3) {
            z = true;
            if (this.A0E) {
                z = false;
                if (z3) {
                    z2 = this.A0E;
                }
            }
        }
        if (z != this.A0C) {
            this.A0C = z;
            this.A0F.setClipToBounds(z);
        }
        if (z2 != this.A0D) {
            this.A0D = z2;
            this.A0F.setClipToOutline(z2);
        }
    }

    @Override // p000X.InterfaceC60154UBb
    public Matrix ADB() {
        Matrix matrixA0T = this.A0B;
        if (matrixA0T == null) {
            matrixA0T = AbstractC36435HSq.A0T();
            this.A0B = matrixA0T;
        }
        this.A0F.getMatrix(matrixA0T);
        return matrixA0T;
    }

    @Override // p000X.InterfaceC60154UBb
    public void AOb() {
        this.A0F.discardDisplayList();
    }

    @Override // p000X.InterfaceC60154UBb
    public void APT(UB7 ub7) {
        AbstractC58481TIl.A00(ub7).drawRenderNode(this.A0F);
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
        return this.A0F.hasDisplayList();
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
        return this.A0A;
    }

    @Override // p000X.InterfaceC60154UBb
    public long BF4() {
        return this.A07;
    }

    @Override // p000X.InterfaceC60154UBb
    public void ClN(GraphicsLayer graphicsLayer, InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv, Function1 function1) {
        RenderNode renderNode = this.A0F;
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        try {
            C58649TaM c58649TaM = this.A0G.A00;
            Canvas canvas = c58649TaM.A00;
            c58649TaM.A00 = recordingCanvasBeginRecording;
            C58667Tae c58667Tae = this.A0H;
            UBM ubm = c58667Tae.A03;
            ubm.CyP(interfaceC60178UCi);
            C58666Tad c58666Tad = (C58666Tad) ubm;
            C58450TGl c58450TGl = c58666Tad.A02.A02;
            c58450TGl.A03 = enumC56738STv;
            c58666Tad.A00 = graphicsLayer;
            c58450TGl.A00 = this.A06;
            c58450TGl.A01 = c58649TaM;
            function1.invoke(c58667Tae);
            c58649TaM.A00 = canvas;
        } finally {
            renderNode.endRecording();
        }
    }

    @Override // p000X.InterfaceC60154UBb
    public void Cw7(float f) {
        this.A00 = f;
        this.A0F.setAlpha(f);
    }

    @Override // p000X.InterfaceC60154UBb
    public void CwA(long j) {
        this.A05 = j;
        this.A0F.setAmbientShadowColor(TSS.A01(j));
    }

    @Override // p000X.InterfaceC60154UBb
    public void Cwg(int i) {
        this.A04 = i;
        Paint paint = this.A08;
        if (paint == null) {
            paint = new Paint();
            this.A08 = paint;
        }
        paint.setBlendMode(THg.A00(i));
        boolean z = this.A04 != 3;
        RenderNode renderNode = this.A0F;
        if (z) {
            renderNode.setUseCompositingLayer(true, this.A08);
        } else {
            renderNode.setUseCompositingLayer(false, this.A08);
        }
        renderNode.setHasOverlappingRendering(true);
    }

    @Override // p000X.InterfaceC60154UBb
    public void Cwz(float f) {
        this.A01 = f;
        this.A0F.setCameraDistance(f);
    }

    @Override // p000X.InterfaceC60154UBb
    public void CxM(boolean z) {
        this.A09 = z;
        A00();
    }

    @Override // p000X.InterfaceC60154UBb
    public void D2L(Outline outline, long j) {
        this.A0F.setOutline(outline);
        this.A0E = AnonymousClass001.A1S(outline);
        A00();
    }

    @Override // p000X.InterfaceC60154UBb
    public void D2q(long j) {
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            this.A0F.resetPivot();
            return;
        }
        RenderNode renderNode = this.A0F;
        renderNode.setPivotX(AbstractC36440HSv.A00(j));
        renderNode.setPivotY(AbstractC56224RyX.A03(j));
    }

    @Override // p000X.InterfaceC60154UBb
    public void D3C(int i, int i2, long j) {
        this.A0F.setPosition(i, i2, AbstractC56224RyX.A0A(j) + i, ((int) (KeyPairVersion.UINT32MAX & j)) + i2);
        this.A06 = AbstractC57430Sn9.A00(j);
    }

    @Override // p000X.InterfaceC60154UBb
    public void D4H(float f) {
        this.A02 = f;
        this.A0F.setScaleX(f);
    }

    @Override // p000X.InterfaceC60154UBb
    public void D4I(float f) {
        this.A03 = f;
        this.A0F.setScaleY(f);
    }

    @Override // p000X.InterfaceC60154UBb
    public void D4Y(float f) {
        this.A0A = f;
        this.A0F.setElevation(f);
    }

    @Override // p000X.InterfaceC60154UBb
    public void D4r(long j) {
        this.A07 = j;
        this.A0F.setSpotShadowColor(TSS.A01(j));
    }
}
