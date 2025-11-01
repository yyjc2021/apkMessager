package p000X;

import android.view.Window;
import android.widget.FrameLayout;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.omnipicker.OmnipickerActivity;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.orca.R;
import com.facebook.orca.threadview.ThreadViewActivity;
import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public final class ENB extends C7BL {

    /* renamed from: $t */
    public final int f1696$t;
    public final Object A00;

    public ENB(Object obj, int i) {
        this.f1696$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C7BL
    public void A00() {
        switch (this.f1696$t) {
            case 0:
                C56333S1c c56333S1c = ((F03) this.A00).A00;
                C0CO.A02(c56333S1c);
                c56333S1c.A00();
                break;
            case 1:
                F02 f02 = (F02) this.A00;
                ThreadViewSurfaceOptions threadViewSurfaceOptions = F02.A0G;
                C33721FuV c33721FuV = f02.A09;
                if (c33721FuV != null) {
                    c33721FuV.A00.A17(null);
                    break;
                }
                break;
            case 2:
                ((G8J) this.A00).A00();
                break;
            default:
                ((ThreadViewActivity) this.A00).onBackPressed();
                break;
        }
    }

    @Override // p000X.C7BL
    public void A01() {
        switch (this.f1696$t) {
            case 0:
                C56333S1c c56333S1c = ((F03) this.A00).A00;
                C0CO.A02(c56333S1c);
                c56333S1c.A00();
                break;
            case 1:
                F02 f02 = (F02) this.A00;
                ThreadViewSurfaceOptions threadViewSurfaceOptions = F02.A0G;
                C33721FuV c33721FuV = f02.A09;
                if (c33721FuV != null) {
                    ThreadKey threadKey = f02.A0A;
                    Preconditions.checkNotNull(threadKey);
                    c33721FuV.A00.A1V(threadKey, "leave_conversation");
                    break;
                }
                break;
            case 2:
                ((G8J) this.A00).A00();
                break;
            default:
                ((ThreadViewActivity) this.A00).onBackPressed();
                break;
        }
    }

    @Override // p000X.C7BL
    public void A02(int i, int i2) {
        ThreadViewActivity threadViewActivity;
        Window window;
        if (3 - this.f1696$t != 0 || (window = (threadViewActivity = (ThreadViewActivity) this.A00).getWindow()) == null) {
            return;
        }
        if (threadViewActivity.A00 == C02P.A0X) {
            C43411vV.A02(window, i);
            return;
        }
        C272118f.A01(68296);
        if (C43331vN.A00(threadViewActivity.A2g())) {
            ((C43341vO) C28231Dh.A01(threadViewActivity, 67513)).A02(window, threadViewActivity.A2g(), i, i2);
        } else {
            AbstractC272018e.A05(49152);
            C93774aF.A01(window, i, i2);
        }
    }

    @Override // p000X.C7BL
    public void A03(ThreadKey threadKey) {
        switch (this.f1696$t) {
            case 1:
                F02 f02 = (F02) this.A00;
                ThreadViewSurfaceOptions threadViewSurfaceOptions = F02.A0G;
                C33721FuV c33721FuV = f02.A09;
                if (c33721FuV != null) {
                    ThreadKey threadKey2 = f02.A0A;
                    Preconditions.checkNotNull(threadKey2);
                    C56319S0n c56319S0n = c33721FuV.A00;
                    int i = C56319S0n.A1m;
                    C56320S0o c56320S0o = c56319S0n.A19;
                    if (c56320S0o.A04.containsKey(threadKey2.toString())) {
                        c56320S0o.A08(threadKey2, threadKey);
                        c56319S0n.A1A.A08(threadKey2, threadKey);
                        break;
                    }
                }
                break;
            case 3:
                ((ThreadViewActivity) this.A00).A01 = threadKey;
                break;
        }
    }

    @Override // p000X.C7BL
    public void A04(EnumC28021Bz enumC28021Bz) {
        switch (this.f1696$t) {
            case 2:
                C24750yX.A0G(enumC28021Bz, 0);
                OmnipickerActivity omnipickerActivity = ((G8J) this.A00).A00;
                if (omnipickerActivity.A06 != null && !enumC28021Bz.equals(EnumC28021Bz.A1p) && !enumC28021Bz.equals(EnumC28021Bz.A06)) {
                    OmnipickerActivity.A1B(omnipickerActivity);
                    break;
                }
                break;
            case 3:
                ((ThreadViewActivity) this.A00).A02 = enumC28021Bz;
                break;
        }
    }

    @Override // p000X.C7BL
    public void A05(boolean z) {
        if (1 - this.f1696$t == 0) {
            F02 f02 = (F02) this.A00;
            if (z) {
                F02.A00(f02);
            } else {
                F02.A01(f02);
            }
        }
    }

    @Override // p000X.C7BL
    public void A06(boolean z) {
        if (1 - this.f1696$t == 0) {
            F02 f02 = (F02) this.A00;
            int iA02 = z ? C0DE.A02(f02.getContext(), R.attr._name_removed__res_0x7f040014, 0) : 0;
            ThreadViewSurfaceOptions threadViewSurfaceOptions = F02.A0G;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, iA02, 0, 0);
            f02.A00.setLayoutParams(layoutParams);
        }
    }
}
