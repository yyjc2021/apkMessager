package p000X;

import android.content.res.Resources;
import android.view.View;

/* loaded from: classes9.dex */
public final class LMO extends AbstractC12390Yx {

    /* renamed from: $t */
    public final int f2718$t;
    public final Object A00;

    public LMO(Object obj, int i) {
        this.f2718$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC12390Yx, p000X.InterfaceC12370Yv
    public void CJ6(int i) throws Resources.NotFoundException {
        View view;
        CharSequence text;
        switch (this.f2718$t) {
            case 0:
                B68 b68 = (B68) this.A00;
                C23120AxW c23120AxW = b68.A04;
                if (c23120AxW == null) {
                    C24750yX.A0O("viewModel");
                    throw C0RU.createAndThrow();
                }
                c23120AxW.A00 = i;
                B68.A03(b68);
                return;
            case 1:
                LTX ltx = (LTX) this.A00;
                ltx.A00 = i;
                LTX.A03(ltx);
                MIE mie = (MIE) ltx.A07.A04().get(ltx.A00);
                view = ltx.mView;
                if (view != null) {
                    text = AbstractC93744aC.A05(ltx).getText(mie.mHeaderTextResId);
                    break;
                } else {
                    return;
                }
            case 2:
                LTY lty = (LTY) this.A00;
                lty.A00 = i;
                MIE mie2 = (MIE) lty.A07.A04().get(i);
                view = lty.mView;
                if (view != null) {
                    text = AbstractC93744aC.A05(lty).getString(mie2.mHeaderTextResId);
                    break;
                } else {
                    return;
                }
            default:
                C39021Iet.A01((C39021Iet) this.A00, i);
                return;
        }
        view.announceForAccessibility(text);
    }
}
