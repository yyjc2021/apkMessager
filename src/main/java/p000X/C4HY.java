package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.plugins.suppression.global.channeloff.NotificationChannelOffSuppressionHandlerImpl;
import com.facebook.messaging.notify.plugins.suppression.global.dailytimelimit.DailyTimeLimitNotificationSuppressionHandlerImpl;
import com.facebook.messaging.notify.plugins.suppression.global.dmacheck.DMACheckNotificationSuppressionHandlerImpl;
import com.facebook.messaging.notify.plugins.suppression.global.globaldisable.GlobalDisableNotificationSuppressionHandlerImpl;
import com.facebook.messaging.notify.plugins.suppression.global.scheduledbreak.ScheduledBreakNotificationSuppressionHandlerImpl;
import com.facebook.messaging.notify.plugins.suppression.mentions.mentionsdisabled.MentionsDisabledNotificationSuppressionHandlerImpl;
import com.facebook.messaging.notify.plugins.suppression.messaging.threadmuted.ThreadMutedSuppressionHandlerImpl;
import com.facebook.messaging.notify.plugins.suppression.newmessage.disabledforstory.NewMessageDisabledForStorySuppressionHandlerImpl;
import com.facebook.messaging.notify.plugins.suppression.newmessage.loggedout.NewMessageLoggedOutSuppressionHandlerImpl;
import com.facebook.messaging.notify.plugins.suppression.newmessage.messageread.NewMessageReadSuppressionHandlerImpl;
import com.facebook.messaging.notify.plugins.suppression.newmessage.oldnotification.NewMessageNotificationOldMessageSuppressionHandlerImpl;
import com.facebook.messaging.notify.plugins.suppression.newmessage.secondarymode.NewMessageSecondaryModeSuppressionHandlerImpl;
import com.facebook.messaging.notify.plugins.suppression.newmessage.validpushtoken.NewMessageValidPushTokenSuppressionHandlerImpl;
import com.facebook.messaging.notify.plugins.suppression.newmessage.xappsuppress.NewMessageXappNotificationSuppressionHandlerImpl;
import com.facebook.messaging.notify.plugins.suppression.reactions.threadmute.ReactionNotificationThreadMuteSuppressionHandlerImpl;
import com.facebook.messaging.notify.type.MessageReactionNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.4HY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4HY {
    public NotificationChannelOffSuppressionHandlerImpl A00;
    public DailyTimeLimitNotificationSuppressionHandlerImpl A01;
    public DMACheckNotificationSuppressionHandlerImpl A02;
    public GlobalDisableNotificationSuppressionHandlerImpl A03;
    public ScheduledBreakNotificationSuppressionHandlerImpl A04;
    public MentionsDisabledNotificationSuppressionHandlerImpl A05;
    public ThreadMutedSuppressionHandlerImpl A06;
    public NewMessageDisabledForStorySuppressionHandlerImpl A07;
    public NewMessageLoggedOutSuppressionHandlerImpl A08;
    public NewMessageReadSuppressionHandlerImpl A09;
    public NewMessageNotificationOldMessageSuppressionHandlerImpl A0A;
    public NewMessageSecondaryModeSuppressionHandlerImpl A0B;
    public NewMessageValidPushTokenSuppressionHandlerImpl A0C;
    public NewMessageXappNotificationSuppressionHandlerImpl A0D;
    public ReactionNotificationThreadMuteSuppressionHandlerImpl A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public final Context A0U;
    public final FbUserSession A0V;
    public final MessagingNotification A0X;
    public final C1ZI A0Z;
    public final C4H2 A0W = C1Y9.A02;
    public final C1YE A0Y = C1YE.A01;

    public C4HY(Context context, FbUserSession fbUserSession, MessagingNotification messagingNotification, C1ZI c1zi) {
        this.A0U = context;
        this.A0V = fbUserSession;
        this.A0X = messagingNotification;
        this.A0Z = c1zi;
    }

    public static MessagingNotification A00(C4HY c4hy) {
        MessagingNotification messagingNotification = c4hy.A0X;
        C24750yX.A0G(messagingNotification, 0);
        return messagingNotification;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050 A[Catch: Exception -> 0x0092, all -> 0x0098, TryCatch #3 {Exception -> 0x0092, blocks: (B:5:0x0012, B:7:0x001a, B:23:0x0053, B:25:0x005d, B:26:0x0088, B:22:0x0050, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e, B:19:0x0047, B:16:0x0034, B:18:0x0044, B:30:0x008e, B:31:0x0091), top: B:45:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C4HY c4hy) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c4hy.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c4hy.A0Y;
            c1ye.A02("messaging.notify.suppression.mentions.mentionsdisabled.MentionsDisabledNotificationSuppressionHandlerImpl");
            try {
                try {
                    Boolean boolBZU = c4hy.A0W.BZU("com.facebook.messaging.notify.plugins.suppression.mentions.NotifySuppressionMentionsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C48E.A00;
                        if (i2 != i || (bool = C48E.A01) == null) {
                            if (C48E.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.notify.suppression.mentions.NotifySuppressionMentionsKillSwitch");
                                try {
                                    try {
                                        C48E.A01 = true;
                                        C48E.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = C48E.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        MessagingNotification messagingNotificationA00 = A00(c4hy);
                        if (messagingNotificationA00.A02 == EnumC83273tb.A1n) {
                            FbUserSession fbUserSession = c4hy.A0V;
                            C1ZI c1zi = c4hy.A0Z;
                            C18O.A1L(fbUserSession, 1, c1zi);
                            MentionsDisabledNotificationSuppressionHandlerImpl mentionsDisabledNotificationSuppressionHandlerImpl = new MentionsDisabledNotificationSuppressionHandlerImpl();
                            mentionsDisabledNotificationSuppressionHandlerImpl.A00 = fbUserSession;
                            mentionsDisabledNotificationSuppressionHandlerImpl.A03 = messagingNotificationA00;
                            mentionsDisabledNotificationSuppressionHandlerImpl.A04 = c1zi;
                            mentionsDisabledNotificationSuppressionHandlerImpl.A01 = C273518x.A00(82986);
                            mentionsDisabledNotificationSuppressionHandlerImpl.A02 = C273518x.A00(68117);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c4hy.A05 = mentionsDisabledNotificationSuppressionHandlerImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c4hy.A0K = obj;
                    }
                } catch (Exception e2) {
                    c4hy.A0K = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c4hy.A0K != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0 A[Catch: Exception -> 0x00ac, all -> 0x00b2, TryCatch #1 {Exception -> 0x00ac, blocks: (B:5:0x0012, B:7:0x001a, B:21:0x004f, B:23:0x0057, B:25:0x005b, B:27:0x009b, B:29:0x00a2, B:28:0x00a0, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e, B:19:0x0047, B:16:0x0034, B:18:0x0044, B:33:0x00a8, B:34:0x00ab), top: B:46:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C4HY c4hy) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c4hy.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c4hy.A0Y;
            c1ye.A02("messaging.notify.suppression.messaging.threadmuted.ThreadMutedSuppressionHandlerImpl");
            try {
                try {
                    Boolean boolBZU = c4hy.A0W.BZU("com.facebook.messaging.notify.plugins.suppression.messaging.NotifySuppressionMessagingKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC126445xH.A00;
                        if (i2 != i || (bool = AbstractC126445xH.A01) == null) {
                            if (AbstractC126445xH.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.notify.suppression.messaging.NotifySuppressionMessagingKillSwitch");
                                try {
                                    try {
                                        AbstractC126445xH.A01 = true;
                                        AbstractC126445xH.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC126445xH.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        MessagingNotification messagingNotificationA00 = A00(c4hy);
                        if ((messagingNotificationA00 instanceof NewMessageNotification) || (messagingNotificationA00 instanceof MessageReactionNotification)) {
                            Context context = c4hy.A0U;
                            FbUserSession fbUserSession = c4hy.A0V;
                            C1ZI c1zi = c4hy.A0Z;
                            C24750yX.A0H(context, 1, fbUserSession);
                            C24750yX.A0G(c1zi, 4);
                            ThreadMutedSuppressionHandlerImpl threadMutedSuppressionHandlerImpl = new ThreadMutedSuppressionHandlerImpl();
                            threadMutedSuppressionHandlerImpl.A00 = context;
                            threadMutedSuppressionHandlerImpl.A01 = fbUserSession;
                            threadMutedSuppressionHandlerImpl.A06 = messagingNotificationA00;
                            threadMutedSuppressionHandlerImpl.A07 = c1zi;
                            threadMutedSuppressionHandlerImpl.A03 = C273518x.A00(82986);
                            threadMutedSuppressionHandlerImpl.A05 = C273318u.A01(context, 16689);
                            threadMutedSuppressionHandlerImpl.A04 = C273518x.A00(68117);
                            threadMutedSuppressionHandlerImpl.A02 = C273318u.A00(81996);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c4hy.A06 = threadMutedSuppressionHandlerImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c4hy.A0L = obj;
                    }
                } catch (Exception e2) {
                    c4hy.A0L = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c4hy.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[Catch: Exception -> 0x0065, all -> 0x006b, TryCatch #1 {Exception -> 0x0065, blocks: (B:5:0x0012, B:7:0x001a, B:17:0x0038, B:19:0x0040, B:20:0x0062, B:16:0x0035, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:32:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(C4HY c4hy) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c4hy.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c4hy.A0Y;
            c1ye.A02("messaging.notify.suppression.newmessage.disabledforstory.NewMessageDisabledForStorySuppressionHandlerImpl");
            try {
                try {
                    Boolean boolBZU = c4hy.A0W.BZU("com.facebook.messaging.notify.plugins.suppression.newmessage.NotifySuppressionNewmessageKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C49H.A00 != i || (bool = C49H.A01) == null) ? C49H.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        MessagingNotification messagingNotificationA00 = A00(c4hy);
                        if (messagingNotificationA00 instanceof NewMessageNotification) {
                            C1ZI c1zi = c4hy.A0Z;
                            FbUserSession fbUserSession = c4hy.A0V;
                            C24750yX.A0J(c1zi, fbUserSession);
                            NewMessageDisabledForStorySuppressionHandlerImpl newMessageDisabledForStorySuppressionHandlerImpl = new NewMessageDisabledForStorySuppressionHandlerImpl();
                            newMessageDisabledForStorySuppressionHandlerImpl.A02 = messagingNotificationA00;
                            newMessageDisabledForStorySuppressionHandlerImpl.A03 = c1zi;
                            newMessageDisabledForStorySuppressionHandlerImpl.A00 = fbUserSession;
                            newMessageDisabledForStorySuppressionHandlerImpl.A01 = C273518x.A00(82986);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c4hy.A07 = newMessageDisabledForStorySuppressionHandlerImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c4hy.A0M = obj;
                    }
                } catch (Exception e) {
                    c4hy.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c4hy.A0M != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[Catch: Exception -> 0x006e, all -> 0x0074, TryCatch #0 {Exception -> 0x006e, blocks: (B:5:0x0012, B:7:0x001a, B:17:0x0038, B:19:0x0040, B:20:0x006b, B:16:0x0035, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:32:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C4HY c4hy) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c4hy.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c4hy.A0Y;
            c1ye.A02("messaging.notify.suppression.newmessage.loggedout.NewMessageLoggedOutSuppressionHandlerImpl");
            try {
                try {
                    Boolean boolBZU = c4hy.A0W.BZU("com.facebook.messaging.notify.plugins.suppression.newmessage.NotifySuppressionNewmessageKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C49H.A00 != i || (bool = C49H.A01) == null) ? C49H.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        MessagingNotification messagingNotificationA00 = A00(c4hy);
                        if (messagingNotificationA00 instanceof NewMessageNotification) {
                            FbUserSession fbUserSession = c4hy.A0V;
                            C1ZI c1zi = c4hy.A0Z;
                            C18O.A1L(fbUserSession, 1, c1zi);
                            NewMessageLoggedOutSuppressionHandlerImpl newMessageLoggedOutSuppressionHandlerImpl = new NewMessageLoggedOutSuppressionHandlerImpl();
                            newMessageLoggedOutSuppressionHandlerImpl.A00 = fbUserSession;
                            newMessageLoggedOutSuppressionHandlerImpl.A03 = messagingNotificationA00;
                            newMessageLoggedOutSuppressionHandlerImpl.A04 = c1zi;
                            newMessageLoggedOutSuppressionHandlerImpl.A01 = C273518x.A00(66262);
                            newMessageLoggedOutSuppressionHandlerImpl.A02 = C273518x.A00(82986);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c4hy.A08 = newMessageLoggedOutSuppressionHandlerImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c4hy.A0N = obj;
                    }
                } catch (Exception e) {
                    c4hy.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c4hy.A0N != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[Catch: Exception -> 0x006d, all -> 0x0073, TryCatch #1 {Exception -> 0x006d, blocks: (B:5:0x0012, B:7:0x001a, B:17:0x0038, B:19:0x0040, B:20:0x006a, B:16:0x0035, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:32:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(C4HY c4hy) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c4hy.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c4hy.A0Y;
            c1ye.A02("messaging.notify.suppression.newmessage.messageread.NewMessageReadSuppressionHandlerImpl");
            try {
                try {
                    Boolean boolBZU = c4hy.A0W.BZU("com.facebook.messaging.notify.plugins.suppression.newmessage.NotifySuppressionNewmessageKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C49H.A00 != i || (bool = C49H.A01) == null) ? C49H.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        MessagingNotification messagingNotificationA00 = A00(c4hy);
                        if (messagingNotificationA00 instanceof NewMessageNotification) {
                            FbUserSession fbUserSession = c4hy.A0V;
                            C1ZI c1zi = c4hy.A0Z;
                            C18O.A1L(fbUserSession, 1, c1zi);
                            NewMessageReadSuppressionHandlerImpl newMessageReadSuppressionHandlerImpl = new NewMessageReadSuppressionHandlerImpl();
                            newMessageReadSuppressionHandlerImpl.A00 = fbUserSession;
                            newMessageReadSuppressionHandlerImpl.A03 = messagingNotificationA00;
                            newMessageReadSuppressionHandlerImpl.A04 = c1zi;
                            newMessageReadSuppressionHandlerImpl.A02 = C273518x.A00(82986);
                            newMessageReadSuppressionHandlerImpl.A01 = C273518x.A00(16661);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c4hy.A09 = newMessageReadSuppressionHandlerImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c4hy.A0O = obj;
                    }
                } catch (Exception e) {
                    c4hy.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c4hy.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[Catch: Exception -> 0x0079, all -> 0x007f, TryCatch #0 {Exception -> 0x0079, blocks: (B:5:0x0012, B:7:0x001a, B:17:0x0038, B:19:0x0042, B:20:0x0076, B:16:0x0035, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:32:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A06(C4HY c4hy) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c4hy.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c4hy.A0Y;
            c1ye.A02("messaging.notify.suppression.newmessage.oldnotification.NewMessageNotificationOldMessageSuppressionHandlerImpl");
            try {
                try {
                    Boolean boolBZU = c4hy.A0W.BZU("com.facebook.messaging.notify.plugins.suppression.newmessage.NotifySuppressionNewmessageKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C49H.A00 != i || (bool = C49H.A01) == null) ? C49H.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        MessagingNotification messagingNotificationA00 = A00(c4hy);
                        if (messagingNotificationA00.A02 == EnumC83273tb.A3T) {
                            FbUserSession fbUserSession = c4hy.A0V;
                            C1ZI c1zi = c4hy.A0Z;
                            C18O.A1L(fbUserSession, 1, c1zi);
                            NewMessageNotificationOldMessageSuppressionHandlerImpl newMessageNotificationOldMessageSuppressionHandlerImpl = new NewMessageNotificationOldMessageSuppressionHandlerImpl();
                            newMessageNotificationOldMessageSuppressionHandlerImpl.A00 = fbUserSession;
                            newMessageNotificationOldMessageSuppressionHandlerImpl.A04 = messagingNotificationA00;
                            newMessageNotificationOldMessageSuppressionHandlerImpl.A05 = c1zi;
                            newMessageNotificationOldMessageSuppressionHandlerImpl.A02 = C273518x.A00(82986);
                            newMessageNotificationOldMessageSuppressionHandlerImpl.A03 = C273518x.A00(68117);
                            newMessageNotificationOldMessageSuppressionHandlerImpl.A01 = C273518x.A00(131160);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c4hy.A0A = newMessageNotificationOldMessageSuppressionHandlerImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c4hy.A0P = obj;
                    }
                } catch (Exception e) {
                    c4hy.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c4hy.A0P != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[Catch: Exception -> 0x0065, all -> 0x006b, TryCatch #1 {Exception -> 0x0065, blocks: (B:5:0x0012, B:7:0x001a, B:17:0x0038, B:19:0x0040, B:20:0x0062, B:16:0x0035, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:32:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A07(C4HY c4hy) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c4hy.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c4hy.A0Y;
            c1ye.A02("messaging.notify.suppression.newmessage.secondarymode.NewMessageSecondaryModeSuppressionHandlerImpl");
            try {
                try {
                    Boolean boolBZU = c4hy.A0W.BZU("com.facebook.messaging.notify.plugins.suppression.newmessage.NotifySuppressionNewmessageKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C49H.A00 != i || (bool = C49H.A01) == null) ? C49H.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        MessagingNotification messagingNotificationA00 = A00(c4hy);
                        if (messagingNotificationA00 instanceof NewMessageNotification) {
                            C1ZI c1zi = c4hy.A0Z;
                            FbUserSession fbUserSession = c4hy.A0V;
                            C24750yX.A0J(c1zi, fbUserSession);
                            NewMessageSecondaryModeSuppressionHandlerImpl newMessageSecondaryModeSuppressionHandlerImpl = new NewMessageSecondaryModeSuppressionHandlerImpl();
                            newMessageSecondaryModeSuppressionHandlerImpl.A02 = messagingNotificationA00;
                            newMessageSecondaryModeSuppressionHandlerImpl.A03 = c1zi;
                            newMessageSecondaryModeSuppressionHandlerImpl.A00 = fbUserSession;
                            newMessageSecondaryModeSuppressionHandlerImpl.A01 = C273518x.A00(82986);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c4hy.A0B = newMessageSecondaryModeSuppressionHandlerImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c4hy.A0Q = obj;
                    }
                } catch (Exception e) {
                    c4hy.A0Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c4hy.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[Catch: Exception -> 0x0077, all -> 0x007d, TryCatch #0 {Exception -> 0x0077, blocks: (B:5:0x0012, B:7:0x001a, B:17:0x0038, B:19:0x0040, B:20:0x0074, B:16:0x0035, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:32:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A08(C4HY c4hy) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c4hy.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c4hy.A0Y;
            c1ye.A02("messaging.notify.suppression.newmessage.validpushtoken.NewMessageValidPushTokenSuppressionHandlerImpl");
            try {
                try {
                    Boolean boolBZU = c4hy.A0W.BZU("com.facebook.messaging.notify.plugins.suppression.newmessage.NotifySuppressionNewmessageKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C49H.A00 != i || (bool = C49H.A01) == null) ? C49H.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        MessagingNotification messagingNotificationA00 = A00(c4hy);
                        if (messagingNotificationA00 instanceof NewMessageNotification) {
                            FbUserSession fbUserSession = c4hy.A0V;
                            C1ZI c1zi = c4hy.A0Z;
                            C18O.A1L(fbUserSession, 1, c1zi);
                            NewMessageValidPushTokenSuppressionHandlerImpl newMessageValidPushTokenSuppressionHandlerImpl = new NewMessageValidPushTokenSuppressionHandlerImpl();
                            newMessageValidPushTokenSuppressionHandlerImpl.A00 = fbUserSession;
                            newMessageValidPushTokenSuppressionHandlerImpl.A04 = messagingNotificationA00;
                            newMessageValidPushTokenSuppressionHandlerImpl.A05 = c1zi;
                            newMessageValidPushTokenSuppressionHandlerImpl.A03 = C273318u.A00(49260);
                            newMessageValidPushTokenSuppressionHandlerImpl.A01 = C273518x.A00(66262);
                            newMessageValidPushTokenSuppressionHandlerImpl.A02 = C273518x.A00(82986);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c4hy.A0C = newMessageValidPushTokenSuppressionHandlerImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c4hy.A0R = obj;
                    }
                } catch (Exception e) {
                    c4hy.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c4hy.A0R != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[Catch: Exception -> 0x0089, all -> 0x008f, TryCatch #0 {Exception -> 0x0089, blocks: (B:5:0x0012, B:7:0x001a, B:17:0x0038, B:19:0x0040, B:20:0x0086, B:16:0x0035, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:32:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A09(C4HY c4hy) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c4hy.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c4hy.A0Y;
            c1ye.A02("messaging.notify.suppression.newmessage.xappsuppress.NewMessageXappNotificationSuppressionHandlerImpl");
            try {
                try {
                    Boolean boolBZU = c4hy.A0W.BZU("com.facebook.messaging.notify.plugins.suppression.newmessage.NotifySuppressionNewmessageKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C49H.A00 != i || (bool = C49H.A01) == null) ? C49H.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        MessagingNotification messagingNotificationA00 = A00(c4hy);
                        if (messagingNotificationA00 instanceof NewMessageNotification) {
                            FbUserSession fbUserSession = c4hy.A0V;
                            C1ZI c1zi = c4hy.A0Z;
                            C18O.A1L(fbUserSession, 1, c1zi);
                            NewMessageXappNotificationSuppressionHandlerImpl newMessageXappNotificationSuppressionHandlerImpl = new NewMessageXappNotificationSuppressionHandlerImpl();
                            newMessageXappNotificationSuppressionHandlerImpl.A00 = fbUserSession;
                            newMessageXappNotificationSuppressionHandlerImpl.A06 = messagingNotificationA00;
                            newMessageXappNotificationSuppressionHandlerImpl.A07 = c1zi;
                            newMessageXappNotificationSuppressionHandlerImpl.A03 = C273518x.A00(82986);
                            newMessageXappNotificationSuppressionHandlerImpl.A01 = C273318u.A00(100471);
                            newMessageXappNotificationSuppressionHandlerImpl.A05 = C273518x.A00(131141);
                            newMessageXappNotificationSuppressionHandlerImpl.A02 = C273518x.A00(131142);
                            newMessageXappNotificationSuppressionHandlerImpl.A04 = C273518x.A00(68117);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c4hy.A0D = newMessageXappNotificationSuppressionHandlerImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c4hy.A0S = obj;
                    }
                } catch (Exception e) {
                    c4hy.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c4hy.A0S != C1Y5.A03;
    }

    public static boolean A0A(C4HY c4hy) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c4hy.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c4hy.A0Y;
            c1ye.A02("messaging.notify.suppression.reactions.threadmute.ReactionNotificationThreadMuteSuppressionHandlerImpl");
            try {
                try {
                    Boolean boolBZU = c4hy.A0W.BZU("com.facebook.messaging.notify.plugins.suppression.reactions.NotifySuppressionReactionsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC89854Gz.A00;
                        if (i2 != i || (bool = AbstractC89854Gz.A01) == null) {
                            if (AbstractC89854Gz.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.notify.suppression.reactions.NotifySuppressionReactionsKillSwitch");
                                try {
                                    try {
                                        AbstractC89854Gz.A01 = true;
                                        AbstractC89854Gz.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC89854Gz.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        MessagingNotification messagingNotificationA00 = A00(c4hy);
                        int iOrdinal = messagingNotificationA00.A02.ordinal();
                        if (iOrdinal == 17 || iOrdinal == 18) {
                            FbUserSession fbUserSession = c4hy.A0V;
                            C24750yX.A0G(fbUserSession, 1);
                            ReactionNotificationThreadMuteSuppressionHandlerImpl reactionNotificationThreadMuteSuppressionHandlerImpl = new ReactionNotificationThreadMuteSuppressionHandlerImpl();
                            reactionNotificationThreadMuteSuppressionHandlerImpl.A00 = fbUserSession;
                            reactionNotificationThreadMuteSuppressionHandlerImpl.A04 = messagingNotificationA00;
                            reactionNotificationThreadMuteSuppressionHandlerImpl.A01 = C273518x.A00(98707);
                            reactionNotificationThreadMuteSuppressionHandlerImpl.A03 = AbstractC29061Hl.A02(fbUserSession, 100465);
                            reactionNotificationThreadMuteSuppressionHandlerImpl.A02 = AbstractC29061Hl.A02(fbUserSession, 98567);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c4hy.A0E = reactionNotificationThreadMuteSuppressionHandlerImpl;
                            obj = C1Y5.A02;
                            c4hy.A0T = obj;
                        } else {
                            obj = C1Y5.A03;
                            c4hy.A0T = obj;
                        }
                    } else {
                        obj = C1Y5.A03;
                        c4hy.A0T = obj;
                    }
                } catch (Exception e2) {
                    c4hy.A0T = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c4hy.A0T != C1Y5.A03;
    }
}
