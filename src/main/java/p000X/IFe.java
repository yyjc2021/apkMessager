package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes8.dex */
public final class IFe extends C0JW implements InterfaceC30089E8a {
    public final int A00;
    public final C22901AtZ A01;
    public final InterfaceC44122KrS A02;
    public final InterfaceC44123KrT A03;

    public IFe(C22901AtZ c22901AtZ, InterfaceC44122KrS interfaceC44122KrS, InterfaceC44123KrT interfaceC44123KrT, int i) {
        this.A03 = interfaceC44123KrT;
        this.A02 = interfaceC44122KrS;
        this.A00 = i;
        this.A01 = c22901AtZ;
    }

    @Override // p000X.InterfaceC30089E8a
    public void APS(Canvas canvas, C41722JmS c41722JmS) {
        C24750yX.A0G(c41722JmS, 1);
        Paint paintA0V = c41722JmS.A00;
        if (paintA0V == null) {
            paintA0V = AbstractC36435HSq.A0V(7);
            AbstractC36435HSq.A1R(paintA0V);
            c41722JmS.A00 = paintA0V;
        }
        C22901AtZ c22901AtZ = this.A01;
        IFe iFe = c41722JmS.A03;
        if (!C24750yX.areEqual(c22901AtZ, iFe != null ? iFe.A01 : null)) {
            if (c22901AtZ != null) {
                paintA0V.setShadowLayer(c22901AtZ.A02, c22901AtZ.A00, c22901AtZ.A01, c22901AtZ.A03);
            } else {
                paintA0V.clearShadowLayer();
            }
        }
        int i = this.A00;
        IFe iFe2 = c41722JmS.A03;
        if (iFe2 == null || i != iFe2.A00) {
            TRV.A01(i, paintA0V);
        }
        InterfaceC44122KrS interfaceC44122KrS = this.A02;
        IFe iFe3 = c41722JmS.A03;
        if (!C24750yX.areEqual(interfaceC44122KrS, iFe3 != null ? iFe3.A02 : null)) {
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
        c41722JmS.A03 = this;
        InterfaceC44123KrT interfaceC44123KrT = this.A03;
        if (interfaceC44123KrT instanceof IFp) {
            canvas.drawPath(c41722JmS.A00((IFp) interfaceC44123KrT, null), paintA0V);
            return;
        }
        if (!(interfaceC44123KrT instanceof L6N)) {
            throw C18N.A16();
        }
        if ((interfaceC44123KrT instanceof IFt) && ((IFt) interfaceC44123KrT).f2252$t == 1) {
            C28901Gt.A01(C1HA.A03, "CanvasFill", "A Line shape cannot be 'filled'. Ignoring.", null);
        } else {
            ((L6N) interfaceC44123KrT).APQ(canvas, paintA0V);
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IFe) {
                IFe iFe = (IFe) obj;
                if (!C24750yX.areEqual(this.A03, iFe.A03) || !C24750yX.areEqual(this.A02, iFe.A02) || this.A00 != iFe.A00 || !C24750yX.areEqual(this.A01, iFe.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A02, C18N.A06(this.A03)) + this.A00) * 31) + AnonymousClass001.A00(this.A01);
    }
}
