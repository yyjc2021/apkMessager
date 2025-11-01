package p000X;

import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S81 extends S7C {
    public static final U9C A03;
    public C58686Tay A00;
    public UCY A01;
    public S7F A02;

    static {
        C58656TaT c58656TaT = new C58656TaT();
        c58656TaT.A01.setColor(TSS.A01(TVs.A02));
        c58656TaT.A01.setStrokeWidth(1.0f);
        AbstractC36435HSq.A1Q(c58656TaT.A01);
        A03 = c58656TaT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public S81(UCY ucy, C58734Tbl c58734Tbl) {
        super(c58734Tbl);
        this.A01 = ucy;
        C58686Tay c58686Tay = null;
        this.A02 = c58734Tbl.A0D != null ? new S7E(this) : null;
        if ((((AbstractC58722TbZ) ucy).A03.A01 & 512) != 0) {
            c58686Tay = new C58686Tay();
            c58686Tay.A00 = this;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A00 = c58686Tay;
    }

    private final void A06() {
        if (((AbstractC56446S6v) this).A05) {
            return;
        }
        A0n();
        if (this.A00 != null) {
            C24750yX.A0F(this.A02);
            throw AnonymousClass001.A0R("isPlacementApproachInProgress");
        }
        A0b().ChG();
        C24750yX.A0F(((S7C) this).A07);
    }

    @Override // p000X.S7C, p000X.TUX
    public void A0W(GraphicsLayer graphicsLayer, float f, long j) {
        super.A0W(graphicsLayer, f, j);
        A06();
    }

    @Override // p000X.S7C, p000X.TUX
    public void A0X(Function1 function1, float f, long j) {
        super.A0X(function1, f, j);
        A06();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0x(UCY ucy) {
        C58686Tay c58686Tay;
        if (!ucy.equals(this.A01)) {
            if ((((AbstractC58722TbZ) ucy).A03.A01 & 512) != 0) {
                c58686Tay = this.A00;
                if (c58686Tay == null) {
                    c58686Tay = new C58686Tay();
                    c58686Tay.A00 = this;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            } else {
                c58686Tay = null;
            }
            this.A00 = c58686Tay;
        }
        this.A01 = ucy;
    }

    @Override // p000X.InterfaceC60139UAf
    public int Biw(int i) {
        if (this.A00 != null) {
            C24750yX.A0F(((S7C) this).A07);
            throw AnonymousClass001.A0R("maxApproachIntrinsicHeight");
        }
        UCY ucy = this.A01;
        S7C s7c = ((S7C) this).A07;
        C24750yX.A0F(s7c);
        return ucy.Biy(s7c, this, i);
    }

    @Override // p000X.InterfaceC60139UAf
    public int Biz(int i) {
        if (this.A00 != null) {
            C24750yX.A0F(((S7C) this).A07);
            throw AnonymousClass001.A0R("maxApproachIntrinsicWidth");
        }
        UCY ucy = this.A01;
        S7C s7c = ((S7C) this).A07;
        C24750yX.A0F(s7c);
        return ucy.Bj1(s7c, this, i);
    }

    @Override // p000X.UCI
    public TUX Bju(long j) {
        A0V(j);
        C58686Tay c58686Tay = this.A00;
        if (c58686Tay != null) {
            S7F s7f = c58686Tay.A00.A02;
            C24750yX.A0F(s7f);
            s7f.A0b();
            throw AnonymousClass001.A0R("isMeasurementApproachInProgress-ozmzZPI");
        }
        UCY ucy = this.A01;
        S7C s7c = ((S7C) this).A07;
        C24750yX.A0F(s7c);
        A0r(ucy.Bjt(s7c, this, j));
        A0m();
        return this;
    }

    @Override // p000X.InterfaceC60139UAf
    public int BkH(int i) {
        if (this.A00 != null) {
            C24750yX.A0F(((S7C) this).A07);
            throw AnonymousClass001.A0R("minApproachIntrinsicHeight");
        }
        UCY ucy = this.A01;
        S7C s7c = ((S7C) this).A07;
        C24750yX.A0F(s7c);
        return ucy.BkJ(s7c, this, i);
    }

    @Override // p000X.InterfaceC60139UAf
    public int BkK(int i) {
        if (this.A00 != null) {
            C24750yX.A0F(((S7C) this).A07);
            throw AnonymousClass001.A0R("minApproachIntrinsicWidth");
        }
        UCY ucy = this.A01;
        S7C s7c = ((S7C) this).A07;
        C24750yX.A0F(s7c);
        return ucy.BkM(s7c, this, i);
    }
}
