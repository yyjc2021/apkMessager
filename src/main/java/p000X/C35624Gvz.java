package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.games.pushnotification.model.GamesPushNotificationSettings;
import com.facebook.messaging.games.pushnotification.model.InstantGamePushNotificationState;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.InstantGameInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.NewMessageResult;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gvz */
/* loaded from: classes7.dex */
public final class C35624Gvz implements InterfaceC36352HPd {
    public final C273418w A00 = AbstractC93754aD.A0Q(100455);
    public final C33756FvA A01 = (C33756FvA) AbstractC272018e.A05(100454);

    /* JADX WARN: Removed duplicated region for block: B:112:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0137  */
    @Override // p000X.InterfaceC36352HPd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC32462FLe AEk(FbUserSession fbUserSession, NewMessageResult newMessageResult) {
        boolean z;
        GamesPushNotificationSettings gamesPushNotificationSettings;
        AbstractC62122ri abstractC62122riA0G;
        ThreadSummary threadSummaryA0p;
        GamesPushNotificationSettings gamesPushNotificationSettings2;
        boolean zA0V = C24750yX.A0V(fbUserSession, newMessageResult);
        Message message = newMessageResult.A01;
        if (!C2A7.A0W(message)) {
            return EnumC32462FLe.A09;
        }
        ThreadKey threadKey = message.A0V;
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        String str = null;
        if (genericAdminMessageInfo != null) {
            GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
            if (genericAdminMessageExtensibleData == null) {
                genericAdminMessageExtensibleData = null;
            }
            InstantGameInfoProperties instantGameInfoProperties = (InstantGameInfoProperties) genericAdminMessageExtensibleData;
            if (instantGameInfoProperties != null) {
                str = instantGameInfoProperties.A0A;
            }
        }
        C0M4 c0m4 = this.A00.A00;
        C32737FaW c32737FaW = (C32737FaW) c0m4.get();
        if (threadKey == null || (threadSummaryA0p = ECF.A0p(threadKey, AbstractC93754aD.A0m(c32737FaW.A02, fbUserSession, 16671))) == null || (gamesPushNotificationSettings2 = threadSummaryA0p.A0a) == null) {
            C32737FaW c32737FaW2 = (C32737FaW) c0m4.get();
            if (threadKey != null) {
                ThreadSummary threadSummaryA0p2 = ECF.A0p(threadKey, AbstractC93754aD.A0m(c32737FaW2.A02, fbUserSession, 16671));
                if (threadSummaryA0p2 != null && (gamesPushNotificationSettings = threadSummaryA0p2.A0a) != null) {
                    ImmutableList<InstantGamePushNotificationState> immutableList = gamesPushNotificationSettings.pushNotificationStates;
                    if (str != null && str.length() != 0 && immutableList != null) {
                        C4GG c4ggA0e = C18N.A0e(immutableList);
                        while (true) {
                            if (!c4ggA0e.hasNext()) {
                                break;
                            }
                            InstantGamePushNotificationState instantGamePushNotificationState = (InstantGamePushNotificationState) c4ggA0e.next();
                            if (str.equals(instantGamePushNotificationState != null ? instantGamePushNotificationState.gameId : null)) {
                                if (instantGamePushNotificationState != null) {
                                    long j = instantGamePushNotificationState.muteUntilSeconds;
                                    if ((j < 0 ? C0RG.A01 : j > AbstractC93734aB.A07(C273418w.A00(c32737FaW2.A03)) ? C0RG.A0C : C0RG.A00) == C0RG.A00) {
                                        break;
                                    }
                                    boolean z2 = !z;
                                    C33756FvA c33756FvA = this.A01;
                                    C24750yX.A0G(C0RG.A00, zA0V ? 1 : 0);
                                    String str2 = ((FbUserSessionImpl) fbUserSession).A00;
                                    C35291fi c35291fiA08 = ECH.A08(c33756FvA.A00);
                                    if (C30472EPa.A00 == null) {
                                        synchronized (C30472EPa.class) {
                                            if (C30472EPa.A00 == null) {
                                                C30472EPa.A00 = new C30472EPa(c35291fiA08);
                                            }
                                        }
                                    }
                                    abstractC62122riA0G = ECF.A0G(C30472EPa.A00, "games_push_notification");
                                    if (abstractC62122riA0G.A0C()) {
                                        abstractC62122riA0G.A09("pigeon_reserved_keyword_module", AbstractC165597oP.A00(207));
                                        abstractC62122riA0G.A09("event", "NOTIFICATION_RECEIVED");
                                        abstractC62122riA0G.A09("user_id", str2);
                                        abstractC62122riA0G.A08("thread_id", threadKey.A0w());
                                        abstractC62122riA0G.A09("user_id", String.valueOf(z2));
                                        abstractC62122riA0G.A09("game_id", str);
                                        abstractC62122riA0G.A03();
                                    }
                                    if (!z) {
                                        return EnumC32462FLe.A07;
                                    }
                                }
                            }
                        }
                    }
                }
                z = true;
                boolean z22 = !z;
                C33756FvA c33756FvA2 = this.A01;
                C24750yX.A0G(C0RG.A00, zA0V ? 1 : 0);
                String str22 = ((FbUserSessionImpl) fbUserSession).A00;
                C35291fi c35291fiA082 = ECH.A08(c33756FvA2.A00);
                if (C30472EPa.A00 == null) {
                }
                abstractC62122riA0G = ECF.A0G(C30472EPa.A00, "games_push_notification");
                if (abstractC62122riA0G.A0C()) {
                }
                if (!z) {
                }
            }
        } else {
            long j2 = gamesPushNotificationSettings2.muteUntilSeconds;
            if ((j2 < 0 ? C0RG.A01 : j2 > AbstractC93734aB.A07(C273418w.A00(c32737FaW.A03)) ? C0RG.A0C : C0RG.A00) != C0RG.A00) {
                z = false;
                boolean z222 = !z;
                C33756FvA c33756FvA22 = this.A01;
                C24750yX.A0G(C0RG.A00, zA0V ? 1 : 0);
                String str222 = ((FbUserSessionImpl) fbUserSession).A00;
                C35291fi c35291fiA0822 = ECH.A08(c33756FvA22.A00);
                if (C30472EPa.A00 == null) {
                }
                abstractC62122riA0G = ECF.A0G(C30472EPa.A00, "games_push_notification");
                if (abstractC62122riA0G.A0C()) {
                }
                if (!z) {
                }
            }
        }
        return EnumC32462FLe.A02;
    }

    @Override // p000X.InterfaceC36352HPd
    public String name() {
        return "GamesNotificationSettingsRule";
    }
}
