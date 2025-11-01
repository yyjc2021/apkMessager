package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;

/* renamed from: X.8fS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181018fS implements InterfaceC30531Og {
    public LiveData A00;
    public Observer A01;
    public EnumC28021Bz A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final InterfaceC165037nE A05;
    public final InterfaceC163717ku A06;

    public C181018fS(FbUserSession fbUserSession, InterfaceC165037nE interfaceC165037nE, InterfaceC163717ku interfaceC163717ku) {
        C24750yX.A0G(interfaceC163717ku, 2);
        C24750yX.A0G(interfaceC165037nE, 3);
        this.A03 = fbUserSession;
        this.A06 = interfaceC163717ku;
        this.A05 = interfaceC165037nE;
        this.A04 = C273518x.A00(67843);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        LiveData liveData;
        ThreadSummaryDataModel threadSummaryDataModel;
        ThreadSummary threadSummary;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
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
        this.A02 = (EnumC28021Bz) onThreadOpened.A02.A02(null, EnumC28021Bz.class);
        E9N e9n = (E9N) C272118f.A01(65894);
        ThreadKey threadKey = onThreadOpened.A01;
        LiveData liveDataAU7 = e9n.AU7(threadKey);
        this.A00 = liveDataAU7;
        if (liveDataAU7 != null && (threadSummaryDataModel = (ThreadSummaryDataModel) liveDataAU7.getValue()) != null && (threadSummary = threadSummaryDataModel.A00) != null) {
            C27780D3w.A00.A00(this.A06.BH4(), new E7O() { // from class: X.945
                @Override // p000X.E7O
                public void BwK() {
                    this.A00.A05.AGh();
                }
            }, threadSummary, this.A02, C18O.A0g(threadKey), ((C208329um) C273418w.A0D(this.A04)).A00());
            return;
        }
        C188438uU c188438uU = new C188438uU(this, 1);
        this.A01 = c188438uU;
        LiveData liveData2 = this.A00;
        if (liveData2 != null) {
            liveData2.observeForever(c188438uU);
        }
    }
}
