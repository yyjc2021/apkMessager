package p000X;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S3X extends View {
    public static final ViewOutlineProvider A0A = new HU7(0);
    public Outline A00;
    public View A01;
    public C58320T9o A02;
    public C58667Tae A03;
    public GraphicsLayer A04;
    public InterfaceC60178UCi A05;
    public EnumC56738STv A06;
    public Function1 A07;
    public boolean A08;
    public boolean A09;

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        C58649TaM c58649TaM = this.A02.A00;
        Canvas canvas2 = c58649TaM.A00;
        c58649TaM.A00 = canvas;
        C58667Tae c58667Tae = this.A03;
        InterfaceC60178UCi interfaceC60178UCi = this.A05;
        EnumC56738STv enumC56738STv = this.A06;
        long jA0Q = AbstractC56226RyZ.A0Q(AbstractC36435HSq.A04(this), AbstractC36435HSq.A05(this));
        GraphicsLayer graphicsLayer = this.A04;
        Function1 function1 = this.A07;
        UBM ubm = c58667Tae.A03;
        C58666Tad c58666Tad = (C58666Tad) ubm;
        C58450TGl c58450TGl = c58666Tad.A02.A02;
        InterfaceC60178UCi interfaceC60178UCi2 = c58450TGl.A02;
        EnumC56738STv enumC56738STv2 = c58450TGl.A03;
        UB7 ub7 = c58450TGl.A01;
        long j = c58450TGl.A00;
        GraphicsLayer graphicsLayer2 = c58666Tad.A00;
        ubm.CyP(interfaceC60178UCi);
        UBM.A00(c58649TaM, ubm, enumC56738STv, jA0Q);
        c58666Tad.A00 = graphicsLayer;
        c58649TaM.CtZ();
        try {
            function1.invoke(c58667Tae);
            c58649TaM.CsS();
            ubm.CyP(interfaceC60178UCi2);
            UBM.A00(ub7, ubm, enumC56738STv2, j);
            c58666Tad.A00 = graphicsLayer2;
            c58649TaM.A00 = canvas2;
            this.A09 = false;
        } catch (Throwable th) {
            c58649TaM.CsS();
            ubm.CyP(interfaceC60178UCi2);
            UBM.A00(ub7, ubm, enumC56738STv2, j);
            c58666Tad.A00 = graphicsLayer2;
            throw th;
        }
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.A08;
    }

    @Override // android.view.View
    public void invalidate() {
        if (this.A09) {
            return;
        }
        this.A09 = true;
        super.invalidate();
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
