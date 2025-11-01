package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dif, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28904Dif implements Runnable {
    public static final String __redex_internal_original_name = "ThreadActionsMenuListComponentSpec$4";
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ EnumC28011By A03;
    public final /* synthetic */ ThreadSummary A04;
    public final /* synthetic */ User A05;
    public final /* synthetic */ ParcelableSecondaryData A06;

    public RunnableC28904Dif(Bundle bundle, FbUserSession fbUserSession, C41681s6 c41681s6, EnumC28011By enumC28011By, ThreadSummary threadSummary, User user, ParcelableSecondaryData parcelableSecondaryData) {
        this.A02 = c41681s6;
        this.A01 = fbUserSession;
        this.A05 = user;
        this.A04 = threadSummary;
        this.A03 = enumC28011By;
        this.A06 = parcelableSecondaryData;
        this.A00 = bundle;
    }

    @Override // java.lang.Runnable
    public void run() throws NumberFormatException {
        ThreadKey threadKey;
        C41681s6 c41681s6 = this.A02;
        FbUserSession fbUserSession = this.A01;
        User user = this.A05;
        ThreadSummary threadSummary = this.A04;
        EnumC28011By enumC28011By = this.A03;
        ParcelableSecondaryData parcelableSecondaryData = this.A06;
        Bundle bundle = this.A00;
        if (threadSummary == null || threadSummary.A0g == null || (threadKey = threadSummary.A0i) == null) {
            C26113CSh c26113CSh = new C26113CSh();
            c26113CSh.A00 = 2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC165627oS.A0W(c26113CSh, 1), "updateState:ThreadActionsMenuListComponent.updateLoadingState");
                return;
            }
            return;
        }
        long jA0w = threadKey.A0w();
        C177708Wo c177708Wo = (C177708Wo) C1C7.A04(fbUserSession, 67866);
        C26140CTq c26140CTq = new C26140CTq();
        c26140CTq.A02 = threadSummary;
        c26140CTq.A01 = enumC28011By;
        c26140CTq.A03 = parcelableSecondaryData;
        c26140CTq.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Context context = c41681s6.A0C;
        long j = Long.parseLong(user.A17);
        C24750yX.A0G(context, 1);
        AbstractC272018e.A05(83067);
        MutableLiveData mutableLiveDataA05 = c177708Wo.A05(context, Long.valueOf(C27815D5q.A01(c26140CTq)), Long.valueOf(C27815D5q.A00(c26140CTq)), j, jA0w);
        mutableLiveDataA05.observeForever(new DGK(5, bundle, mutableLiveDataA05, c41681s6));
    }
}
