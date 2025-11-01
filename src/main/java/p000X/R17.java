package p000X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes10.dex */
public final class R17 implements InterfaceC56115RwF, InterfaceC55614Rlb, InterfaceC165237nb, C60C, InterfaceC165247nc {
    public Matrix A00;
    public Path A01;
    public C5MC A02;
    public AbstractC50930OhC A03;
    public AbstractC50930OhC A04;
    public C127665zt A05;
    public AbstractC50929OhB A06;
    public String A07;
    public boolean A08;
    public AnonymousClass605 A09;

    @Override // p000X.C60C
    public void A3c(ListIterator listIterator) {
        if (this.A09 != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        while (listIterator.hasPrevious()) {
            arrayListA0t.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayListA0t);
        this.A09 = new AnonymousClass605(this.A02, null, this.A06, "Repeater", arrayListA0t, this.A08);
    }

    @Override // p000X.InterfaceC163447kT
    public void A7t(C50936OhI c50936OhI, Object obj) {
        AbstractC50930OhC abstractC50930OhC;
        if (this.A05.A04(c50936OhI, obj)) {
            return;
        }
        if (obj == InterfaceC127285z9.A0N) {
            abstractC50930OhC = this.A03;
        } else if (obj != InterfaceC127285z9.A0O) {
            return;
        } else {
            abstractC50930OhC = this.A04;
        }
        abstractC50930OhC.A0C(c50936OhI);
    }

    @Override // p000X.InterfaceC165237nb
    public void APP(Canvas canvas, Matrix matrix, int i) {
        float fA01 = AbstractC50930OhC.A01(this.A03);
        float fA012 = AbstractC50930OhC.A01(this.A04);
        C127665zt c127665zt = this.A05;
        float fA013 = AbstractC50930OhC.A01(c127665zt.A06) / 100.0f;
        float fA014 = AbstractC50930OhC.A01(c127665zt.A01) / 100.0f;
        int i2 = (int) fA01;
        while (true) {
            i2--;
            if (i2 < 0) {
                return;
            }
            Matrix matrix2 = this.A00;
            matrix2.set(matrix);
            float f = i2;
            matrix2.preConcat(c127665zt.A01(f + fA012));
            PointF pointF = C5NB.A00;
            this.A09.APP(canvas, matrix2, (int) (i * (fA013 + ((f / fA01) * (fA014 - fA013)))));
        }
    }

    @Override // p000X.InterfaceC165237nb
    public void AcQ(Matrix matrix, RectF rectF, boolean z) {
        this.A09.AcQ(matrix, rectF, z);
    }

    @Override // p000X.InterfaceC56115RwF
    public Path B4p() {
        Path pathB4p = this.A09.B4p();
        Path path = this.A01;
        path.reset();
        float fA01 = AbstractC50930OhC.A01(this.A03);
        float fA012 = AbstractC50930OhC.A01(this.A04);
        int i = (int) fA01;
        while (true) {
            i--;
            if (i < 0) {
                return path;
            }
            Matrix matrix = this.A00;
            matrix.set(this.A05.A01(i + fA012));
            path.addPath(pathB4p, matrix);
        }
    }

    @Override // p000X.InterfaceC55614Rlb
    public void CdE() {
        this.A02.invalidateSelf();
    }

    @Override // p000X.InterfaceC163447kT
    public void CsI(C127275z8 c127275z8, C127275z8 c127275z82, List list, int i) {
        C5NB.A02(this, c127275z8, c127275z82, list, i);
        for (int i2 = 0; i2 < this.A09.A04.size(); i2++) {
            InterfaceC163437kS interfaceC163437kS = (InterfaceC163437kS) this.A09.A04.get(i2);
            if (interfaceC163437kS instanceof InterfaceC165247nc) {
                C5NB.A02((InterfaceC165247nc) interfaceC163437kS, c127275z8, c127275z82, list, i);
            }
        }
    }

    @Override // p000X.InterfaceC163437kS
    public void Cxo(List list, List list2) {
        this.A09.Cxo(list, list2);
    }

    @Override // p000X.InterfaceC163437kS
    public String getName() {
        return this.A07;
    }
}
