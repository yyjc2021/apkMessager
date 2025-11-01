package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.omnipicker.OmnipickerActivity;

/* loaded from: classes7.dex */
public final class GzD implements HOM {
    public final /* synthetic */ OmnipickerActivity A00;

    public GzD(OmnipickerActivity omnipickerActivity) {
        this.A00 = omnipickerActivity;
    }

    @Override // p000X.HOM
    public void C89(ThreadKey threadKey) {
        OmnipickerActivity omnipickerActivity = this.A00;
        OmnipickerActivity.A1A(threadKey, omnipickerActivity);
        OmnipickerActivity.A1B(omnipickerActivity);
    }
}
