package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserPersistingState;

/* loaded from: classes7.dex */
public final class GTP implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1752$t;
    public final long A00;
    public final Object A01;

    public GTP(Object obj, long j, int i) {
        this.f1752$t = i;
        this.A01 = obj;
        this.A00 = j;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        String str;
        switch (this.f1752$t) {
            case 0:
                C34406GPw c34406GPw = (C34406GPw) this.A01;
                ((C34422GQo) C1C7.A04(c34406GPw.A02, 83014)).A06(new DP8(c34406GPw, 0), this.A00);
                dialogInterface.dismiss();
                return;
            case 1:
                GTD gtd = ((BlockUserFragment) this.A01).A0A;
                if (gtd != null) {
                    long j = this.A00;
                    if (!GTD.A0E(gtd)) {
                        AbstractC93744aC.A0O(gtd.A0L).flowEndFail(j, "no_view", null);
                        return;
                    }
                    BlockUserPersistingState blockUserPersistingState = gtd.A0N;
                    if (blockUserPersistingState != null) {
                        ThreadSummary threadSummary = blockUserPersistingState.A01;
                        if (threadSummary != null) {
                            BlockUserFragment blockUserFragmentA02 = GTD.A02(gtd);
                            C113325Ti c113325Ti = (C113325Ti) AbstractC272018e.A05(67969);
                            C271918d c271918dA0J = AbstractC22352AkD.A0J(blockUserFragmentA02.requireContext(), 65696);
                            FbUserSession fbUserSession = blockUserFragmentA02.A00;
                            str = "fbUserSession";
                            if (fbUserSession != null) {
                                EnumC113335Tj enumC113335TjA00 = c113325Ti.A00(fbUserSession, threadSummary, C0RG.A00);
                                if (enumC113335TjA00 != null) {
                                    HRJ hrj = (HRJ) c271918dA0J.get();
                                    FbUserSession fbUserSession2 = blockUserFragmentA02.A00;
                                    if (fbUserSession2 != null) {
                                        hrj.DA0(AbstractC22355AkG.A0C(blockUserFragmentA02), fbUserSession2, enumC113335TjA00, threadSummary, EnumC113315Th.A02);
                                    }
                                }
                            }
                        }
                        gtd.A0F(true, j);
                        return;
                    }
                    str = "state";
                } else {
                    str = "blockUserPresenter";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            default:
                GTD gtd2 = ((BlockUserFragment) this.A01).A0A;
                if (gtd2 != null) {
                    gtd2.A0F(true, this.A00);
                    return;
                }
                str = "blockUserPresenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }
}
