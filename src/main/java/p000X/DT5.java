package p000X;

import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.broadcastchats.join.DiscoverablePublicBroadcastChatJoinNuxFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class DT5 implements MailboxCallback {

    /* renamed from: $t */
    public final int f1335$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public DT5(Object obj, Object obj2, String str, int i, long j) {
        this.f1335$t = i;
        this.A01 = obj2;
        this.A03 = str;
        this.A02 = obj;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Object obj2;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object c27256CrU;
        C22420AlK c22420AlKA01;
        String str;
        String str2;
        int i2;
        switch (this.f1335$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                c27256CrU = false;
                c22420AlKA01 = C22420AlK.A01(this, 9);
                str = "MCAMailboxCommunity";
                str2 = "CreateCommunityChannelCategory";
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                c27256CrU = false;
                c22420AlKA01 = C22420AlK.A01(this, 21);
                str = "MCAMailboxCommunity";
                str2 = "UpdateCommunityDescription";
                break;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                c27256CrU = false;
                c22420AlKA01 = C22420AlK.A01(this, 22);
                str = "MCAMailboxCommunity";
                str2 = "UpdateCommunityName";
                break;
            case 3:
                final C22483AmN c22483AmN = (C22483AmN) this.A01;
                final long j = this.A00;
                final String str3 = this.A03;
                final Boolean bool = (Boolean) this.A02;
                if (AnonymousClass001.A1U(obj)) {
                    C118315hS c118315hSA0e = AbstractC22359AkK.A0e();
                    FriendsTabFragment friendsTabFragment = c22483AmN.A00;
                    c118315hSA0e.A0C(CO7.A0P, friendsTabFragment.A03, Long.valueOf(j), AbstractC50862Ofx.A00(111), "HIGHLIGHTS_TAB");
                    ((Executor) friendsTabFragment.A18.get()).execute(new Runnable() { // from class: X.Dhn
                        public static final String __redex_internal_original_name = "FriendsTabFragment$13$$ExternalSyntheticLambda1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C22483AmN c22483AmN2 = c22483AmN;
                            long j2 = j;
                            String str4 = str3;
                            Boolean bool2 = bool;
                            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03(AbstractC93724aA.A00(48));
                            ThreadKey threadKeyA07 = ThreadKey.A07(j2);
                            FriendsTabFragment friendsTabFragment2 = c22483AmN2.A00;
                            if (friendsTabFragment2.mListener != null) {
                                if (friendsTabFragment2.getContext() != null) {
                                    C0X0 c0x0 = friendsTabFragment2.mFragmentManager;
                                    C27777D3q c27777D3q = DiscoverablePublicBroadcastChatJoinNuxFragment.A02;
                                    C27777D3q.A00(c0x0);
                                }
                                friendsTabFragment2.mListener.CIS(threadKeyA07, navigationTriggerA03, bool2, str4);
                            }
                        }
                    });
                    return;
                }
                return;
            case 4:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (obj2 = mailboxNullable.value) == null) {
                    return;
                }
                String str4 = this.A03;
                EnumC26012CNm enumC26012CNm = (EnumC26012CNm) this.A02;
                long j2 = this.A00;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_customthreads_picker_save");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("picker_location", str4);
                    AbstractC22354AkF.A19(c62112rgA0A);
                    c62112rgA0A.A7f("thread_key", obj2.toString());
                    c62112rgA0A.A5q(enumC26012CNm, "theme_type");
                    c62112rgA0A.A7f("new_theme_color", String.valueOf(j2));
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                c27256CrU = new C27256CrU();
                c22420AlKA01 = C22420AlK.A01(this, 85);
                str = "MCAMailboxPushNotifications";
                str2 = "FetchDisplayedNotification";
                i = 0;
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, c27256CrU, i, i2, str, str2, c22420AlKA01);
        }
        i2 = 1;
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, c27256CrU, i, i2, str, str2, c22420AlKA01);
    }
}
