package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.bizrtc.model.PageIncomingCallNotification;

/* renamed from: X.Er8, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31707Er8 extends AbstractC37843Hyi {
    public final /* synthetic */ int A00;
    public final /* synthetic */ PendingIntent A01;
    public final /* synthetic */ PendingIntent A02;
    public final /* synthetic */ Context A03;
    public final /* synthetic */ C1518078k A04;
    public final /* synthetic */ FbUserSession A05;
    public final /* synthetic */ PageIncomingCallNotification A06;
    public final /* synthetic */ C34685Gdd A07;

    public C31707Er8(PendingIntent pendingIntent, PendingIntent pendingIntent2, Context context, C1518078k c1518078k, FbUserSession fbUserSession, PageIncomingCallNotification pageIncomingCallNotification, C34685Gdd c34685Gdd, int i) {
        this.A04 = c1518078k;
        this.A07 = c34685Gdd;
        this.A05 = fbUserSession;
        this.A03 = context;
        this.A06 = pageIncomingCallNotification;
        this.A00 = i;
        this.A01 = pendingIntent;
        this.A02 = pendingIntent2;
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        C34685Gdd c34685Gdd = this.A07;
        FbUserSession fbUserSession = this.A05;
        C34685Gdd.A04(ECG.A04(this.A04), this.A01, this.A02, this.A03, fbUserSession, this.A06, c34685Gdd, this.A00, false);
    }

    @Override // p000X.AbstractC37843Hyi
    public void A05(Bitmap bitmap) {
        if (bitmap != null) {
            this.A04.A0D(bitmap);
        }
        C34685Gdd c34685Gdd = this.A07;
        FbUserSession fbUserSession = this.A05;
        C34685Gdd.A04(ECG.A04(this.A04), this.A01, this.A02, this.A03, fbUserSession, this.A06, c34685Gdd, this.A00, AnonymousClass001.A1S(bitmap));
    }
}
