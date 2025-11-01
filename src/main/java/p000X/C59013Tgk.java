package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.Tgk */
/* loaded from: classes11.dex */
public final class C59013Tgk implements MailboxCallback {

    /* renamed from: $t */
    public final int f3380$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C59013Tgk(Object obj, Object obj2, String str, int i, long j) {
        this.f3380$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
        this.A03 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        int i2;
        int i3 = this.f3380$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
        switch (i3) {
            case 0:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 22);
                str = "MCAMailboxBloksXMA";
                str2 = "RefreshBloksXMA";
                break;
            case 1:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 105);
                str = "MCAMailboxCore";
                str2 = "MessagePointQuery";
                i2 = 1;
                L7B l7b = C2S9.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
            case 2:
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 17);
                L7B l7b2 = C56308S0a.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, "MCAMailboxMediaReceiverFetch", "MediaReceiverFetchTransportFetchStatus", c56229RydA00);
                return;
            case 3:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 64);
                str = "MCAMailboxPublicChats";
                str2 = "HideBroadcastChannelFromPersonalInbox";
                i2 = 1;
                L7B l7b3 = SJ0.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
            case 4:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, MinidumpReader.MODULE_FULL_SIZE);
                str = "MCAMailboxSharedAlbum";
                str2 = "GetSharedAlbumContributions";
                break;
            case 5:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 109);
                str = "MCAMailboxSharedAlbum";
                str2 = "GetSharedAlbums";
                break;
            default:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 40);
                str = "MCAMailboxTranslation";
                str2 = "UpdateTranslationInfo";
                i2 = 1;
                L7B l7b4 = C56584SIy.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
        }
        i2 = 1;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
    }
}
