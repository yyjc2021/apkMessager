package p000X;

import android.util.Log;
import com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox;
import com.facebook.msys.config.infranosqlite.MsysInfraNoSqliteObjectHolder;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.AppStateHandler;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mcs.SyncHandler;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.2vc */
/* loaded from: classes2.dex */
public final class C64252vc implements MailboxCallback {

    /* renamed from: $t */
    public final int f267$t;
    public final Object A00;

    @NeverInline
    public C64252vc(Object obj, int i) {
        this.f267$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ECS ecs;
        final Mailbox mailbox;
        MessengerPerUserMsysMailbox messengerPerUserMsysMailbox;
        boolean z;
        ?? r3;
        AbstractRunnableC50869Og6 abstractRunnableC50869Og6;
        C22B c22b;
        InterfaceC76223ei interfaceC76223ei;
        switch (this.f267$t) {
            case 0:
                if (((MailboxNullable) obj).value == null || (interfaceC76223ei = (c22b = (C22B) this.A00).A00) == null) {
                    return;
                }
                C4GJ mailboxProvider = c22b.A04.getMailboxProvider();
                if (mailboxProvider == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                mailboxProvider.A09(new C22366AkS(interfaceC76223ei, 8));
                return;
            case 1:
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) obj;
                C65T c65t = (C65T) this.A00;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) c65t.A04.getAndSet(mailboxObservableImpl);
                if (abstractC89134Dp != null) {
                    abstractC89134Dp.DGk();
                }
                mailboxObservableImpl.addResultCallback(new L8H(c65t, 18));
                return;
            case 2:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                Map mapA0D = null;
                if (mailboxNullable != null && (ecs = (ECS) mailboxNullable.value) != null && C18N.A04(ecs) != 0) {
                    mapA0D = C05A.A0D(C18N.A17("ENTITY_ID", String.valueOf(ecs.mResultSet.getLong(0, 0))), C18N.A17("ENTITY_TYPE", String.valueOf(ecs.mResultSet.getInteger(0, 1))));
                }
                ((AbstractC62992t9) this.A00).set(mapA0D);
                return;
            case 3:
                mailbox = (Mailbox) obj;
                Preconditions.checkNotNull(mailbox);
                Execution.executeOnMainContext(new C2VN(mailbox), 0, 0L, true);
                messengerPerUserMsysMailbox = (MessengerPerUserMsysMailbox) this.A00;
                break;
            case 4:
                mailbox = (Mailbox) obj;
                messengerPerUserMsysMailbox = (MessengerPerUserMsysMailbox) this.A00;
                Preconditions.checkNotNull(mailbox);
                break;
            default:
                Number number = (Number) obj;
                C24750yX.A0G(number, 0);
                RunnableC1511671o runnableC1511671o = (RunnableC1511671o) this.A00;
                number.intValue();
                if (number.equals(1)) {
                    InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("typing_indicator_error", 752367262);
                    interfaceC09250JqACl.A8c("TAG", "SdkTypingIndicatorChatStatePluginSpec");
                    interfaceC09250JqACl.A8d("isTyping", runnableC1511671o.A00);
                    interfaceC09250JqACl.report();
                    return;
                }
                return;
        }
        synchronized (messengerPerUserMsysMailbox) {
            z = messengerPerUserMsysMailbox.A0G;
        }
        C2VK c2vk = (C2VK) messengerPerUserMsysMailbox.A05.get();
        if (z) {
            C2VK.A00(c2vk, "[app_state]: backgrounded");
            r3 = 0;
            final AccountSession accountSession = mailbox.getAccountSession();
            abstractRunnableC50869Og6 = new AbstractRunnableC50869Og6() { // from class: X.5YI
                public static final String __redex_internal_original_name = "MsysAppStateHandler$4";

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("getSyncHandlerToNotifyEnterAppBackground");
                }

                @Override // java.lang.Runnable
                public void run() {
                    Mailbox mailbox2 = mailbox;
                    mailbox2.updateAppStateToBackground();
                    final SyncHandler syncHandler = mailbox2.getSyncHandler();
                    AccountSession accountSession2 = accountSession;
                    if (syncHandler != null) {
                        Execution.executeInternal(new AbstractRunnableC50869Og6() { // from class: X.5YM
                            public static final String __redex_internal_original_name = "MsysAppStateHandler$2";

                            {
                                super("notifyEnterAppBackground");
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                syncHandler.reportAppState();
                            }
                        }, accountSession2, 2, 0, 0L, false);
                    } else {
                        Log.e("MsysAppStateHandler", "SyncHandler is null when attempting to notify Msys of app background.");
                    }
                    AppStateHandler appStateHandlerA00 = MsysInfraNoSqliteObjectHolder.A00();
                    if (appStateHandlerA00 != null) {
                        appStateHandlerA00.notifyAppEnterBackground(C1VM.A00());
                    } else {
                        Log.e("MsysAppStateHandler", "appState or notificationCenter is null when attempting to notify Msys of app background.");
                    }
                }
            };
        } else {
            C2VK.A00(c2vk, "[app_state]: foregrounded");
            r3 = 0;
            final AccountSession accountSession2 = mailbox.getAccountSession();
            abstractRunnableC50869Og6 = new AbstractRunnableC50869Og6() { // from class: X.4eQ
                public static final String __redex_internal_original_name = "MsysAppStateHandler$3";

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("getSyncHandlerToNotifyEnterAppForeground");
                }

                @Override // java.lang.Runnable
                public void run() {
                    Mailbox mailbox2 = mailbox;
                    mailbox2.updateAppStateToForeground();
                    final SyncHandler syncHandler = mailbox2.getSyncHandler();
                    AccountSession accountSession3 = accountSession2;
                    if (syncHandler != null) {
                        Execution.executeInternal(new AbstractRunnableC50869Og6() { // from class: X.4eT
                            public static final String __redex_internal_original_name = "MsysAppStateHandler$1";

                            {
                                super("notifyEnterAppForeground");
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                SyncHandler syncHandler2 = syncHandler;
                                syncHandler2.notifyAppEnterForeground();
                                syncHandler2.reportAppState();
                            }
                        }, accountSession3, 2, 0, 0L, false);
                    } else {
                        Log.e("MsysAppStateHandler", "SyncHandler is null when attempting to notify Msys of app foreground.");
                    }
                    AppStateHandler appStateHandlerA00 = MsysInfraNoSqliteObjectHolder.A00();
                    if (appStateHandlerA00 != null) {
                        appStateHandlerA00.notifyAppEnterForeground(C1VM.A00());
                    } else {
                        Log.e("MsysAppStateHandler", "appState or notificationCenter is null when attempting to notify Msys of app foreground.");
                    }
                }
            };
        }
        Execution.executeOnMainContext(abstractRunnableC50869Og6, r3, 0L, r3);
    }
}
