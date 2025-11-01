package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.Deprecated;

/* loaded from: classes7.dex */
public final class FhC {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    @Deprecated(message = "")
    public final ThreadKey A00(InterfaceC36419HRz interfaceC36419HRz) {
        C24750yX.A0G(interfaceC36419HRz, 0);
        ListenableFuture listenableFutureA02 = A02(interfaceC36419HRz);
        if (!listenableFutureA02.isDone()) {
            throw AnonymousClass001.A0q("Thread key cannot be resolved synchronously, please use getThreadKeyForRowAsync instead");
        }
        try {
            return (ThreadKey) listenableFutureA02.get();
        } catch (InterruptedException e) {
            C18960nH.A05(FhC.class, "failed to return a threadKey for a ContactPickerRow", e);
            throw new RuntimeException("Error during getting thread key for a ContactPickerRow", e);
        } catch (ExecutionException e2) {
            C18960nH.A05(FhC.class, "failed to return a threadKey for a ContactPickerRow", e2);
            throw new RuntimeException("Error during getting thread key for a ContactPickerRow", e2);
        }
    }

    public final C133596Pk A01(Integer num, Integer num2) throws Resources.NotFoundException {
        C133596Pk c133596Pk = new C133596Pk();
        c133596Pk.A01(AbstractC93744aC.A06(this.A02).getDrawable(C01892.msgr_ic_check_box), num, new int[]{R.attr.state_checked});
        c133596Pk.A01(AbstractC93744aC.A06(this.A02).getDrawable(C01892.msgr_ic_check_box_blank), num2, new int[0]);
        return c133596Pk;
    }

    public final ListenableFuture A02(InterfaceC36419HRz interfaceC36419HRz) {
        ListenableFuture listenableFutureA09;
        PlatformSearchUserData platformSearchUserData;
        C51S c51sA0N;
        UserKey userKeyA0a;
        C24750yX.A0G(interfaceC36419HRz, 0);
        if (!(interfaceC36419HRz instanceof EYC)) {
            if (interfaceC36419HRz instanceof EYA) {
                ThreadSummary threadSummary = ((EYA) interfaceC36419HRz).A02;
                C24750yX.A0C(threadSummary);
                listenableFutureA09 = C1E6.A09(threadSummary.A0i);
            } else {
                if (interfaceC36419HRz instanceof EYB) {
                    PlatformSearchData platformSearchData = ((EYB) interfaceC36419HRz).A01;
                    if ((platformSearchData instanceof PlatformSearchUserData) && (platformSearchUserData = (PlatformSearchUserData) platformSearchData) != null) {
                        c51sA0N = ECH.A0N(this.A03);
                        userKeyA0a = C18N.A0a(platformSearchUserData.A05);
                    }
                }
                listenableFutureA09 = C1FJ.A01;
            }
            C24750yX.A0C(listenableFutureA09);
            return listenableFutureA09;
        }
        User user = ((EYC) interfaceC36419HRz).A06;
        C24750yX.A0C(user);
        if (AbstractC93744aC.A0f(this.A01, 66264) == null) {
            ListenableFuture listenableFuture = C1FJ.A01;
            C24750yX.A0F(listenableFuture);
            return listenableFuture;
        }
        c51sA0N = ECH.A0N(this.A03);
        userKeyA0a = user.A0n;
        C24750yX.A0C(userKeyA0a);
        return c51sA0N.A06(userKeyA0a);
    }

    public final String A03(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C5TN c5tnA04;
        String strA01;
        C24750yX.A0I(fbUserSession, threadSummary);
        String str = threadSummary.A1s;
        return (str != null || (c5tnA04 = ((C5TM) AbstractC93754aD.A0m(this.A01, fbUserSession, 65584)).A04(threadSummary)) == null || (strA01 = ((C125465vQ) C273418w.A0D(this.A04)).A01(c5tnA04, 3)) == null) ? str : strA01.toString();
    }
}
