package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.sdk.mca.MailboxSDKJNI;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class EDH implements MailboxCallback {

    /* renamed from: $t */
    public final int f1621$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public EDH(int i, int i2, Object obj, Object obj2) {
        this.f1621$t = i2;
        this.A00 = i;
        this.A01 = obj;
        this.A02 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String str;
        Object next;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        L7S l7s;
        String strA00;
        String str2;
        int i2;
        switch (this.f1621$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                l7s = new L7S(this, 27);
                strA00 = AbstractC56223RyW.A00(75);
                str2 = "OptimisticDeletePendingFolderFromInbox";
                i2 = 1;
                L7B l7b = C122585pq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, strA00, str2, l7s);
            case 1:
                C5XS c5xs = (C5XS) obj;
                C24750yX.A0G(c5xs, 0);
                int i3 = this.A00;
                if (i3 == 3) {
                    str = "messenger_impression_event";
                } else if (i3 == 4) {
                    str = "messenger_click_event";
                } else if (i3 == 5) {
                    str = "messenger_send_event";
                } else if (i3 == 8) {
                    str = "messenger_rtc_event";
                } else if (i3 == 15) {
                    str = "messenger_good_click_event";
                } else if (i3 == 29) {
                    str = "messenger_fb_event";
                } else if (i3 == 21) {
                    str = "messenger_bcf_send_event";
                } else if (i3 == 22) {
                    str = "messenger_bcf_impression_event";
                } else if (i3 == 1000) {
                    str = "messenger_impression_event_dev1";
                } else if (i3 != 1001) {
                    switch (i3) {
                        case 25:
                            str = "messenger_search_click_unified_event";
                            break;
                        case 26:
                            str = "messenger_search_impression_unified_event";
                            break;
                        case 27:
                            str = "messenger_receive_event";
                            break;
                        default:
                            str = "unknown_event";
                            break;
                    }
                } else {
                    str = "messenger_impression_event_dev2";
                }
                String strValueOf = String.valueOf(str);
                String str3 = c5xs.A00;
                C5XT c5xt = (C5XT) ((C273418w) this.A02).A00.get();
                if (str3 != null) {
                    C5XT.A01(C5XU.MLDW_LOGGER_STATS, c5xt, "mldw logger error");
                    return;
                }
                String strA0Z = AbstractC10760Rg.A0Z(strValueOf, "_saved");
                C24750yX.A0G(strA0Z, 1);
                C5XT.A00(C5XU.MLDW_LOGGER_STATS, c5xt, null, null, null, strA0Z);
                return;
            case 2:
                C200669fY c200669fY = (C200669fY) obj;
                C32279F9e c32279F9e = c200669fY.A02;
                if (c32279F9e != null) {
                    Function1 function1 = (Function1) this.A01;
                    Number number = c200669fY.A03;
                    int i4 = this.A00;
                    ThreadThemeInfo threadThemeInfoA01 = null;
                    if (C18N.A04(c32279F9e) > 0) {
                        Iterator it = AbstractC22359AkK.A14(c32279F9e).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                int iA01 = AnonymousClass001.A01(next);
                                if (c32279F9e.mResultSet.getInteger(iA01, 8) == i4) {
                                    long j = c32279F9e.mResultSet.getLong(iA01, 7);
                                    if (!(number instanceof Long) || j != number.longValue()) {
                                    }
                                }
                            } else {
                                next = null;
                            }
                        }
                        Number number2 = (Number) next;
                        if (number2 != null) {
                            threadThemeInfoA01 = AbstractC114135Xg.A01((C0C9) C272118f.A01(284), c32279F9e, number2.intValue());
                        }
                    }
                    function1.invoke(threadThemeInfoA01);
                    return;
                }
                return;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                l7s = new L7S(this, 43);
                strA00 = "MCAMailboxParentThreadUtil";
                str2 = "UpdateParentThreadReadState";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, strA00, str2, l7s);
            case 4:
                AbstractC1070851f.A06(this.A00);
                MailboxSDKJNI.dispatchVO(23, obj);
                ((MailboxObservableImpl) this.A02).setResult(null);
                return;
            case 5:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                l7s = new L7S(this, 60);
                strA00 = "MCAMailboxSearch";
                str2 = "ClearSearchTables";
                i2 = 1;
                L7B l7b2 = C1070651d.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, strA00, str2, l7s);
            case 6:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                l7s = new L7S(this, 71);
                strA00 = "MCAMailboxTam";
                str2 = "TamClientErrorNotificationsRemoveOld";
                break;
            default:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                l7s = new L7S(this, 78);
                strA00 = "MCAMailboxTam";
                str2 = "TamTransportRescheduleSecretConversationLoggingTaskIfNeeded";
                break;
        }
        i2 = 1;
        L7B l7b3 = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, strA00, str2, l7s);
    }

    public EDH(C1070751e c1070751e, C37781kC c37781kC, int i, int i2) {
        this.f1621$t = i2;
        this.A01 = c37781kC;
        this.A00 = i;
        this.A02 = c1070751e;
    }
}
