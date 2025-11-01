package p000X;

import com.facebook.messaging.ignore.IgnoreMessagesDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes7.dex */
public final class GCW {
    public final /* synthetic */ IgnoreMessagesDialogFragment A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ FNA A02;

    public GCW(IgnoreMessagesDialogFragment ignoreMessagesDialogFragment, ThreadKey threadKey, FNA fna) {
        this.A00 = ignoreMessagesDialogFragment;
        this.A02 = fna;
        this.A01 = threadKey;
    }

    public void A00() {
        int i;
        IgnoreMessagesDialogFragment ignoreMessagesDialogFragment = this.A00;
        AbstractC93744aC.A0O(ignoreMessagesDialogFragment.A0A).flowEndSuccess(ignoreMessagesDialogFragment.A00);
        ThreadKey threadKey = ignoreMessagesDialogFragment.A02;
        if (threadKey != null && ignoreMessagesDialogFragment.A06) {
            C133746Pz c133746PzA0e = ECH.A0e(ignoreMessagesDialogFragment.A09);
            if (threadKey.A1L() || threadKey.A1P()) {
                C273418w.A0G(ignoreMessagesDialogFragment.A08);
                i = 2132023679;
            } else {
                C273418w.A0G(ignoreMessagesDialogFragment.A08);
                i = 2132023685;
            }
            AbstractC165617oR.A1T(c133746PzA0e, i);
        }
        HP1 hp1 = ignoreMessagesDialogFragment.A01;
        if (hp1 != null) {
            hp1.C8j();
        }
        FNA fna = this.A02;
        if (fna != null) {
            ThreadKey threadKey2 = this.A01;
            C34447GSv c34447GSv = ignoreMessagesDialogFragment.A0B;
            String str = ignoreMessagesDialogFragment.A05;
            C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c34447GSv.A01), "messenger_integrity_ignore_succeeded"), 107);
            if (C0JZ.A00(c56332fOA0I)) {
                C34447GSv.A06(c56332fOA0I, threadKey2, c34447GSv, fna);
                c56332fOA0I.A0C(TraceFieldType.RequestID, str);
                if (ThreadKey.A0q(threadKey2) || ThreadKey.A0k(threadKey2)) {
                    ECH.A1E(c56332fOA0I, threadKey2.A02);
                }
                c56332fOA0I.Beo();
            }
        }
    }

    public void A01(Exception exc) {
        int i;
        IgnoreMessagesDialogFragment ignoreMessagesDialogFragment = this.A00;
        AbstractC93744aC.A0O(ignoreMessagesDialogFragment.A0A).flowEndFail(ignoreMessagesDialogFragment.A00, "IgnoreMessagesDialogFragment::handleIgnoreConfirmed", exc.toString());
        ThreadKey threadKey = this.A01;
        C133746Pz c133746PzA0e = ECH.A0e(ignoreMessagesDialogFragment.A09);
        if (threadKey.A1L() || threadKey.A1P()) {
            C273418w.A0G(ignoreMessagesDialogFragment.A08);
            i = 2132023678;
        } else {
            C273418w.A0G(ignoreMessagesDialogFragment.A08);
            i = 2132023684;
        }
        AbstractC165617oR.A1T(c133746PzA0e, i);
        FNA fna = this.A02;
        if (fna != null) {
            C34447GSv c34447GSv = ignoreMessagesDialogFragment.A0B;
            String str = ignoreMessagesDialogFragment.A05;
            C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c34447GSv.A01), "messenger_integrity_ignore_failed"), 105);
            if (C0JZ.A00(c56332fOA0I)) {
                C34447GSv.A06(c56332fOA0I, threadKey, c34447GSv, fna);
                c56332fOA0I.A0C(TraceFieldType.RequestID, str);
                if (ThreadKey.A0q(threadKey) || ThreadKey.A0k(threadKey)) {
                    ECH.A1E(c56332fOA0I, threadKey.A02);
                }
                c56332fOA0I.Beo();
            }
        }
    }
}
