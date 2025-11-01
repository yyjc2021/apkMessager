package p000X;

import com.facebook.msys.cql.dataclasses.ReadOnlyMessageMetadataDataclassAdapter;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDK$MediaSendOptions;
import com.facebook.sdk.mca.MailboxSDK$MentionsParams;
import com.facebook.sdk.mca.MailboxSDK$Reply;
import com.facebook.sdk.mca.MailboxSDKJNI;
import java.util.List;

/* loaded from: classes7.dex */
public final class EEU implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC113135Si A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ C1070751e A03;
    public final /* synthetic */ LoggingOption A04;
    public final /* synthetic */ MailboxSDK$MediaSendOptions A05;
    public final /* synthetic */ MailboxSDK$MentionsParams A06;
    public final /* synthetic */ MailboxSDK$Reply A07;
    public final /* synthetic */ C877146l A08;
    public final /* synthetic */ Number A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ List A0D;
    public final /* synthetic */ List A0E;
    public final /* synthetic */ List A0F;
    public final /* synthetic */ List A0G;
    public final /* synthetic */ List A0H;
    public final /* synthetic */ List A0I;
    public final /* synthetic */ List A0J;
    public final /* synthetic */ List A0K;
    public final /* synthetic */ List A0L;

    public EEU(InterfaceC113135Si interfaceC113135Si, MailboxFutureImpl mailboxFutureImpl, C1070751e c1070751e, LoggingOption loggingOption, MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions, MailboxSDK$MentionsParams mailboxSDK$MentionsParams, MailboxSDK$Reply mailboxSDK$Reply, C877146l c877146l, Number number, String str, String str2, String str3, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, int i) {
        this.A08 = c877146l;
        this.A00 = i;
        this.A02 = mailboxFutureImpl;
        this.A03 = c1070751e;
        this.A0C = str;
        this.A0B = str2;
        this.A0F = list;
        this.A0G = list2;
        this.A0E = list3;
        this.A0L = list4;
        this.A0D = list5;
        this.A0I = list6;
        this.A0J = list7;
        this.A0H = list8;
        this.A0K = list9;
        this.A05 = mailboxSDK$MediaSendOptions;
        this.A07 = mailboxSDK$Reply;
        this.A04 = loggingOption;
        this.A01 = interfaceC113135Si;
        this.A09 = number;
        this.A06 = mailboxSDK$MentionsParams;
        this.A0A = str3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        L7B l7b = C877146l.A00;
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(l7b, this.A02, mailbox);
        String strA1G = ECF.A1G(l7b, 25);
        NotificationScope notificationScopeA01 = mailbox.getSessionedNotificationCenterCallbackManager().A01(new ECO(strA1G, this, 16), strA1G, 1);
        this.A03.setNotification(strA1G, notificationScopeA01);
        MailboxSDKJNI.dispatchVOOOOOOOOOOOOOOOOOOOOOOO(1, mailbox, this.A0C, this.A0B, this.A0F, null, this.A0G, this.A0E, this.A0L, this.A0D, this.A0I, this.A0J, this.A0H, this.A0K, this.A05, this.A07, this.A04, ReadOnlyMessageMetadataDataclassAdapter.INSTANCE.toNullableRawObject(this.A01), null, this.A09, this.A06, this.A0A, notificationScopeA01, notificationScopeListenForTaskCompletion);
    }
}
