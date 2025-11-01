package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gbf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34568Gbf implements Observer {
    public final /* synthetic */ Fragment A00;
    public final /* synthetic */ LiveData A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ InterfaceC36265HLr A03;
    public final /* synthetic */ InterfaceC36290HMq A04;
    public final /* synthetic */ C135276Vx A05;
    public final /* synthetic */ ThreadKey A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;

    public C34568Gbf(Fragment fragment, LiveData liveData, FbUserSession fbUserSession, InterfaceC36265HLr interfaceC36265HLr, InterfaceC36290HMq interfaceC36290HMq, C135276Vx c135276Vx, ThreadKey threadKey, String str, String str2, String str3) {
        this.A01 = liveData;
        this.A02 = fbUserSession;
        this.A06 = threadKey;
        this.A05 = c135276Vx;
        this.A09 = str;
        this.A08 = str2;
        this.A07 = str3;
        this.A00 = fragment;
        this.A03 = interfaceC36265HLr;
        this.A04 = interfaceC36290HMq;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
        C24750yX.A0G(threadSummaryDataModel, 0);
        this.A01.removeObserver(this);
        ThreadSummary threadSummary = threadSummaryDataModel.A00;
        C113325Ti c113325Ti = (C113325Ti) AbstractC272018e.A05(67969);
        FbUserSession fbUserSession = this.A02;
        EnumC113335Tj enumC113335TjA00 = c113325Ti.A00(fbUserSession, threadSummary, C0RG.A00);
        if (threadSummary == null || enumC113335TjA00 == null) {
            return;
        }
        ThreadKey threadKey = this.A06;
        String strA0g = C18O.A0g(threadKey);
        C135276Vx c135276Vx = this.A05;
        ImmutableList immutableList = threadSummary.A1B;
        C24750yX.A0C(immutableList);
        UserKey userKeyA03 = C135276Vx.A03(c135276Vx, immutableList);
        if (userKeyA03 != null) {
            c135276Vx.A06.A02(this.A00.getParentFragmentManager(), fbUserSession, this.A03, this.A04, C135276Vx.A01(fbUserSession, enumC113335TjA00, c135276Vx, threadKey, threadSummary, userKeyA03, EnumC113315Th.A0M, strA0g, this.A09, this.A08, this.A07));
        }
    }
}
