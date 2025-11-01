package p000X;

import com.google.android.gms.common.api.internal.BasePendingResult;

/* loaded from: classes9.dex */
public abstract class MYS {
    public void A04(OVG ovg) {
        BasePendingResult basePendingResult = (BasePendingResult) this;
        synchronized (basePendingResult.A07) {
            if (BasePendingResult.A03(basePendingResult)) {
                ovg.BwQ(basePendingResult.A02);
            } else {
                basePendingResult.A09.add(ovg);
            }
        }
    }

    public void A05(OVH ovh) {
        BasePendingResult basePendingResult = (BasePendingResult) this;
        synchronized (basePendingResult.A07) {
            C1ZW.A09(!basePendingResult.A0C, "Result has already been consumed.");
            if (!basePendingResult.A03) {
                if (BasePendingResult.A03(basePendingResult)) {
                    C18N.A1C(basePendingResult.A06, AbstractC36435HSq.A0e(ovh, BasePendingResult.A00(basePendingResult)), 1);
                } else {
                    basePendingResult.A01 = ovh;
                }
            }
        }
    }
}
