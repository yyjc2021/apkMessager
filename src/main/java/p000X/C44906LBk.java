package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.quickpromotion.leadautotrigger.LeadIntentAutoDetectedQPTrigger;
import com.facebook.messaging.business.plugins.quickpromotion.leaddetectedtrigger.LeadIntentDetectedQPTrigger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.neo.plugins.quickpromotion.threadviewtrigger.MessengerKidsThreadContextFetchQpTrigger;
import com.facebook.messaging.send.plugins.quickpromotion.threadviewtrigger.MessageSentQpTrigger;
import com.facebook.messaging.threadview.plugins.quickpromotion.triggers.callbacks.ThreadViewFragmentCallbacksQpTrigger;
import com.facebook.messaging.threadview.plugins.quickpromotion.triggers.cmmqttupdate.ThreadViewCMMQTTUpdateTrigger;
import com.facebook.messaging.threadview.plugins.quickpromotion.triggers.mediasend.ThreadViewMediaSendTrigger;
import com.facebook.messaging.threadview.plugins.quickpromotion.triggers.primarydata.ThreadSummaryChangedQpTrigger;
import com.facebook.payments.p2m.messenger.plugins.quickpromotion.threadviewtrigger.P2mTriggerContextFetchQpTrigger;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.LBk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44906LBk {
    public LeadIntentAutoDetectedQPTrigger A00;
    public LeadIntentDetectedQPTrigger A01;
    public MessengerKidsThreadContextFetchQpTrigger A02;
    public MessageSentQpTrigger A03;
    public ThreadViewFragmentCallbacksQpTrigger A04;
    public ThreadViewCMMQTTUpdateTrigger A05;
    public ThreadViewMediaSendTrigger A06;
    public ThreadSummaryChangedQpTrigger A07;
    public P2mTriggerContextFetchQpTrigger A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public final Context A0I;
    public final AbstractC90674Kz A0K;
    public final ThreadKey A0L;
    public final FbUserSession A0N;
    public final C4H2 A0J = C1Y9.A02;
    public final C1YE A0M = C1YE.A01;

    public C44906LBk(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey) {
        this.A0I = context;
        this.A0L = threadKey;
        this.A0K = abstractC90674Kz;
        this.A0N = fbUserSession;
    }

    public static boolean A00(C44906LBk c44906LBk) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44906LBk.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44906LBk.A0M;
            c1ye.A02("messaging.business.quickpromotion.leadautotrigger.LeadIntentAutoDetectedQPTrigger");
            try {
                try {
                    Boolean boolBZU = c44906LBk.A0J.BZU("com.facebook.messaging.business.plugins.quickpromotion.BusinessQuickpromotionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCN.A00 != i || (bool = LCN.A01) == null) ? LCN.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c44906LBk.A00 = new LeadIntentAutoDetectedQPTrigger(c44906LBk.A0N, c44906LBk.A0L);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44906LBk.A0A = obj;
                } catch (Exception e) {
                    c44906LBk.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44906LBk.A0A != C1Y5.A03;
    }

    public static boolean A01(C44906LBk c44906LBk) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44906LBk.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44906LBk.A0M;
            c1ye.A02("messaging.business.quickpromotion.leaddetectedtrigger.LeadIntentDetectedQPTrigger");
            try {
                try {
                    Boolean boolBZU = c44906LBk.A0J.BZU("com.facebook.messaging.business.plugins.quickpromotion.BusinessQuickpromotionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCN.A00 != i || (bool = LCN.A01) == null) ? LCN.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c44906LBk.A01 = new LeadIntentDetectedQPTrigger(c44906LBk.A0I, c44906LBk.A0N, c44906LBk.A0L);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44906LBk.A0B = obj;
                } catch (Exception e) {
                    c44906LBk.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44906LBk.A0B != C1Y5.A03;
    }

    public static boolean A02(C44906LBk c44906LBk) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c44906LBk.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44906LBk.A0M;
            c1ye.A02("messaging.neo.quickpromotion.threadviewtrigger.MessengerKidsThreadContextFetchQpTrigger");
            try {
                try {
                    Boolean boolBZU = c44906LBk.A0J.BZU("com.facebook.messaging.neo.plugins.quickpromotion.NeoQuickpromotionKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46732MNm.A00;
                        if (i2 != i || (bool = AbstractC46732MNm.A01) == null) {
                            if (AbstractC46732MNm.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.neo.quickpromotion.NeoQuickpromotionKillSwitch");
                                try {
                                    try {
                                        AbstractC46732MNm.A01 = true;
                                        AbstractC46732MNm.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC46732MNm.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c44906LBk.A02 = new MessengerKidsThreadContextFetchQpTrigger(c44906LBk.A0N, c44906LBk.A0I);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44906LBk.A0C = obj;
                } catch (Exception e2) {
                    c44906LBk.A0C = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44906LBk.A0C != C1Y5.A03;
    }

    public static boolean A03(C44906LBk c44906LBk) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c44906LBk.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44906LBk.A0M;
            c1ye.A02("messaging.send.quickpromotion.threadviewtrigger.MessageSentQpTrigger");
            try {
                try {
                    Boolean boolBZU = c44906LBk.A0J.BZU("com.facebook.messaging.send.plugins.quickpromotion.SendQuickpromotionKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46743MNx.A00;
                        if (i2 != i || (bool = AbstractC46743MNx.A01) == null) {
                            if (AbstractC46743MNx.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.send.quickpromotion.SendQuickpromotionKillSwitch");
                                try {
                                    try {
                                        AbstractC46743MNx.A01 = true;
                                        AbstractC46743MNx.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC46743MNx.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c44906LBk.A03 = new MessageSentQpTrigger(c44906LBk.A0N, c44906LBk.A0I);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44906LBk.A0D = obj;
                } catch (Exception e2) {
                    c44906LBk.A0D = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44906LBk.A0D != C1Y5.A03;
    }

    public static boolean A04(C44906LBk c44906LBk) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44906LBk.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44906LBk.A0M;
            c1ye.A02("messaging.threadview.quickpromotion.triggers.callbacks.ThreadViewFragmentCallbacksQpTrigger");
            try {
                try {
                    Boolean boolBZU = c44906LBk.A0J.BZU("com.facebook.messaging.threadview.plugins.quickpromotion.ThreadviewQuickpromotionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC171567zZ.A00 != i || (bool = AbstractC171567zZ.A01) == null) ? AbstractC171567zZ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c44906LBk.A04 = new ThreadViewFragmentCallbacksQpTrigger();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44906LBk.A0E = obj;
                } catch (Exception e) {
                    c44906LBk.A0E = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44906LBk.A0E != C1Y5.A03;
    }

    public static boolean A05(C44906LBk c44906LBk) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44906LBk.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44906LBk.A0M;
            c1ye.A02("messaging.threadview.quickpromotion.triggers.cmmqttupdate.ThreadViewCMMQTTUpdateTrigger");
            try {
                try {
                    Boolean boolBZU = c44906LBk.A0J.BZU("com.facebook.messaging.threadview.plugins.quickpromotion.ThreadviewQuickpromotionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC171567zZ.A00 != i || (bool = AbstractC171567zZ.A01) == null) ? AbstractC171567zZ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00 && C18N.A1X(C1CO.A0B(c44906LBk.A0N, 1), 36318900584987349L)) {
                        c44906LBk.A05 = new ThreadViewCMMQTTUpdateTrigger(c44906LBk.A0L);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44906LBk.A0F = obj;
                } catch (Exception e) {
                    c44906LBk.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44906LBk.A0F != C1Y5.A03;
    }

    public static boolean A06(C44906LBk c44906LBk) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44906LBk.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44906LBk.A0M;
            c1ye.A02("messaging.threadview.quickpromotion.triggers.mediasend.ThreadViewMediaSendTrigger");
            try {
                try {
                    Boolean boolBZU = c44906LBk.A0J.BZU("com.facebook.messaging.threadview.plugins.quickpromotion.ThreadviewQuickpromotionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC171567zZ.A00 != i || (bool = AbstractC171567zZ.A01) == null) ? AbstractC171567zZ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c44906LBk.A06 = new ThreadViewMediaSendTrigger(c44906LBk.A0I, c44906LBk.A0N, c44906LBk.A0K);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44906LBk.A0G = obj;
                } catch (Exception e) {
                    c44906LBk.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44906LBk.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:5:0x0012, B:7:0x001a, B:17:0x0038, B:19:0x0049, B:20:0x0054, B:16:0x0035, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:32:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A07(C44906LBk c44906LBk) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44906LBk.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44906LBk.A0M;
            c1ye.A02("payments.p2m.messenger.quickpromotion.threadviewtrigger.P2mTriggerContextFetchQpTrigger");
            try {
                try {
                    Boolean boolBZU = c44906LBk.A0J.BZU("com.facebook.payments.p2m.messenger.plugins.quickpromotion.P2mMessengerQuickpromotionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C6XA.A00 != i || (bool = C6XA.A01) == null) ? C6XA.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c44906LBk.A0N;
                        if (C18N.A1X(C1CO.A0A(fbUserSession), 36311143874497307L)) {
                            c44906LBk.A08 = new P2mTriggerContextFetchQpTrigger(fbUserSession, c44906LBk.A0I);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c44906LBk.A0H = obj;
                    }
                } catch (Exception e) {
                    c44906LBk.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44906LBk.A0H != C1Y5.A03;
    }
}
