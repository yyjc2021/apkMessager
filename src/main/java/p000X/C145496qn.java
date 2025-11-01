package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.List;

/* renamed from: X.6qn */
/* loaded from: classes4.dex */
public final class C145496qn extends AnonymousClass798 {
    public final Context A00;
    public final FbUserSession A01;
    public final HeterogeneousMap A02;
    public final C1516473q A03;
    public final MailboxThreadSourceKey A04;
    public final List A05;
    public final List A06;
    public final C1516273o A07;
    public final C1516373p A08;

    public C145496qn(Context context, FbUserSession fbUserSession, C1516273o c1516273o, HeterogeneousMap heterogeneousMap, C1516373p c1516373p, MailboxThreadSourceKey mailboxThreadSourceKey, List list, List list2) {
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A04 = mailboxThreadSourceKey;
        this.A02 = heterogeneousMap;
        this.A05 = list;
        this.A06 = list2;
        this.A07 = c1516273o;
        this.A08 = c1516373p;
        this.A03 = new C1516473q(context, fbUserSession, c1516273o, heterogeneousMap, c1516373p, mailboxThreadSourceKey.A00.A1S());
    }
}
