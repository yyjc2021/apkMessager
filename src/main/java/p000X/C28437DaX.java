package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;

/* renamed from: X.DaX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28437DaX implements InterfaceC30531Og {
    public LiveData A00;
    public Observer A01;
    public EnumC28021Bz A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final ThreadKey A05;
    public final C26953CmH A06;
    public final InterfaceC90084Ig A07;
    public final InterfaceC89624Gb A08;

    public C28437DaX(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC89624Gb interfaceC89624Gb, C26953CmH c26953CmH, InterfaceC90084Ig interfaceC90084Ig) {
        C18Q.A0W(fbUserSession, interfaceC90084Ig, threadKey);
        this.A03 = fbUserSession;
        this.A07 = interfaceC90084Ig;
        this.A05 = threadKey;
        this.A06 = c26953CmH;
        this.A08 = interfaceC89624Gb;
        this.A04 = C273518x.A00(67843);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        LiveData liveData;
        ThreadSummaryDataModel threadSummaryDataModel;
        ThreadSummary threadSummary;
        C24750yX.A0I(interfaceC872644c, str);
        if (!AbstractC22353AkE.A1b(str)) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                throw C18P.A0c(str);
            }
            this.A02 = null;
            Observer observer = this.A01;
            if (observer != null && (liveData = this.A00) != null) {
                liveData.removeObserver(observer);
            }
            this.A00 = null;
            this.A01 = null;
            return;
        }
        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
        C24750yX.A0G(onThreadOpened, 0);
        this.A02 = (EnumC28021Bz) onThreadOpened.A02.A01(EnumC28021Bz.class);
        LiveData liveDataAU7 = AbstractC22359AkK.A0Z().AU7(onThreadOpened.A01);
        this.A00 = liveDataAU7;
        if (liveDataAU7 != null && (threadSummaryDataModel = (ThreadSummaryDataModel) liveDataAU7.getValue()) != null && (threadSummary = threadSummaryDataModel.A00) != null) {
            C27780D3w.A00.A00(this.A07.BjJ(), new DL4(this, 1), threadSummary, this.A02, C18O.A0g(this.A05), ((C208329um) C273418w.A0D(this.A04)).A00());
            return;
        }
        DGJ dgj = new DGJ(this, 8);
        this.A01 = dgj;
        LiveData liveData2 = this.A00;
        if (liveData2 != null) {
            liveData2.observeForever(dgj);
        }
    }
}
