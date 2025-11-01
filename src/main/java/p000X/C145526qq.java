package p000X;

import android.content.Context;
import com.facebook.activation.otms.model.OTMSContextualEntrypoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;

/* renamed from: X.6qq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145526qq extends AnonymousClass798 {
    public final Context A00;
    public final OTMSContextualEntrypoint A01;
    public final FbUserSession A02;
    public final MailboxThreadSourceKey A03;

    public C145526qq(Context context, OTMSContextualEntrypoint oTMSContextualEntrypoint, FbUserSession fbUserSession, MailboxThreadSourceKey mailboxThreadSourceKey) {
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A03 = mailboxThreadSourceKey;
        this.A01 = oTMSContextualEntrypoint;
    }
}
