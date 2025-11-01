package p000X;

import com.facebook.broadcastflow.mca.MailboxBroadcastFlowJNI;
import com.facebook.messengerpsi.mca.MailboxMessengerPSIJNI;
import com.facebook.messengerrankingextension.mca.MailboxMessengerRankingExtensionJNI;
import com.facebook.replyreminder.mca.MailboxReplyReminderJNI;
import com.facebook.search.mca.MailboxSearchJNI;
import com.facebook.shim.mca.MailboxShimJNI;
import java.util.List;

/* renamed from: X.ECx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30204ECx extends L7B {

    /* renamed from: $t */
    public final int f1613$t;

    public C30204ECx(int i) {
        this.f1613$t = i;
    }

    @Override // p000X.L7B
    public List A01() {
        switch (this.f1613$t) {
            case 0:
                return MailboxBroadcastFlowJNI.getHeaderFields();
            case 1:
                return MailboxMessengerPSIJNI.getHeaderFields();
            case 2:
                return MailboxMessengerRankingExtensionJNI.getHeaderFields();
            case 3:
                return MailboxReplyReminderJNI.getHeaderFields();
            case 4:
                return MailboxSearchJNI.getHeaderFields();
            case 5:
                return MailboxShimJNI.getHeaderFields();
            default:
                return null;
        }
    }
}
