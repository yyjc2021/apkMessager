package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.8ZQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8ZQ {
    public final C8ZR A00;

    public C8ZQ(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, AdminMessageCta adminMessageCta, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC165037nE interfaceC165037nE, String str, String str2) {
        if (!str.equals("AdminMessages")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C8ZR(context, c0x0, fbUserSession, interfaceC187048r6, adminMessageCta, threadKey, threadSummary, interfaceC165037nE, str2);
    }
}
