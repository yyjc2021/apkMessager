package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.OmnipickerActivity;
import com.facebook.orca.R;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class G8J {
    public final /* synthetic */ OmnipickerActivity A00;

    public G8J(OmnipickerActivity omnipickerActivity) {
        this.A00 = omnipickerActivity;
    }

    public void A00() {
        ThreadKey threadKeyBIw;
        ThreadSummary threadSummaryA0p;
        ImmutableList immutableListA00;
        OmnipickerActivity omnipickerActivity = this.A00;
        C30607EVz c30607EVz = omnipickerActivity.A06;
        if (c30607EVz != null) {
            C0X0 c0x0BH4 = omnipickerActivity.BH4();
            if (C0A8.A01(c0x0BH4)) {
                C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
                c0a7A0F.A0L(c30607EVz);
                HRH hrh = omnipickerActivity.A07;
                if (hrh != null) {
                    c0a7A0F.A0K(hrh.BJG());
                }
                c0a7A0F.A06();
                boolean zA1S = AnonymousClass001.A1S(omnipickerActivity.A05);
                omnipickerActivity.A05 = null;
                omnipickerActivity.A06 = null;
                HRH hrh2 = omnipickerActivity.A07;
                if (hrh2 == null || !zA1S) {
                    return;
                }
                hrh2.CZa();
                return;
            }
            return;
        }
        HRH hrh3 = omnipickerActivity.A07;
        if (hrh3 != null && (threadKeyBIw = hrh3.BIw()) != null) {
            AbstractC272018e.A05(67335);
            C2BJ c2bjA00 = C2B3.A00(omnipickerActivity, omnipickerActivity.A00, C2B8.A0M);
            if (c2bjA00.A0H()) {
                AbstractC272018e.A05(99848);
                C2BO c2bo = new C2BO(omnipickerActivity.A00, AbstractC93734aB.A1C(omnipickerActivity));
                C4SQ c4sq = C4SQ.A02;
                if ((ThreadKey.A0m(threadKeyBIw) || ThreadKey.A0o(threadKeyBIw)) && (threadSummaryA0p = ECF.A0p(threadKeyBIw, c2bo.A01.get())) != null) {
                    immutableListA00 = C1072752b.A00(ECF.A0f(c2bo.A03), threadSummaryA0p, false);
                } else {
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    User user = (User) AbstractC93744aC.A0f(((C6D6) c2bo.A02.get()).A00, 66265);
                    if (user != null) {
                        builderA0x.add((Object) user.A17);
                    }
                    immutableListA00 = ECF.A14(builderA0x, String.valueOf(ThreadKey.A0q(threadKeyBIw) ? threadKeyBIw.A02 : threadKeyBIw.A04));
                }
                C24750yX.A0C(immutableListA00);
                c2bjA00.A0C(c2bo.A03(threadKeyBIw), c4sq, immutableListA00, null, C2BO.A00(threadKeyBIw), false, false);
            }
        }
        boolean zA1S2 = AnonymousClass001.A1S(omnipickerActivity.A05);
        omnipickerActivity.A05 = null;
        if (omnipickerActivity.A07 != null) {
            C0X0 c0x0BH42 = omnipickerActivity.BH4();
            if (C0A8.A01(c0x0BH42)) {
                C0A7 c0a7A0F2 = ECF.A0F(c0x0BH42);
                Fragment fragmentBJG = omnipickerActivity.A07.BJG();
                if (!fragmentBJG.isAdded()) {
                    c0a7A0F2.A0O(fragmentBJG, R.id._name_removed__res_0x7f0b0d25);
                }
                c0a7A0F2.A0K(fragmentBJG);
                c0a7A0F2.A06();
                if (!C0A8.A00(omnipickerActivity.BH4())) {
                    omnipickerActivity.BH4().A0s();
                }
                if (zA1S2) {
                    omnipickerActivity.A07.CZa();
                }
            }
        }
        OmnipickerActivity.A1C(omnipickerActivity);
    }
}
