package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.group.blockmember.BlockMemberFragment;
import com.facebook.orca.R;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.G9k */
/* loaded from: classes7.dex */
public final class C34149G9k {
    public final /* synthetic */ BlockMemberFragment A00;
    public final /* synthetic */ Integer A01;

    public C34149G9k(BlockMemberFragment blockMemberFragment, Integer num) {
        this.A01 = num;
        this.A00 = blockMemberFragment;
    }

    public void A00(View view, User user) {
        String str;
        Integer num = this.A01;
        if (num != C0RG.A01) {
            if (num != C0RG.A00) {
                throw AnonymousClass001.A0q("Received action that is not supported");
            }
            BlockMemberFragment.A08(this.A00, user);
            return;
        }
        BlockMemberFragment blockMemberFragment = this.A00;
        FbUserSession fbUserSession = blockMemberFragment.A01;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            Context contextRequireContext = blockMemberFragment.requireContext();
            C32693FXf c32693FXf = new C32693FXf();
            c32693FXf.A00 = fbUserSession;
            c32693FXf.A02 = C273318u.A00(68400);
            c32693FXf.A01 = AbstractC22354AkF.A0U(contextRequireContext);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C33967Fz1 c33967Fz1 = new C33967Fz1(blockMemberFragment);
            C32851FdL c32851FdL = blockMemberFragment.A06;
            if (c32851FdL != null) {
                ThreadSummary threadSummaryA00 = c32851FdL.A00();
                C273418w.A0G(c32693FXf.A02);
                EOX eoxA00 = GQ3.A00(view, AbstractC165627oS.A0o(c32693FXf.A01), 3);
                C37365Hoo c37365HooA02 = eoxA00.A02();
                K2O k2o = eoxA00.A04;
                c37365HooA02.inflate(R.menu._name_removed__res_0x7f0f0002, k2o);
                if (C2TH.A08(threadSummaryA00)) {
                    k2o.findItem(R.id._name_removed__res_0x7f0b0260).setTitle(2132019230);
                }
                eoxA00.A01 = new C34535Gb7(1, c33967Fz1, user, c32693FXf);
                eoxA00.A01();
                return;
            }
            str = "membersDataProvider";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
