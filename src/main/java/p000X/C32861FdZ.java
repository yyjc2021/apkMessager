package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.FdZ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32861FdZ {
    public Context A00;
    public NavigationTrigger A01;

    public void A00(FbUserSession fbUserSession, Message message) {
        if (C0DB.A01(message.A18)) {
            return;
        }
        ((C5QQ) C1C7.A04(fbUserSession, 49653)).A0O(C5QV.A0L, message, this.A01, "thread_view");
    }
}
