package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadResult;

/* renamed from: X.8WB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8WB extends MutableLiveData implements CallerContextable {
    public static final String __redex_internal_original_name = "MsysThreadSummaryResource";
    public final C273418w A00;
    public final ThreadKey A01;
    public final FbUserSession A02;

    public C8WB(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = C273518x.A00(67682);
        this.A01 = threadKey;
        this.A02 = fbUserSession;
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() throws NumberFormatException {
        ((C5SA) AbstractC29061Hl.A06(this.A02, 67239)).A00(this.A01, new C4II() { // from class: X.8WC
            @Override // p000X.C4II
            public /* bridge */ /* synthetic */ void CQV(Object obj) {
                FetchThreadResult fetchThreadResult = (FetchThreadResult) obj;
                C24750yX.A0G(fetchThreadResult, 0);
                C02M.A05(".onResultChanged", 1968755884);
                try {
                    ThreadSummary threadSummary = fetchThreadResult.A05;
                    if (threadSummary != null) {
                        C8WB c8wb = this.A00;
                        C22G c22g = (C22G) c8wb.A00.A00.get();
                        ThreadSummaryDataModel threadSummaryDataModel = AbstractC112995Rj.A00;
                        c22g.A00(c8wb, new ThreadSummaryDataModel(threadSummary, "", "SUCCESS"));
                    } else {
                        C8WB c8wb2 = this.A00;
                        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Failed to refresh thread summary for %s:", c8wb2.A01);
                        C22G c22g2 = (C22G) C273418w.A0D(c8wb2.A00);
                        C24750yX.A0F(strLocaleSafe);
                        ThreadSummaryDataModel threadSummaryDataModel2 = AbstractC112995Rj.A00;
                        C24750yX.A0G(strLocaleSafe, 1);
                        c22g2.A00(c8wb2, new ThreadSummaryDataModel(threadSummary, strLocaleSafe, "ERROR"));
                    }
                    C02M.A00(-2073926333);
                } catch (Throwable th) {
                    C02M.A00(434775289);
                    throw th;
                }
            }
        });
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        ((C5SA) AbstractC29061Hl.A06(this.A02, 67239)).A01(this.A01);
    }
}
