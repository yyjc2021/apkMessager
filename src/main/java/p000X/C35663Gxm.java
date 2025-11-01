package p000X;

import com.facebook.msys.cql.dataclasses.ReadOnlyMessageMetadataDataclassAdapter;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxSDKVideoAttachment;
import com.facebook.msys.mca.MailboxSDKVideoAttachmentMessageOptionalParams;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDK$MediaSendOptions;
import com.facebook.sdk.mca.MailboxSDK$Reply;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.Gxm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35663Gxm implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC113135Si A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ C1070751e A03;
    public final /* synthetic */ MailboxSDKVideoAttachment A04;
    public final /* synthetic */ MailboxSDKVideoAttachmentMessageOptionalParams A05;
    public final /* synthetic */ LoggingOption A06;
    public final /* synthetic */ MailboxSDK$MediaSendOptions A07;
    public final /* synthetic */ MailboxSDK$Reply A08;
    public final /* synthetic */ C877146l A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;

    public C35663Gxm(InterfaceC113135Si interfaceC113135Si, MailboxFutureImpl mailboxFutureImpl, C1070751e c1070751e, MailboxSDKVideoAttachment mailboxSDKVideoAttachment, MailboxSDKVideoAttachmentMessageOptionalParams mailboxSDKVideoAttachmentMessageOptionalParams, LoggingOption loggingOption, MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions, MailboxSDK$Reply mailboxSDK$Reply, C877146l c877146l, String str, String str2, int i) {
        this.A09 = c877146l;
        this.A00 = i;
        this.A02 = mailboxFutureImpl;
        this.A03 = c1070751e;
        this.A0B = str;
        this.A04 = mailboxSDKVideoAttachment;
        this.A05 = mailboxSDKVideoAttachmentMessageOptionalParams;
        this.A07 = mailboxSDK$MediaSendOptions;
        this.A08 = mailboxSDK$Reply;
        this.A06 = loggingOption;
        this.A01 = interfaceC113135Si;
        this.A0A = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        L7B l7b = C877146l.A00;
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(l7b, this.A02, mailbox);
        String strA1G = ECF.A1G(l7b, 25);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 17);
        this.A03.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVOOOOOOOOOOOO(3, mailbox, this.A0B, this.A04, this.A05, this.A07, this.A08, this.A06, ReadOnlyMessageMetadataDataclassAdapter.INSTANCE.toNullableRawObject(this.A01), null, this.A0A, notificationScopeA00, notificationScopeListenForTaskCompletion);
    }
}
