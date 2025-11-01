package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.plugins.notifications.unwatchedreplyreminder.pushhandler.UnwatchedReplyReminderNotificationPushDataHandlerImpl;
import com.facebook.messaging.notify.replyreminder.model.MessengerE2EEUnopenedXmaReminderNotification;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.push.constants.PushProperty;
import com.facebook.simplejni.NativeHolder;
import com.facebook.threadsubscriptions.mca.MailboxThreadSubscriptionsJNI;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GxF implements MailboxCallback {

    /* renamed from: $t */
    public final int f1976$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    @NeverInline
    public GxF(Object obj, Object obj2, Object obj3, String str, int i, long j) {
        this.f1976$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A00 = j;
        this.A04 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0152  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Integer numValueOf;
        String strA00;
        Object obj2;
        ECS ecs;
        Long lValueOf;
        switch (this.f1976$t) {
            case 0:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, ECF.A0x(null), 0, 1, null, (PrivacyContext) this.A03, "MCAMailboxAdvancedCryptoStaging", "UpsertAdvancedCryptoTransportContact", ECV.A02(this, 2));
                break;
            case 1:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, false, 0, 1, null, (PrivacyContext) this.A03, "MCAMailboxIgnoreMessages", "OptimisticIgnoreMessage", ECV.A02(this, 100));
                break;
            case 2:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable != null && (obj2 = mailboxNullable.value) != null) {
                    long j = this.A00;
                    EnumC26012CNm enumC26012CNm = (EnumC26012CNm) this.A02;
                    ThreadKey threadKey = (ThreadKey) this.A03;
                    String str = this.A04;
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_customthreads_picker_preview");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("new_theme_color", String.valueOf(j));
                        c62112rgA0A.A7f("picker_type", "chat_colors_picker");
                        c62112rgA0A.A5q(enumC26012CNm, "theme_type");
                        AbstractC22361AkM.A18(c62112rgA0A, threadKey);
                        c62112rgA0A.A7f("thread_key", obj2.toString());
                        c62112rgA0A.A7f("picker_location", str);
                        c62112rgA0A.Beo();
                        break;
                    }
                }
                break;
            case 3:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                if (mailboxNullable2 != null && (ecs = (ECS) mailboxNullable2.value) != null && (lValueOf = Long.valueOf(ecs.mResultSet.getLong(0, 0))) != null) {
                    C33834Fwa c33834Fwa = (C33834Fwa) this.A02;
                    long jA0x = ((ThreadKey) this.A03).A0x();
                    Map map = c33834Fwa.A00;
                    if (map.size() > 50) {
                        C18960nH.A0N("SendAttemptThreadCache", "too much data for send attempt thread cache, count: %d", AnonymousClass001.A1Z(map.size()));
                    }
                    map.put(Long.valueOf(jA0x), lValueOf);
                    AbstractC33199Fla.A00(lValueOf, this.A04, this.A00);
                    break;
                }
                break;
            case 4:
                G32 g32 = (G32) obj;
                C24750yX.A0G(g32, 0);
                String str2 = g32.A03;
                String str3 = g32.A02;
                Number number = g32.A00;
                if (number != null) {
                    int iIntValue = number.intValue();
                    numValueOf = Integer.valueOf(iIntValue);
                    if (numValueOf == null || iIntValue == 0) {
                    }
                    strA00 = AbstractC33225Fm1.A00(numValueOf);
                    if (strA00 == null) {
                        strA00 = "invalid_payload";
                    }
                    ((C5JT) C273418w.A0D(((UnwatchedReplyReminderNotificationPushDataHandlerImpl) this.A03).A02)).A06((ThreadKey) this.A02, strA00, this.A04, "unopened", ((PushProperty) this.A01).A0C, null);
                    break;
                } else {
                    numValueOf = null;
                }
                if (str2 != null && str3 != null) {
                    ThreadKey threadKey2 = (ThreadKey) this.A02;
                    String strValueOf = String.valueOf(this.A00);
                    String str4 = this.A04;
                    PushProperty pushProperty = (PushProperty) this.A01;
                    AbstractC22361AkM.A0y(3, threadKey2, strValueOf, str4);
                    MessengerE2EEUnopenedXmaReminderNotification messengerE2EEUnopenedXmaReminderNotification = new MessengerE2EEUnopenedXmaReminderNotification(EnumC83273tb.A3D, pushProperty);
                    messengerE2EEUnopenedXmaReminderNotification.A06 = str2;
                    messengerE2EEUnopenedXmaReminderNotification.A03 = str3;
                    messengerE2EEUnopenedXmaReminderNotification.A00 = threadKey2;
                    messengerE2EEUnopenedXmaReminderNotification.A02 = strValueOf;
                    messengerE2EEUnopenedXmaReminderNotification.A05 = str4;
                    messengerE2EEUnopenedXmaReminderNotification.A01 = pushProperty;
                    messengerE2EEUnopenedXmaReminderNotification.A08 = false;
                    messengerE2EEUnopenedXmaReminderNotification.A04 = "unopened";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Map mapA0x = C18O.A0x("reply_reminder_type", "unopened");
                    Map mapA10 = messengerE2EEUnopenedXmaReminderNotification.A07;
                    if (mapA10 == null) {
                        mapA10 = C18N.A10();
                        messengerE2EEUnopenedXmaReminderNotification.A07 = mapA10;
                    }
                    ArrayList arrayListA11 = ECH.A11(mapA0x);
                    Iterator itA12 = AnonymousClass001.A12(mapA0x);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        arrayListA11.add(mapA10.put(entryA13.getKey(), entryA13.getValue()));
                    }
                    ECH.A1A(((UnwatchedReplyReminderNotificationPushDataHandlerImpl) this.A03).A00, messengerE2EEUnopenedXmaReminderNotification);
                    break;
                }
                strA00 = AbstractC33225Fm1.A00(numValueOf);
                if (strA00 == null) {
                }
                ((C5JT) C273418w.A0D(((UnwatchedReplyReminderNotificationPushDataHandlerImpl) this.A03).A02)).A06((ThreadKey) this.A02, strA00, this.A04, "unopened", ((PushProperty) this.A01).A0C, null);
            case 5:
                NativeHolder nativeHolder = (NativeHolder) MailboxThreadSubscriptionsJNI.dispatchOJOOO(2, this.A00, obj, this.A04, ECr.A00(this, 121));
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A03;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
        }
    }
}
