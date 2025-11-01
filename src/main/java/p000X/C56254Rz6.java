package p000X;

import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.analyticslogging.mca.MailboxAnalyticsLoggingJNI;
import com.facebook.messagerequest.mca.MailboxMessageRequestJNI;
import com.facebook.secureauthplatformpake.mca.MailboxSecureAuthPlatformPakeJNI;
import java.util.List;

/* renamed from: X.Rz6, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56254Rz6 extends L7B {

    /* renamed from: $t */
    public final int f3272$t;

    public C56254Rz6(int i) {
        this.f3272$t = i;
    }

    @Override // p000X.L7B
    public List A01() {
        switch (this.f3272$t) {
            case 0:
                return MailboxAdvancedCryptoTransportDiskManagerJNI.getHeaderFields();
            case 1:
                return MailboxAnalyticsLoggingJNI.getHeaderFields();
            case 2:
                return MailboxMessageRequestJNI.getHeaderFields();
            case 3:
                return MailboxSecureAuthPlatformPakeJNI.getHeaderFields();
            default:
                return null;
        }
    }
}
