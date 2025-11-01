package p000X;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JmS */
/* loaded from: classes8.dex */
public final class C41722JmS {
    public Paint A00;
    public Paint A01;
    public Paint A02;
    public IFe A03;
    public BW9 A04;
    public C38294IFf A05;
    public final C0SS A06;
    public final C0KE A07;

    @NeverInline
    public C41722JmS(int i, int i2) {
        this.A07 = new C0KE(i);
        this.A06 = new C0SS(i2);
    }

    public final Path A00(IFp iFp, IFx iFx) {
        C24750yX.A0G(iFp, 0);
        C0SS c0ss = this.A06;
        Path path = (Path) c0ss.A03(C18N.A17(iFp, iFx));
        if (path != null) {
            return path;
        }
        Path pathA0W = AbstractC36435HSq.A0W();
        Path.FillType fillType = iFp.A00 == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
        if (pathA0W.getFillType() != fillType) {
            pathA0W.setFillType(fillType);
        }
        List list = iFp.A01;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC44325Kuk) list.get(i)).A9H(pathA0W, this);
        }
        c0ss.A05(C18N.A17(iFp, iFx), pathA0W);
        return pathA0W;
    }

    public final void A01(IFx iFx, Function1 function1) {
        C24750yX.A0G(iFx, 0);
        C0KE c0ke = this.A07;
        Matrix matrixA0T = (Matrix) c0ke.A3k();
        if (matrixA0T == null) {
            matrixA0T = AbstractC36435HSq.A0T();
        }
        iFx.A9G(matrixA0T);
        function1.invoke(matrixA0T);
        matrixA0T.reset();
        c0ke.Cmm(matrixA0T);
    }

    public C41722JmS() {
        this(5, 10);
    }
}
