package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.GjW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35039GjW implements InterfaceC50461OTu {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ C0X0 A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ InboxTrackableItem A04;
    public final /* synthetic */ ThreadSummary A05;
    public final /* synthetic */ FL9 A06;
    public final /* synthetic */ GBQ A07;
    public final /* synthetic */ String A08;

    public C35039GjW(Context context, C0X0 c0x0, FbUserSession fbUserSession, InboxTrackableItem inboxTrackableItem, ThreadSummary threadSummary, FL9 fl9, GBQ gbq, String str, long j) {
        this.A07 = gbq;
        this.A03 = fbUserSession;
        this.A02 = c0x0;
        this.A05 = threadSummary;
        this.A01 = context;
        this.A08 = str;
        this.A00 = j;
        this.A04 = inboxTrackableItem;
        this.A06 = fl9;
    }

    @Override // p000X.InterfaceC50461OTu
    public void C7w(String str) {
        GBQ gbq = this.A07;
        FbUserSession fbUserSession = this.A03;
        C0X0 c0x0 = this.A02;
        ThreadSummary threadSummary = this.A05;
        GBQ.A00(this.A01, c0x0, fbUserSession, this.A04, threadSummary, this.A06, gbq, str, this.A08, String.valueOf(this.A00));
    }
}
