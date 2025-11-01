package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.messaging.business.bizrtc.model.PageIncomingCallNotification;

/* renamed from: X.Er7, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31706Er7 extends AbstractC37843Hyi {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ C1518078k A02;
    public final /* synthetic */ PageIncomingCallNotification A03;

    public C31706Er7(Context context, C1518078k c1518078k, PageIncomingCallNotification pageIncomingCallNotification, int i) {
        this.A02 = c1518078k;
        this.A01 = context;
        this.A00 = i;
        this.A03 = pageIncomingCallNotification;
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        ((AnonymousClass531) C273318u.A05(this.A01, 67054)).A07(ECG.A04(this.A02), this.A03, this.A00);
    }

    @Override // p000X.AbstractC37843Hyi
    public void A05(Bitmap bitmap) {
        if (bitmap != null) {
            this.A02.A0D(bitmap);
        }
        ((AnonymousClass531) C273318u.A05(this.A01, 67054)).A07(ECG.A04(this.A02), this.A03, this.A00);
    }
}
