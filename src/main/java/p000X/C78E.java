package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.78E, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C78E implements InterfaceC30531Og {
    public ScheduledFuture A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final HOW A05;
    public final InterfaceC112105Nb A06;
    public final MailboxThreadSourceKey A07;
    public final ScheduledExecutorService A08;
    public final AtomicBoolean A09;
    public final AtomicBoolean A0A;
    public final Context A0B;

    public C78E(Context context, FbUserSession fbUserSession, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(mailboxThreadSourceKey, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A0B = context;
        this.A07 = mailboxThreadSourceKey;
        this.A01 = fbUserSession;
        this.A04 = C273318u.A01(context, 66215);
        this.A02 = C273318u.A01(context, 67080);
        this.A03 = C273318u.A00(68887);
        this.A0A = new AtomicBoolean(false);
        this.A09 = new AtomicBoolean(false);
        this.A08 = (ScheduledExecutorService) C272118f.A01(16431);
        this.A06 = ((C112095Na) C1C7.A02(null, fbUserSession, 68019)).A00(mailboxThreadSourceKey);
        this.A05 = new C187278rV(this, 1);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
            if (this.A09.get() || this.A0A.getAndSet(true)) {
                return;
            }
            this.A06.A6p(this.A05);
            return;
        }
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
            throw C18P.A0c(str);
        }
        if (this.A0A.getAndSet(false)) {
            this.A06.Cp8(this.A05);
        }
    }
}
