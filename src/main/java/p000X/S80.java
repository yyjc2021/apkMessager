package p000X;

import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S80 extends S7C {
    public static final U9C A02;
    public S7F A00;
    public C56407S5b A01;

    static {
        C58656TaT c58656TaT = new C58656TaT();
        c58656TaT.A01.setColor(TSS.A01(TVs.A03));
        c58656TaT.A01.setStrokeWidth(1.0f);
        AbstractC36435HSq.A1Q(c58656TaT.A01);
        A02 = c58656TaT;
    }

    @Override // p000X.S7C, p000X.TUX
    public void A0W(GraphicsLayer graphicsLayer, float f, long j) {
        super.A0W(graphicsLayer, f, j);
        if (((AbstractC56446S6v) this).A05) {
            return;
        }
        this.A0K.A0Y.A06.A0a();
    }

    @Override // p000X.S7C, p000X.TUX
    public void A0X(Function1 function1, float f, long j) {
        super.A0X(function1, f, j);
        if (((AbstractC56446S6v) this).A05) {
            return;
        }
        this.A0K.A0Y.A06.A0a();
    }

    @Override // p000X.InterfaceC60139UAf
    public int Biw(int i) {
        C57125Seu c57125SeuA00 = C58734Tbl.A00(this.A0K);
        InterfaceC60140UAg interfaceC60140UAg = (InterfaceC60140UAg) c57125SeuA00.A00.getValue();
        C58734Tbl c58734Tbl = c57125SeuA00.A01;
        return interfaceC60140UAg.Bix(c58734Tbl.A0a.A09, c58734Tbl.A0Y.A06.A0Y(), i);
    }

    @Override // p000X.InterfaceC60139UAf
    public int Biz(int i) {
        C57125Seu c57125SeuA00 = C58734Tbl.A00(this.A0K);
        InterfaceC60140UAg interfaceC60140UAg = (InterfaceC60140UAg) c57125SeuA00.A00.getValue();
        C58734Tbl c58734Tbl = c57125SeuA00.A01;
        return interfaceC60140UAg.Bj0(c58734Tbl.A0a.A09, c58734Tbl.A0Y.A06.A0Y(), i);
    }

    @Override // p000X.UCI
    public TUX Bju(long j) {
        A0V(j);
        C58734Tbl c58734Tbl = this.A0K;
        C59779TxW c59779TxWA0E = c58734Tbl.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            ((C58734Tbl) objArr[i2]).A0Y.A06.A0D = C0RG.A0C;
        }
        A0r(c58734Tbl.A0B.Bjs(this, c58734Tbl.A0Y.A06.A0Y(), j));
        A0m();
        return this;
    }

    @Override // p000X.InterfaceC60139UAf
    public int BkH(int i) {
        C57125Seu c57125SeuA00 = C58734Tbl.A00(this.A0K);
        InterfaceC60140UAg interfaceC60140UAg = (InterfaceC60140UAg) c57125SeuA00.A00.getValue();
        C58734Tbl c58734Tbl = c57125SeuA00.A01;
        return interfaceC60140UAg.BkI(c58734Tbl.A0a.A09, c58734Tbl.A0Y.A06.A0Y(), i);
    }

    @Override // p000X.InterfaceC60139UAf
    public int BkK(int i) {
        C57125Seu c57125SeuA00 = C58734Tbl.A00(this.A0K);
        InterfaceC60140UAg interfaceC60140UAg = (InterfaceC60140UAg) c57125SeuA00.A00.getValue();
        C58734Tbl c58734Tbl = c57125SeuA00.A01;
        return interfaceC60140UAg.BkL(c58734Tbl.A0a.A09, c58734Tbl.A0Y.A06.A0Y(), i);
    }
}
