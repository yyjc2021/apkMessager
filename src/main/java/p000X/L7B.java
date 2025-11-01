package p000X;

import com.facebook.avatarartifacto.mca.MailboxAvatarArtifactoJNI;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.databaseredactor.mca.MailboxDatabaseRedactorJNI;
import com.facebook.lightweightchannelcheck.mca.MailboxLightweightChannelCheckJNI;
import com.facebook.loadgeneratorproxy.mca.MailboxLoadGeneratorProxyJNI;
import com.facebook.minospushnotification.mca.MailboxMinosPushNotificationJNI;
import com.facebook.msgpinnedmessages.mca.MailboxMSGPinnedMessagesJNI;
import com.facebook.payments.mca.MailboxPaymentsJNI;
import com.facebook.reactionv2.mca.MailboxReactionV2JNI;
import com.facebook.reportingsdk.mca.MailboxReportingSDKJNI;
import com.facebook.threaddetails.mca.MailboxThreadDetailsJNI;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class L7B {
    public List A00 = null;

    public Object A00(int i) {
        synchronized (this) {
            if (this.A00 == null) {
                this.A00 = A01();
            }
        }
        boolean z = i < this.A00.size();
        Integer numValueOf = Integer.valueOf(i);
        List list = this.A00;
        Object[] objArr = {numValueOf, list};
        if (!z) {
            throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("Failed to find index %d in headerFields (%s)", objArr));
        }
        Object obj = list.get(i);
        if (obj != null) {
            return obj;
        }
        AnonymousClass066.A00(obj);
        throw C0RU.createAndThrow();
    }

    public List A01() {
        switch (((LAE) this).f2677$t) {
            case 0:
                return MailboxAvatarArtifactoJNI.getHeaderFields();
            case 1:
                return MailboxDatabaseRedactorJNI.getHeaderFields();
            case 2:
                return MailboxLightweightChannelCheckJNI.getHeaderFields();
            case 3:
                return MailboxLoadGeneratorProxyJNI.getHeaderFields();
            case 4:
                return MailboxMinosPushNotificationJNI.getHeaderFields();
            case 5:
                return MailboxMSGPinnedMessagesJNI.getHeaderFields();
            case 6:
                return MailboxPaymentsJNI.getHeaderFields();
            case 7:
                return MailboxReactionV2JNI.getHeaderFields();
            case 8:
                return MailboxReportingSDKJNI.getHeaderFields();
            case 9:
                return MailboxThreadDetailsJNI.getHeaderFields();
            default:
                return null;
        }
    }
}
