package p000X;

import android.content.Intent;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.OmnipickerMultiSelectActivity;

/* loaded from: classes7.dex */
public final class GoS implements HR1 {
    public final /* synthetic */ OmnipickerMultiSelectActivity A00;

    public GoS(OmnipickerMultiSelectActivity omnipickerMultiSelectActivity) {
        this.A00 = omnipickerMultiSelectActivity;
    }

    private void A00(ThreadSummary threadSummary, boolean z) {
        int i;
        OmnipickerMultiSelectActivity omnipickerMultiSelectActivity = this.A00;
        Intent intentA0E = C18N.A0E(omnipickerMultiSelectActivity.getApplicationContext(), OmnipickerMultiSelectActivity.class);
        if (z) {
            intentA0E.putExtra("added_to_group_key", true);
            if (((G9S) C272118f.A01(99863)).A00(threadSummary)) {
                intentA0E.putExtra("show_admin_approval_education_dialog_v2", true);
            }
        }
        if (threadSummary != null) {
            if (!z) {
                intentA0E.putExtra("thread_summary_key", threadSummary);
            }
            i = -1;
        } else {
            i = 0;
        }
        omnipickerMultiSelectActivity.setResult(i, intentA0E);
        omnipickerMultiSelectActivity.finish();
    }

    @Override // p000X.HR1
    public void C5w() {
        OmnipickerMultiSelectActivity omnipickerMultiSelectActivity = this.A00;
        omnipickerMultiSelectActivity.setResult(-1, C18N.A0E(omnipickerMultiSelectActivity.getApplicationContext(), OmnipickerMultiSelectActivity.class));
        omnipickerMultiSelectActivity.finish();
    }

    @Override // p000X.HR1
    public void C5x(ThreadSummary threadSummary) {
        A00(threadSummary, false);
    }

    @Override // p000X.HR1
    public void C5y(ThreadSummary threadSummary) {
        A00(threadSummary, false);
    }

    @Override // p000X.HR1
    public void C5z(ThreadSummary threadSummary) {
        A00(threadSummary, true);
    }

    @Override // p000X.HR1
    public void C60(ThreadSummary threadSummary) {
        A00(threadSummary, false);
    }

    @Override // p000X.HR1
    public void CGm() {
        OmnipickerMultiSelectActivity omnipickerMultiSelectActivity = this.A00;
        EVP evp = omnipickerMultiSelectActivity.A01;
        if (evp != null) {
            evp.A00 = null;
        }
        omnipickerMultiSelectActivity.finish();
    }

    @Override // p000X.HR1
    public void onFinish() {
        OmnipickerMultiSelectActivity omnipickerMultiSelectActivity = this.A00;
        omnipickerMultiSelectActivity.setResult(0, C18N.A0E(omnipickerMultiSelectActivity.getApplicationContext(), OmnipickerMultiSelectActivity.class));
        omnipickerMultiSelectActivity.finish();
    }
}
