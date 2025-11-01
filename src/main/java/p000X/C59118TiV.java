package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* renamed from: X.TiV */
/* loaded from: classes11.dex */
public final class C59118TiV implements MailboxCallback {

    /* renamed from: $t */
    public final int f3407$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    public C59118TiV(int i, long j, Object obj, Object obj2) {
        this.f3407$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        C56231Ryf c56231RyfA00;
        String str;
        String str2;
        Mailbox mailbox2;
        MailboxFutureImpl mailboxFutureImpl2;
        int i;
        boolean z;
        C56231Ryf c56231RyfA002;
        String str3;
        String str4;
        int i2;
        Mailbox mailbox3;
        MailboxFutureImpl mailboxFutureImpl3;
        MailboxNullable mailboxNullableA0R2;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str5;
        String str6;
        switch (this.f3407$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56231RyfA00 = C56231Ryf.A00(this, 5);
                str = "MCAMailboxAdvancedCryptoTransport";
                str2 = "SecureMessageFetchTotalPeerDeviceChangeAlertCount";
                L7B l7b = C1XD.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 1, str, str2, c56231RyfA00);
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56231RyfA00 = C56231Ryf.A00(this, 9);
                str = "MCAMailboxAdvancedCryptoTransport";
                str2 = "ActFetchThreadCallAdmins";
                L7B l7b2 = C1XD.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 1, str, str2, c56231RyfA00);
                break;
            case 2:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R2 = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 16);
                str5 = "MCAMailboxAttachments";
                str6 = "MediaAttachmentRangeInfo";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, mailboxNullableA0R2, 0, 0, str5, str6, dbConnectionResolutionCallbackA00);
                break;
            case 3:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c56231RyfA002 = C56231Ryf.A00(this, 27);
                str3 = "MCAMailboxBusinessInbox";
                str4 = "InsertThreadPersistentIcebreakers";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, str3, str4, c56231RyfA002);
                break;
            case 4:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c56231RyfA002 = C56231Ryf.A00(this, 28);
                str3 = "MCAMailboxBusinessInbox";
                str4 = "OptimisticallyDeleteBusinessSavedReplies";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, str3, str4, c56231RyfA002);
                break;
            case 5:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c56231RyfA002 = C56231Ryf.A00(this, 55);
                str3 = "MCAMailboxCommunity";
                str4 = "FetchPollDetails";
                i2 = 1;
                L7B l7b3 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, str3, str4, c56231RyfA002);
                break;
            case 6:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c56231RyfA002 = C56231Ryf.A00(this, 80);
                str3 = "MCAMailboxCommunity";
                str4 = "UpdateHasSeenDisablingAlert";
                i2 = 1;
                L7B l7b32 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, str3, str4, c56231RyfA002);
                break;
            case 7:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R2 = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 123);
                str5 = "MCAMailboxCutover";
                str6 = "CutoverFetchOpenThreadIdFromThreadPk";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, mailboxNullableA0R2, 0, 0, str5, str6, dbConnectionResolutionCallbackA00);
                break;
            case 8:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c56231RyfA002 = C56231Ryf.A00(this, 159);
                str3 = "MCAMailboxJewelNotification";
                str4 = "MarkJewelNotificationAsInvalid";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, str3, str4, c56231RyfA002);
                break;
            case 9:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c56231RyfA002 = C56231Ryf.A00(this, 161);
                str3 = "MCAMailboxJewelNotification";
                str4 = "MarkJewelNotificationAsRead";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, str3, str4, c56231RyfA002);
                break;
            case 10:
                Sg8 sg8 = (Sg8) obj;
                String str7 = sg8.A01;
                if (sg8.A02 && str7 != null) {
                    long j = this.A00;
                    InterfaceC164947n1 interfaceC164947n1 = (InterfaceC164947n1) this.A02;
                    if (interfaceC164947n1 != null) {
                        interfaceC164947n1.markerPoint((int) j, "metadata_eb_query_end");
                    }
                    ((C22I) this.A01).A05(str7);
                    break;
                } else {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("EB restore failed: error: ");
                    long j2 = this.A00;
                    sbA0k.append(j2);
                    sbA0k.append(", ");
                    C18960nH.A0E("[MP] MediaEncryptedBackupHandler", AnonymousClass001.A0b(sg8.A00, sbA0k));
                    InterfaceC164947n1 interfaceC164947n12 = (InterfaceC164947n1) this.A02;
                    if (interfaceC164947n12 != null) {
                        interfaceC164947n12.markerPoint((int) j2, AbstractC93724aA.A00(1386));
                    }
                    ((C22I) this.A01).A03();
                    break;
                }
            case 11:
                Sg7 sg7 = (Sg7) obj;
                if (sg7 != null) {
                    boolean z2 = sg7.A02;
                    if (sg7.A01) {
                        C22K c22k = (C22K) this.A02;
                        if (!z2) {
                            C22I c22iA00 = C22I.A00();
                            ((C99364kY) C273418w.A0D(c22k.A01)).A00().addResultCallback(new C56234Ryi(c22iA00, c22k, 14));
                            c22iA00.A04(new C58821TdF(c22k, (Integer) this.A01, this.A00));
                            break;
                        } else {
                            C22K.A00(c22k).A02();
                            break;
                        }
                    }
                }
                C22K.A00((C22K) this.A02).A06("TRIGGER_EXPIRATION_STATUS_QUERY_THREW_FAIL_WHILE_ENABLING");
                break;
            default:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R2 = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                str5 = "MCAMailboxSharedAlbum";
                str6 = "GetSharedAlbumCountByThreadKey";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, mailboxNullableA0R2, 0, 0, str5, str6, dbConnectionResolutionCallbackA00);
                break;
        }
    }

    public C59118TiV(C1XD c1xd, MailboxFutureImpl mailboxFutureImpl, int i, long j) {
        this.f3407$t = i;
        this.A01 = c1xd;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
    }

    public C59118TiV(C9Sv c9Sv, MailboxFutureImpl mailboxFutureImpl, int i, long j) {
        this.f3407$t = i;
        this.A01 = c9Sv;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
    }
}
