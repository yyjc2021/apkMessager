package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class EEL implements InterfaceC36287HMn {
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ ThreadKey A01;

    public EEL(C273418w c273418w, ThreadKey threadKey) {
        this.A01 = threadKey;
        this.A00 = c273418w;
    }

    @Override // p000X.InterfaceC36287HMn
    public final void CQJ(ThreadSummary threadSummary) throws JSONException, NumberFormatException {
        C145146q2 c145146q2 = (C145146q2) C273418w.A0D(this.A00);
        ThreadKey threadKey = this.A01;
        if (c145146q2.A02 || !ThreadKey.A0W(threadKey)) {
            return;
        }
        C145146q2.A01(c145146q2, threadKey, threadSummary, c145146q2.A01, ImmutableList.m410of(), 0, 0);
    }
}
