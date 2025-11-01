package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.List;

/* loaded from: classes9.dex */
public final class LLW extends AbstractC12040Wu {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ LFR A01;

    public LLW(C0X0 c0x0, LFR lfr) {
        this.A01 = lfr;
        this.A00 = c0x0;
    }

    @Override // p000X.AbstractC12040Wu
    public void A05(View view, Fragment fragment, C0X0 c0x0) {
        C36809Hdd c36809Hdd;
        LFR lfr = this.A01;
        C0X0 c0x02 = this.A00;
        if (lfr.isAdded()) {
            List listA11 = AbstractC22353AkE.A11(c0x02);
            C24750yX.A0C(listA11);
            if (listA11.size() < 2 || !C24750yX.areEqual(listA11.get(listA11.size() - 2), lfr)) {
                return;
            }
            if (!(fragment instanceof LFR)) {
                LFR.A02(lfr);
                return;
            }
            View view2 = lfr.mView;
            if (!(view2 instanceof C36809Hdd) || (c36809Hdd = (C36809Hdd) view2) == null) {
                return;
            }
            c36809Hdd.A01();
        }
    }

    @Override // p000X.AbstractC12040Wu
    public void A0B(Fragment fragment, C0X0 c0x0) {
        if (fragment.equals(this.A01)) {
            c0x0.A1H(this);
        }
    }
}
