package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.business.feedback.model.BusinessResponseFeedbackParams;
import com.google.gson.Gson;
import java.util.Map;

/* loaded from: classes6.dex */
public final class B6F extends MYP {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ BusinessResponseFeedbackParams A02;
    public final /* synthetic */ boolean A03;

    public B6F(Context context, ThreadKey threadKey, BusinessResponseFeedbackParams businessResponseFeedbackParams, boolean z) {
        this.A00 = context;
        this.A02 = businessResponseFeedbackParams;
        this.A01 = threadKey;
        this.A03 = z;
    }

    @Override // p000X.MYP
    public void A00() {
        Context context = this.A00;
        String str = this.A02.A01;
        ThreadKey threadKey = this.A01;
        boolean z = this.A03;
        AbstractC165617oR.A1T(AbstractC22359AkK.A0s(context), 2132019353);
        if (!z || str == null) {
            return;
        }
        D8I d8i = (D8I) AbstractC272018e.A05(83012);
        Map mapA00 = D8I.A00(d8i);
        mapA00.put(threadKey.toString(), str);
        if (mapA00.size() > 50) {
            mapA00.clear();
        }
        C48c c48cA0A = C273418w.A0A(d8i.A00);
        c48cA0A.CkF(D8I.A01, new Gson().A08(mapA00));
        c48cA0A.commit();
    }

    @Override // p000X.MYP
    public void A01(Throwable th) {
    }
}
