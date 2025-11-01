package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.View;

/* loaded from: classes8.dex */
public final class I01 extends C42019Jtv {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Handler A04;
    public C37298Hmk A05;
    public Runnable A06;
    public boolean A07;
    public boolean A08;

    @Override // p000X.C42019Jtv
    public void A07() {
        super.A07();
        if (this.A08) {
            this.A04.removeCallbacks(this.A06);
            this.A08 = false;
        }
    }

    @Override // p000X.C42019Jtv
    public void A08() {
        super.A08();
        if (this.A0Y) {
            return;
        }
        if (this.A08) {
            this.A04.removeCallbacks(this.A06);
        }
        if (this.A07) {
            Context context = this.A0F;
            C24750yX.A0C(context);
            if (C466423l.A00(context)) {
                Handler handler = this.A04;
                Runnable runnable = this.A06;
                int iA00 = this.A03;
                if (iA00 == 0) {
                    iA00 = AbstractC40401JCs.A00(C0RG.A00);
                }
                handler.postDelayed(runnable, iA00);
                return;
            }
        }
        if (this.A03 > 0) {
            Context context2 = this.A0F;
            C24750yX.A0C(context2);
            if (C466423l.A00(context2)) {
                return;
            }
            this.A04.postDelayed(this.A06, this.A03);
            this.A08 = true;
        }
    }

    @Override // p000X.C42019Jtv
    public void A0B(View view) {
        C24750yX.A0G(view, 0);
        if (!(view instanceof C37298Hmk)) {
            throw AnonymousClass001.A0L("Expecting View to be of type FDSTooltipView");
        }
        super.A0B(view);
        if (!this.A07) {
            Context context = this.A0F;
            C24750yX.A0C(context);
            if (C466423l.A00(context)) {
                K09.A01(view, this, 25);
            }
        }
        this.A0I.setClipToPadding(false);
        this.A0I.setClipChildren(false);
        this.A05 = (C37298Hmk) view;
    }
}
