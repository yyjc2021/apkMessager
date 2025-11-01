package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;

/* renamed from: X.6qo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145506qo extends AnonymousClass798 {
    public final FbUserSession A00;
    public final C273418w A01 = C273318u.A00(166);
    public final C273418w A02 = C273318u.A00(633);
    public final MailboxThreadSourceKey A03;
    public final Context A04;

    public C145506qo(Context context, FbUserSession fbUserSession, MailboxThreadSourceKey mailboxThreadSourceKey) {
        this.A00 = fbUserSession;
        this.A04 = context;
        this.A03 = mailboxThreadSourceKey;
    }
}
