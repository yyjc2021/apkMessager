package p000X;

import android.content.Intent;
import com.facebook.messaging.locationsharing.p052ui.LocationSharingShareSheetActivity;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.OmnipickerMultiSelectActivity;

/* loaded from: classes7.dex */
public final class GoR implements HR1 {
    public final /* synthetic */ LocationSharingShareSheetActivity A00;

    public GoR(LocationSharingShareSheetActivity locationSharingShareSheetActivity) {
        this.A00 = locationSharingShareSheetActivity;
    }

    private final void A00(ThreadSummary threadSummary) {
        int i;
        LocationSharingShareSheetActivity locationSharingShareSheetActivity = this.A00;
        Intent intentA0E = C18N.A0E(locationSharingShareSheetActivity.getApplicationContext(), LocationSharingShareSheetActivity.class);
        if (threadSummary != null) {
            intentA0E.putExtra("thread_summary_key", threadSummary);
            i = -1;
        } else {
            i = 0;
        }
        locationSharingShareSheetActivity.setResult(i, intentA0E);
        locationSharingShareSheetActivity.finish();
    }

    @Override // p000X.HR1
    public void C5w() {
        LocationSharingShareSheetActivity locationSharingShareSheetActivity = this.A00;
        locationSharingShareSheetActivity.setResult(-1, C18N.A0E(locationSharingShareSheetActivity.getApplicationContext(), OmnipickerMultiSelectActivity.class));
        locationSharingShareSheetActivity.finish();
    }

    @Override // p000X.HR1
    public void C5x(ThreadSummary threadSummary) {
        A00(threadSummary);
    }

    @Override // p000X.HR1
    public void C5y(ThreadSummary threadSummary) {
        A00(threadSummary);
    }

    @Override // p000X.HR1
    public void C5z(ThreadSummary threadSummary) {
        A00(threadSummary);
    }

    @Override // p000X.HR1
    public void C60(ThreadSummary threadSummary) {
        A00(threadSummary);
    }

    @Override // p000X.HR1
    public void CGm() {
        LocationSharingShareSheetActivity locationSharingShareSheetActivity = this.A00;
        C0X0 c0x0BH4 = locationSharingShareSheetActivity.BH4();
        if (c0x0BH4.A0T() >= 1) {
            c0x0BH4.A0v();
        } else {
            locationSharingShareSheetActivity.finish();
        }
    }

    @Override // p000X.HR1
    public void onFinish() {
        LocationSharingShareSheetActivity locationSharingShareSheetActivity = this.A00;
        locationSharingShareSheetActivity.setResult(0, C18N.A0E(locationSharingShareSheetActivity.getApplicationContext(), OmnipickerMultiSelectActivity.class));
        locationSharingShareSheetActivity.finish();
    }
}
