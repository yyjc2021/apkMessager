package p000X;

import com.facebook.advancedcryptotransportcorecrypto.mca.MailboxAdvancedCryptoTransportCoreCryptoJNI;
import com.facebook.cuckoo.mca.MailboxCuckooJNI;
import com.facebook.encryptedbackupsnetworkverification.mca.MailboxEncryptedBackupsNetworkVerificationJNI;
import com.facebook.forwarding.mca.MailboxForwardingJNI;
import com.facebook.graph.mca.MailboxGraphJNI;
import com.facebook.mediareceiverfetch.mca.MailboxMediaReceiverFetchJNI;
import com.facebook.memmediautils.mca.MailboxMEMMediaUtilsJNI;
import com.facebook.messagerequestssdk.mca.MailboxMessageRequestsSDKJNI;
import com.facebook.messengerencryptedbackups.mca.MailboxMessengerEncryptedBackupsJNI;
import com.facebook.polls.mca.MailboxPollsJNI;
import com.facebook.publicchats.mca.MailboxPublicChatsJNI;
import com.facebook.threadbans.mca.MailboxThreadBansJNI;
import com.facebook.translation.mca.MailboxTranslationJNI;
import java.util.List;

/* loaded from: classes11.dex */
public final class S0R extends L7B {

    /* renamed from: $t */
    public final int f3291$t;

    public S0R(int i) {
        this.f3291$t = i;
    }

    @Override // p000X.L7B
    public List A01() {
        switch (this.f3291$t) {
            case 0:
                return MailboxAdvancedCryptoTransportCoreCryptoJNI.getHeaderFields();
            case 1:
                return MailboxCuckooJNI.getHeaderFields();
            case 2:
                return MailboxEncryptedBackupsNetworkVerificationJNI.getHeaderFields();
            case 3:
                return MailboxForwardingJNI.getHeaderFields();
            case 4:
                return MailboxGraphJNI.getHeaderFields();
            case 5:
                return MailboxMediaReceiverFetchJNI.getHeaderFields();
            case 6:
                return MailboxMEMMediaUtilsJNI.getHeaderFields();
            case 7:
                return MailboxMessageRequestsSDKJNI.getHeaderFields();
            case 8:
                return MailboxMessengerEncryptedBackupsJNI.getHeaderFields();
            case 9:
                return MailboxPollsJNI.getHeaderFields();
            case 10:
                return MailboxPublicChatsJNI.getHeaderFields();
            case 11:
                return MailboxThreadBansJNI.getHeaderFields();
            case 12:
                return MailboxTranslationJNI.getHeaderFields();
            default:
                return null;
        }
    }
}
