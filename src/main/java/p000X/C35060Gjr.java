package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;

/* renamed from: X.Gjr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35060Gjr implements InterfaceC36284HMk {
    public final /* synthetic */ EVt A00;

    public C35060Gjr(EVt eVt) {
        this.A00 = eVt;
    }

    @Override // p000X.InterfaceC36284HMk
    public void DIQ(LiveData liveData) {
        ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) liveData.getValue();
        this.A00.A06 = threadSummaryDataModel != null ? threadSummaryDataModel.A00 : null;
    }
}
