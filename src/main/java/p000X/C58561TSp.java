package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channelimageediting.defaultemojigradient.DefaultEmojiGradientProviderImplementation;
import com.facebook.messaging.communitymessaging.plugins.events.channelimageediting.EventChatEmojiGradientProviderImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.broadcastchats.plugins.channelimageediting.defaultemojigradient.PublicBroadcastChatEmojiGradientProviderImplementation;
import com.facebook.messaging.publicchats.plugins.channelimageediting.defaultemojigradient.PublicChatEmojiGradientProviderImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.TSp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58561TSp {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public DefaultEmojiGradientProviderImplementation A03;
    public EventChatEmojiGradientProviderImplementation A04;
    public CJM A05;
    public ThreadSummary A06;
    public C1YE A07;
    public PublicBroadcastChatEmojiGradientProviderImplementation A08;
    public PublicChatEmojiGradientProviderImplementation A09;
    public boolean A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;

    public static boolean A00(C58561TSp c58561TSp) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        if (c58561TSp.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c58561TSp.A07;
            c1ye.A02("messaging.communitymessaging.channelimageediting.defaultemojigradient.DefaultEmojiGradientProviderImplementation");
            try {
                try {
                    C4H2 c4h2 = c58561TSp.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channelimageediting.CommunitymessagingChannelimageeditingKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57064SdH.A00;
                        if (i2 != i || (bool = AbstractC57064SdH.A01) == null) {
                            if (AbstractC57064SdH.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.channelimageediting.CommunitymessagingChannelimageeditingKillSwitch");
                                try {
                                    try {
                                        AbstractC57064SdH.A01 = true;
                                        AbstractC57064SdH.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC57064SdH.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c58561TSp.A01;
                        C24750yX.A0G(fbUserSession, 1);
                        DefaultEmojiGradientProviderImplementation defaultEmojiGradientProviderImplementation = new DefaultEmojiGradientProviderImplementation();
                        defaultEmojiGradientProviderImplementation.A00 = fbUserSession;
                        defaultEmojiGradientProviderImplementation.A02 = C273518x.A00(82551);
                        defaultEmojiGradientProviderImplementation.A01 = C37991kY.A00();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c58561TSp.A03 = defaultEmojiGradientProviderImplementation;
                        c58561TSp.A0B = C1Y5.A02;
                    } else {
                        c58561TSp.A0B = C1Y5.A03;
                    }
                } catch (Exception e2) {
                    c58561TSp.A0B = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c58561TSp.A0B != C1Y5.A03;
    }

    public static boolean A01(C58561TSp c58561TSp) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (c58561TSp.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c58561TSp.A07;
            String strA00 = AbstractC93724aA.A00(135);
            c1ye.A02("messaging.communitymessaging.events.channelimageediting.EventChatEmojiGradientProviderImplementation");
            try {
                try {
                    C4H2 c4h2 = c58561TSp.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C5TA.A00 != i || (bool = C5TA.A01) == null) ? C5TA.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00 && c58561TSp.A0A) {
                        FbUserSession fbUserSession = c58561TSp.A01;
                        C24750yX.A0G(fbUserSession, 1);
                        EventChatEmojiGradientProviderImplementation eventChatEmojiGradientProviderImplementation = new EventChatEmojiGradientProviderImplementation();
                        eventChatEmojiGradientProviderImplementation.A00 = fbUserSession;
                        eventChatEmojiGradientProviderImplementation.A02 = C273518x.A00(82551);
                        eventChatEmojiGradientProviderImplementation.A01 = C37991kY.A00();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c58561TSp.A04 = eventChatEmojiGradientProviderImplementation;
                        c58561TSp.A0C = C1Y5.A02;
                    } else {
                        c58561TSp.A0C = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c58561TSp.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c58561TSp.A0C != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0088 A[Catch: Exception -> 0x0094, all -> 0x009a, TRY_LEAVE, TryCatch #2 {Exception -> 0x0094, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x0051, B:25:0x005b, B:27:0x005f, B:29:0x0081, B:30:0x0088, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:34:0x0090, B:35:0x0093), top: B:49:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C58561TSp c58561TSp) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        if (c58561TSp.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c58561TSp.A07;
            c1ye.A02("messaging.publicchats.broadcastchats.channelimageediting.defaultemojigradient.PublicBroadcastChatEmojiGradientProviderImplementation");
            try {
                try {
                    C4H2 c4h2 = c58561TSp.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.publicchats.broadcastchats.plugins.channelimageediting.PublicchatsBroadcastchatsChannelimageeditingKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57081SdY.A00;
                        if (i2 != i || (bool = AbstractC57081SdY.A01) == null) {
                            if (AbstractC57081SdY.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.publicchats.broadcastchats.channelimageediting.PublicchatsBroadcastchatsChannelimageeditingKillSwitch");
                                try {
                                    try {
                                        AbstractC57081SdY.A01 = true;
                                        AbstractC57081SdY.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC57081SdY.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        ThreadSummary threadSummary = c58561TSp.A06;
                        CJM cjm = c58561TSp.A05;
                        if (C2TH.A07(threadSummary) || cjm == CJM.A04) {
                            FbUserSession fbUserSession = c58561TSp.A01;
                            Context context = c58561TSp.A00;
                            C24750yX.A0H(fbUserSession, 1, context);
                            PublicBroadcastChatEmojiGradientProviderImplementation publicBroadcastChatEmojiGradientProviderImplementation = new PublicBroadcastChatEmojiGradientProviderImplementation();
                            publicBroadcastChatEmojiGradientProviderImplementation.A01 = fbUserSession;
                            publicBroadcastChatEmojiGradientProviderImplementation.A00 = context;
                            publicBroadcastChatEmojiGradientProviderImplementation.A03 = C273518x.A00(82551);
                            publicBroadcastChatEmojiGradientProviderImplementation.A02 = C37991kY.A00();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c58561TSp.A08 = publicBroadcastChatEmojiGradientProviderImplementation;
                            c58561TSp.A0D = C1Y5.A02;
                        } else {
                            c58561TSp.A0D = C1Y5.A03;
                        }
                    }
                } catch (Exception e2) {
                    c58561TSp.A0D = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c58561TSp.A0D != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0084 A[Catch: Exception -> 0x0090, all -> 0x0096, TRY_LEAVE, TryCatch #0 {Exception -> 0x0090, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x0051, B:25:0x005b, B:27:0x005f, B:29:0x007d, B:30:0x0084, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:34:0x008c, B:35:0x008f), top: B:47:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(C58561TSp c58561TSp) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        if (c58561TSp.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c58561TSp.A07;
            c1ye.A02("messaging.publicchats.channelimageediting.defaultemojigradient.PublicChatEmojiGradientProviderImplementation");
            try {
                try {
                    C4H2 c4h2 = c58561TSp.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.publicchats.plugins.channelimageediting.PublicchatsChannelimageeditingKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57082SdZ.A00;
                        if (i2 != i || (bool = AbstractC57082SdZ.A01) == null) {
                            if (AbstractC57082SdZ.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.publicchats.channelimageediting.PublicchatsChannelimageeditingKillSwitch");
                                try {
                                    try {
                                        AbstractC57082SdZ.A01 = true;
                                        AbstractC57082SdZ.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC57082SdZ.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        ThreadSummary threadSummary = c58561TSp.A06;
                        CJM cjm = c58561TSp.A05;
                        if (C2TH.A08(threadSummary) || cjm == CJM.A03) {
                            FbUserSession fbUserSession = c58561TSp.A01;
                            C24750yX.A0G(fbUserSession, 1);
                            PublicChatEmojiGradientProviderImplementation publicChatEmojiGradientProviderImplementation = new PublicChatEmojiGradientProviderImplementation();
                            publicChatEmojiGradientProviderImplementation.A00 = fbUserSession;
                            publicChatEmojiGradientProviderImplementation.A02 = C273518x.A00(82551);
                            publicChatEmojiGradientProviderImplementation.A01 = C37991kY.A00();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c58561TSp.A09 = publicChatEmojiGradientProviderImplementation;
                            c58561TSp.A0E = C1Y5.A02;
                        } else {
                            c58561TSp.A0E = C1Y5.A03;
                        }
                    }
                } catch (Exception e2) {
                    c58561TSp.A0E = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c58561TSp.A0E != C1Y5.A03;
    }
}
