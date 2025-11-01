package p000X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* loaded from: classes7.dex */
public final class HFO implements Runnable {
    public static final String __redex_internal_original_name = "ProfileBottomSheetHeaderUnitSectionSpec$onCreateInitialState$1";
    public final /* synthetic */ LifecycleOwner A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ EnumC28011By A03;
    public final /* synthetic */ ThreadSummary A04;
    public final /* synthetic */ User A05;
    public final /* synthetic */ ParcelableSecondaryData A06;

    public HFO(LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, C41681s6 c41681s6, EnumC28011By enumC28011By, ThreadSummary threadSummary, User user, ParcelableSecondaryData parcelableSecondaryData) {
        this.A02 = c41681s6;
        this.A01 = fbUserSession;
        this.A05 = user;
        this.A04 = threadSummary;
        this.A03 = enumC28011By;
        this.A06 = parcelableSecondaryData;
        this.A00 = lifecycleOwner;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        ThreadKey threadKey;
        C41681s6 c41681s6 = this.A02;
        FbUserSession fbUserSession = this.A01;
        User user = this.A05;
        ThreadSummary threadSummary = this.A04;
        EnumC28011By enumC28011By = this.A03;
        ParcelableSecondaryData parcelableSecondaryData = this.A06;
        LifecycleOwner lifecycleOwner = this.A00;
        long jA00 = GFS.A00(enumC28011By, threadSummary, parcelableSecondaryData);
        Long lA01 = GFS.A01(enumC28011By, threadSummary, parcelableSecondaryData);
        ((D3p) AbstractC272018e.A05(82534)).A01(C41681s6.A00(c41681s6), fbUserSession, lA01, Long.valueOf((threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A17()) ? 0L : threadKey.A0w()), AbstractC22358AkJ.A0B(user)).observe(lifecycleOwner, new C34561GbY(fbUserSession, c41681s6, threadSummary, lA01, jA00));
        C177708Wo c177708Wo = (C177708Wo) AbstractC29061Hl.A06(fbUserSession, 67866);
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        c177708Wo.A01 = mutableLiveDataA0A;
        mutableLiveDataA0A.observeForever(new C48891Ncn(1, parcelableSecondaryData, mutableLiveDataA0A, fbUserSession, c41681s6, enumC28011By, threadSummary));
    }
}
