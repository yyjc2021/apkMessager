package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class EI2 extends AbstractC12390Yx {
    public boolean A00 = false;
    public final /* synthetic */ MontageViewerFragment A01;

    @NeverInline
    public EI2(MontageViewerFragment montageViewerFragment) {
        this.A01 = montageViewerFragment;
    }

    @Override // p000X.AbstractC12390Yx, p000X.InterfaceC12370Yv
    public void CJ4(int i) {
        AbstractC39246IkN abstractC39246IkN;
        int i2;
        EWA ewa;
        SingleMontageAd singleMontageAd;
        this.A00 = AbstractC93754aD.A1R(i);
        MontageViewerFragment montageViewerFragment = this.A01;
        montageViewerFragment.A00 = montageViewerFragment.A01;
        montageViewerFragment.A01 = i;
        Fragment fragmentA09 = MontageViewerFragment.A09(montageViewerFragment);
        if (fragmentA09 != null) {
            if (fragmentA09 instanceof EGJ) {
                EGJ.A0n((EGJ) fragmentA09);
            } else if (fragmentA09 instanceof EWA) {
                EWA ewa2 = (EWA) fragmentA09;
                C34107G5o c34107G5o = ewa2.A0H;
                if (c34107G5o != null) {
                    MontageViewerFragment montageViewerFragment2 = ewa2.A0K;
                    C24750yX.A0F(montageViewerFragment2);
                    c34107G5o.A0A = montageViewerFragment2.A1T();
                    C34107G5o.A00(c34107G5o);
                }
            } else if (fragmentA09 instanceof EW9) {
                EW9 ew9 = (EW9) fragmentA09;
                if (ew9.A08 == null) {
                    ew9.A1X();
                }
                MontageViewerFragment montageViewerFragment3 = ew9.A08;
                if (montageViewerFragment3 != null) {
                    if (montageViewerFragment3.A1T()) {
                        ew9.A1X();
                    } else {
                        ew9.A1Y(EW9.A02(ew9));
                    }
                }
            } else if ((fragmentA09 instanceof F1Y) || (fragmentA09 instanceof C25693C4o) || (fragmentA09 instanceof C25692C4n) || (fragmentA09 instanceof C25691C4m)) {
                EW8 ew8 = (EW8) fragmentA09;
                MontageViewerFragment montageViewerFragment4 = ew8.A02;
                if (montageViewerFragment4 == null || !montageViewerFragment4.A1T()) {
                    AbstractC22359AkK.A1O(ew8);
                } else {
                    ew8.A1e();
                }
            } else if (fragmentA09 instanceof EW7) {
                EW7 ew7 = (EW7) fragmentA09;
                if (ew7.A01 == null) {
                    ew7.A1Y();
                }
                MontageViewerFragment montageViewerFragment5 = ew7.A01;
                if (montageViewerFragment5 != null) {
                    if (montageViewerFragment5.A1T()) {
                        ew7.A1Y();
                    } else {
                        ew7.A1Z(EW7.A01(ew7));
                    }
                }
            }
        }
        if (i != 0) {
            abstractC39246IkN = montageViewerFragment.A0O;
            i2 = -16777216;
        } else {
            Iterator<E> it = ImmutableList.copyOf((Collection) montageViewerFragment.A1e).iterator();
            while (it.hasNext()) {
                MontageViewerFragment.A0b(montageViewerFragment, C0RG.A02, ECI.A07(it));
            }
            abstractC39246IkN = montageViewerFragment.A0O;
            i2 = 0;
        }
        AbstractC165617oR.A11(abstractC39246IkN, i2);
        if (montageViewerFragment.A0I == null || i != 0) {
            return;
        }
        int iA05 = ECF.A05(montageViewerFragment);
        for (int i3 = iA05 - 1; i3 <= iA05 + 1; i3 += 2) {
            Fragment fragment = (Fragment) AbstractC07690Bw.A00(((EH8) montageViewerFragment.A0I).A00, i3);
            if ((fragment instanceof EWA) && (singleMontageAd = (ewa = (EWA) fragment).A0J) != null) {
                C0M4 c0m4 = ewa.A06;
                if (c0m4 == null) {
                    C24750yX.A0O("montageAdsImpressionManager");
                    throw C0RU.createAndThrow();
                }
                ((GD4) c0m4.get()).A02(singleMontageAd);
            }
        }
    }

    @Override // p000X.AbstractC12390Yx, p000X.InterfaceC12370Yv
    public void CJ5(int i, float f, int i2) {
        EWA ewa;
        SingleMontageAd singleMontageAd;
        MontageViewerFragment montageViewerFragment;
        C30294EGz c30294EGz;
        MontageBucket montageBucket;
        if (i == 0 && this.A00 && (c30294EGz = (montageViewerFragment = this.A01).A0E) != null && (montageBucket = c30294EGz.A03) != null && montageBucket.A02 != null && montageViewerFragment.A06 != null && C18N.A1X(C1CO.A03(), 72343673219786879L)) {
            UserKey userKey = montageViewerFragment.A0E.A03.A02;
            montageViewerFragment.mShowsDialog = false;
            MontageViewerFragment.A0g(montageViewerFragment, false);
            MontageViewerFragment.A0Z(montageViewerFragment, userKey);
        }
        MontageViewerFragment montageViewerFragment2 = this.A01;
        if (montageViewerFragment2.A0I != null) {
            for (int i3 = i; i3 <= i + 1; i3++) {
                Fragment fragment = (Fragment) AbstractC07690Bw.A00(((EH8) montageViewerFragment2.A0I).A00, i3);
                if ((fragment instanceof EWA) && (singleMontageAd = (ewa = (EWA) fragment).A0J) != null && f > 0.0f) {
                    C0M4 c0m4 = ewa.A06;
                    if (c0m4 == null) {
                        C24750yX.A0O("montageAdsImpressionManager");
                        throw C0RU.createAndThrow();
                    }
                    ((GD4) c0m4.get()).A01(singleMontageAd);
                }
            }
        }
    }

    @Override // p000X.AbstractC12390Yx, p000X.InterfaceC12370Yv
    public void CJ6(int i) {
        MontageViewerFragment.A0T(this.A01);
    }
}
