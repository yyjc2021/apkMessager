package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.RemoveMemberParams;
import com.facebook.user.model.User;
import com.facebook.user.model.UserFbidIdentifier;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Uj */
/* loaded from: classes4.dex */
public final class C134876Uj {
    public HPV A00;
    public final C273418w A02 = C273318u.A00(100163);
    public final C273418w A01 = C273318u.A00(100162);
    public final C273418w A03 = C273518x.A00(16421);
    public final C273418w A04 = C273518x.A00(65687);

    public final void A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user, long j) {
        String str;
        ListenableFuture listenableFutureA00;
        AbstractC93754aD.A1K(fbUserSession, user);
        if (threadSummary != null) {
            ParticipantInfo participantInfoA01 = C2NJ.A01(user.A0n, threadSummary.A1B);
            if (participantInfoA01 != null) {
                str = participantInfoA01.A0G.f3830id;
            } else {
                if (!ThreadKey.A0a(threadSummary.A0i) && !C2TH.A04(threadSummary)) {
                    AbstractC93744aC.A0O(this.A04).flowEndFail(j, "no_participant", null);
                    return;
                }
                str = user.A17;
            }
            if (str != null) {
                ThreadKey threadKey = threadSummary.A0i;
                ImmutableList immutableListM411of = ImmutableList.m411of((Object) new UserFbidIdentifier(str));
                RemoveMemberParams removeMemberParams = new RemoveMemberParams();
                removeMemberParams.A00 = threadKey;
                removeMemberParams.A03 = false;
                removeMemberParams.A02 = ImmutableList.copyOf((Collection) immutableListM411of);
                removeMemberParams.A01 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FVm fVm = (FVm) C1C7.A02(null, fbUserSession, 98357);
                ImmutableList immutableListM411of2 = ImmutableList.m411of((Object) user);
                C34820Gfu c34820Gfu = new C34820Gfu(context, 2132031581);
                if (ThreadKey.A0V(threadKey)) {
                    C463822g c463822g = (C463822g) C273418w.A0D(fVm.A01);
                    C18O.A1K(threadKey, 0, immutableListM411of2);
                    C5QX c5qx = (C5QX) C273418w.A0D(c463822g.A05);
                    C0M4 c0m4 = c5qx.A0F.A00;
                    C32146Ezm c32146Ezm = (C32146Ezm) c0m4.get();
                    c32146Ezm.A02(AbstractC93744aC.A0O(c32146Ezm.A00), "act_remove_user_from_group");
                    boolean zIsEmpty = immutableListM411of2.isEmpty();
                    C32146Ezm c32146Ezm2 = (C32146Ezm) c0m4.get();
                    if (zIsEmpty) {
                        c32146Ezm2.A04(AbstractC93744aC.A0O(c32146Ezm2.A00), "users_list_empty");
                    } else {
                        c32146Ezm2.A07(AbstractC93744aC.A0O(c32146Ezm2.A00), "act_removing_user_from_group", ECE.A00(413));
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        C4GG c4ggA0e = C18N.A0e(immutableListM411of2);
                        while (c4ggA0e.hasNext()) {
                            User user2 = (User) c4ggA0e.next();
                            C18N.A1R(arrayListA0t, AbstractC93734aB.A09(user2.A17));
                            String strA00 = user2.A0a.A00();
                            C24750yX.A0C(strA00);
                            arrayListA0t2.add(strA00);
                        }
                        ((C37771kB) C273418w.A0D(c5qx.A08)).A06(new EGD(2, arrayListA0t, threadKey, c5qx), arrayListA0t, arrayListA0t2);
                    }
                    listenableFutureA00 = C1E6.A09(OperationResult.A00);
                } else {
                    BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable(C18M.A00(236), removeMemberParams);
                    C1ER c1erNewInstance = blueServiceOperationFactory.newInstance("remove_member", bundleA0G, fVm.A00);
                    C24750yX.A0C(c1erNewInstance);
                    c1erNewInstance.A05(c34820Gfu);
                    listenableFutureA00 = C1ER.A00(c1erNewInstance, true);
                }
                C24750yX.A0F(listenableFutureA00);
                C273418w.A0J(this.A03, new C30639EYy(this, j), listenableFutureA00);
            }
        }
    }

    public final void A01(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user, long j) {
        C24750yX.A0I(fbUserSession, context);
        C24750yX.A0G(user, 3);
        C113355Tl c113355Tl = (C113355Tl) C273418w.A0D(this.A02);
        if (!c113355Tl.A04(threadSummary) || c113355Tl.A09(threadSummary) || !c113355Tl.A05(threadSummary)) {
            A00(context, fbUserSession, threadSummary, user, j);
            return;
        }
        AbstractC93744aC.A0O(this.A04).flowEndFail(j, "must_be_admin_error", null);
        if (threadSummary != null) {
            ((G6R) C273418w.A0D(this.A01)).A00(context, threadSummary.Aqk().A00()).A01();
        }
    }
}
