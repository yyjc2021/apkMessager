package p000X;

import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.contactsharesettings.mca.MailboxContactShareSettingsJNI;
import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.encryptedbackupsonmaindb_for_internal_use_only.mca.MailboxEncryptedBackupsOnMainDb_FOR_INTERNAL_USE_ONLYJNI;
import com.facebook.highlightstab.mca.MailboxHighlightsTabJNI;
import com.facebook.localstoragemanagement.mca.MailboxLocalStorageManagementJNI;
import com.facebook.orca.mca.MailboxOrcaJNI;
import com.facebook.orcaslim.mca.MailboxOrcaSlimJNI;
import com.facebook.p099qp.mca.MailboxQPJNI;
import com.facebook.status.mca.MailboxStatusJNI;
import com.facebook.stories.mca.MailboxStoriesJNI;
import com.facebook.tam.mca.MailboxTamJNI;
import java.util.List;

/* renamed from: X.2sC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62422sC extends L7B {

    /* renamed from: $t */
    public final int f162$t;

    public C62422sC(int i) {
        this.f162$t = i;
    }

    @Override // p000X.L7B
    public List A01() {
        switch (this.f162$t) {
            case 0:
                return MailboxAdvancedCryptoTransportJNI.getHeaderFields();
            case 1:
                return MailboxCommunityJNI.getHeaderFields();
            case 2:
                return MailboxContactShareSettingsJNI.getHeaderFields();
            case 3:
                return MailboxCoreJNI.getHeaderFields();
            case 4:
                return MailboxEncryptedBackupsJNI.getHeaderFields();
            case 5:
                return MailboxEncryptedBackupsOnMainDb_FOR_INTERNAL_USE_ONLYJNI.getHeaderFields();
            case 6:
                return MailboxHighlightsTabJNI.getHeaderFields();
            case 7:
                return MailboxLocalStorageManagementJNI.getHeaderFields();
            case 8:
                return MailboxOrcaJNI.getHeaderFields();
            case 9:
                return MailboxOrcaSlimJNI.getHeaderFields();
            case 10:
                return MailboxQPJNI.getHeaderFields();
            case 11:
                return MailboxStatusJNI.getHeaderFields();
            case 12:
                return MailboxStoriesJNI.getHeaderFields();
            case 13:
                return MailboxTamJNI.getHeaderFields();
            default:
                return null;
        }
    }
}
