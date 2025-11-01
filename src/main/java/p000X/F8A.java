package p000X;

import com.facebook.grouplinks.mca.MailboxGroupLinksJNI;
import com.facebook.msgorcapinnedmessages.mca.MailboxMSGOrcaPinnedMessagesJNI;
import com.facebook.pinnedthreads.mca.MailboxPinnedThreadsJNI;
import com.facebook.reverbfirstmessagetimestamp.mca.MailboxReverbFirstMessageTimestampJNI;
import com.facebook.securemessage.mca.MailboxSecureMessageJNI;
import com.facebook.thread.mca.MailboxThreadJNI;
import java.util.List;

/* loaded from: classes7.dex */
public final class F8A extends L7B {

    /* renamed from: $t */
    public final int f1739$t;

    public F8A(int i) {
        this.f1739$t = i;
    }

    @Override // p000X.L7B
    public List A01() {
        switch (this.f1739$t) {
            case 0:
                return MailboxGroupLinksJNI.getHeaderFields();
            case 1:
                return MailboxMSGOrcaPinnedMessagesJNI.getHeaderFields();
            case 2:
                return MailboxPinnedThreadsJNI.getHeaderFields();
            case 3:
                return MailboxReverbFirstMessageTimestampJNI.getHeaderFields();
            case 4:
                return MailboxSecureMessageJNI.getHeaderFields();
            case 5:
                return MailboxThreadJNI.getHeaderFields();
            default:
                return null;
        }
    }
}
