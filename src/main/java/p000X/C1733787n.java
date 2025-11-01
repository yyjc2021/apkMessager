package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.mccoreevents.plugins.threadviewinitparamsmetadataprovider.MessengerCommunityCoreEventsThreadInitParamsMetadataProviderImpl;
import com.facebook.messaging.communitymessaging.plugins.threadview.initparams.MessengerCommunityThreadInitParamsMetadataProviderImpl;
import com.facebook.messaging.dma.initparams.plugins.implementations.dmanotconsented.DmaConsentImplementation;
import com.facebook.messaging.followup.plugins.threadinitparams.composerfocus.ComposerFocusImplementation;
import com.facebook.messaging.publicchats.plugins.threadpreview.metadata.ThreadPreviewMetadataImplementation;
import com.facebook.messaging.search.aiagent.plugins.implementations.openandsend.OpenAndSendProviderImplementation;
import com.facebook.messaging.search.aiagent.plugins.implementations.sendonwelcomemessage.SendOnWelcomeMessageProviderImplementation;
import com.facebook.messaging.threadview.initparams.plugins.core.implementations.metaaithreadsummary.MetaAiThreadSummaryProviderImplementation;
import com.facebook.messaging.threadview.initparams.plugins.core.implementations.navigationtrigger.NavigationTriggerProviderImplementation;
import com.facebook.messaging.threadview.initparams.plugins.core.implementations.rtc.RtcProviderImplementation;
import com.facebook.messaging.threadview.initparams.plugins.core.implementations.threadviewsource.ThreadViewSourceProviderImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.87n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1733787n {
    public DmaConsentImplementation A00;
    public ComposerFocusImplementation A01;
    public OpenAndSendProviderImplementation A02;
    public SendOnWelcomeMessageProviderImplementation A03;
    public MetaAiThreadSummaryProviderImplementation A04;
    public NavigationTriggerProviderImplementation A05;
    public RtcProviderImplementation A06;
    public ThreadViewSourceProviderImplementation A07;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public final FbUserSession A0L;
    public final C4H2 A0M = C1Y9.A02;
    public int A08 = -1;
    public final C1YE A0K = C1YE.A01;

    public C1733787n(FbUserSession fbUserSession) {
        this.A0L = fbUserSession;
    }

    public static int A00(C1733787n c1733787n) {
        int i = c1733787n.A08;
        if (i == -1) {
            i = A09(c1733787n) ? 1 : 0;
            if (A0B(c1733787n)) {
                i++;
            }
            if (A03(c1733787n)) {
                i++;
            }
            if (A06(c1733787n)) {
                i++;
            }
            if (A07(c1733787n)) {
                i++;
            }
            if (A05(c1733787n)) {
                i++;
            }
            if (A04(c1733787n)) {
                i++;
            }
            if (A0A(c1733787n)) {
                i++;
            }
            if (A08(c1733787n)) {
                i++;
            }
            if (A02(c1733787n)) {
                i++;
            }
            if (A01(c1733787n)) {
                i++;
            }
            c1733787n.A08 = i;
        }
        return i;
    }

    public static boolean A01(C1733787n c1733787n) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1733787n.A09 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c1733787n.A0K;
            c1ye.A02("messaging.communitymessaging.mccoreevents.threadviewinitparamsmetadataprovider.MessengerCommunityCoreEventsThreadInitParamsMetadataProviderImpl");
            try {
                try {
                    Boolean boolBZU = c1733787n.A0M.BZU("com.facebook.messaging.communitymessaging.mccoreevents.plugins.CommunitymessagingMccoreeventsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC141186j2.A00 != i || (bool = AbstractC141186j2.A01) == null) ? AbstractC141186j2.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C88H c88h = MessengerCommunityCoreEventsThreadInitParamsMetadataProviderImpl.A00;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1733787n.A09 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c1733787n.A09 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c1733787n.A09 != C1Y5.A03;
    }

    public static boolean A02(C1733787n c1733787n) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1733787n.A0A == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c1733787n.A0K;
            c1ye.A02("messaging.communitymessaging.threadview.initparams.MessengerCommunityThreadInitParamsMetadataProviderImpl");
            try {
                try {
                    Boolean boolBZU = c1733787n.A0M.BZU("com.facebook.messaging.communitymessaging.plugins.threadview.CommunitymessagingThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC141336jP.A00 != i || (bool = AbstractC141336jP.A01) == null) ? AbstractC141336jP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C88C c88c = MessengerCommunityThreadInitParamsMetadataProviderImpl.A00;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1733787n.A0A = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c1733787n.A0A = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c1733787n.A0A != C1Y5.A03;
    }

    public static boolean A03(C1733787n c1733787n) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c1733787n.A0B == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c1733787n.A0K;
            c1ye.A02("messaging.dma.initparams.implementations.dmanotconsented.DmaConsentImplementation");
            try {
                try {
                    Boolean boolBZU = c1733787n.A0M.BZU("com.facebook.messaging.dma.initparams.plugins.implementations.DmaInitparamsImplementationsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC1734187t.A00;
                        if (i2 != i || (bool = AbstractC1734187t.A01) == null) {
                            if (AbstractC1734187t.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.dma.initparams.implementations.DmaInitparamsImplementationsKillSwitch");
                                try {
                                    try {
                                        AbstractC1734187t.A01 = true;
                                        AbstractC1734187t.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC1734187t.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c1733787n.A00 = new DmaConsentImplementation();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1733787n.A0B = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c1733787n.A0B = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c1733787n.A0B != C1Y5.A03;
    }

    public static boolean A04(C1733787n c1733787n) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c1733787n.A0C == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c1733787n.A0K;
            c1ye.A02("messaging.followup.threadinitparams.composerfocus.ComposerFocusImplementation");
            try {
                try {
                    Boolean boolBZU = c1733787n.A0M.BZU("com.facebook.messaging.followup.plugins.threadinitparams.FollowupThreadinitparamsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AnonymousClass884.A00;
                        if (i2 != i || (bool = AnonymousClass884.A01) == null) {
                            if (AnonymousClass884.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.followup.threadinitparams.FollowupThreadinitparamsKillSwitch");
                                try {
                                    try {
                                        AnonymousClass884.A01 = true;
                                        AnonymousClass884.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AnonymousClass884.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c1733787n.A01 = new ComposerFocusImplementation();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1733787n.A0C = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c1733787n.A0C = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c1733787n.A0C != C1Y5.A03;
    }

    public static boolean A05(C1733787n c1733787n) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c1733787n.A0D == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c1733787n.A0K;
            c1ye.A02("messaging.publicchats.threadpreview.metadata.ThreadPreviewMetadataImplementation");
            try {
                try {
                    Boolean boolBZU = c1733787n.A0M.BZU("com.facebook.messaging.publicchats.plugins.threadpreview.PublicchatsThreadpreviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AnonymousClass881.A00;
                        if (i2 != i || (bool = AnonymousClass881.A01) == null) {
                            if (AnonymousClass881.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.publicchats.threadpreview.PublicchatsThreadpreviewKillSwitch");
                                try {
                                    try {
                                        AnonymousClass881.A01 = true;
                                        AnonymousClass881.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AnonymousClass881.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        AnonymousClass883 anonymousClass883 = ThreadPreviewMetadataImplementation.A00;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1733787n.A0D = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c1733787n.A0D = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c1733787n.A0D != C1Y5.A03;
    }

    public static boolean A06(C1733787n c1733787n) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1733787n.A0E == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c1733787n.A0K;
            c1ye.A02("messaging.search.aiagent.implementations.openandsend.OpenAndSendProviderImplementation");
            try {
                try {
                    Boolean boolBZU = c1733787n.A0M.BZU("com.facebook.messaging.search.aiagent.plugins.implementations.SearchAiagentImplementationsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC1734387w.A00 != i || (bool = AbstractC1734387w.A01) == null) ? AbstractC1734387w.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1733787n.A02 = new OpenAndSendProviderImplementation();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1733787n.A0E = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c1733787n.A0E = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c1733787n.A0E != C1Y5.A03;
    }

    public static boolean A07(C1733787n c1733787n) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1733787n.A0F == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c1733787n.A0K;
            c1ye.A02("messaging.search.aiagent.implementations.sendonwelcomemessage.SendOnWelcomeMessageProviderImplementation");
            try {
                try {
                    Boolean boolBZU = c1733787n.A0M.BZU("com.facebook.messaging.search.aiagent.plugins.implementations.SearchAiagentImplementationsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC1734387w.A00 != i || (bool = AbstractC1734387w.A01) == null) ? AbstractC1734387w.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1733787n.A03 = new SendOnWelcomeMessageProviderImplementation();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1733787n.A0F = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c1733787n.A0F = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c1733787n.A0F != C1Y5.A03;
    }

    public static boolean A08(C1733787n c1733787n) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1733787n.A0G == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c1733787n.A0K;
            c1ye.A02("messaging.threadview.initparams.core.implementations.metaaithreadsummary.MetaAiThreadSummaryProviderImplementation");
            try {
                try {
                    Boolean boolBZU = c1733787n.A0M.BZU("com.facebook.messaging.threadview.initparams.plugins.core.ThreadviewInitparamsCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC1733887o.A00 != i || (bool = AbstractC1733887o.A01) == null) ? AbstractC1733887o.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1733787n.A04 = new MetaAiThreadSummaryProviderImplementation();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1733787n.A0G = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c1733787n.A0G = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c1733787n.A0G != C1Y5.A03;
    }

    public static boolean A09(C1733787n c1733787n) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1733787n.A0H == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c1733787n.A0K;
            c1ye.A02("messaging.threadview.initparams.core.implementations.navigationtrigger.NavigationTriggerProviderImplementation");
            try {
                try {
                    Boolean boolBZU = c1733787n.A0M.BZU("com.facebook.messaging.threadview.initparams.plugins.core.ThreadviewInitparamsCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC1733887o.A00 != i || (bool = AbstractC1733887o.A01) == null) ? AbstractC1733887o.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1733787n.A05 = new NavigationTriggerProviderImplementation();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1733787n.A0H = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c1733787n.A0H = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c1733787n.A0H != C1Y5.A03;
    }

    public static boolean A0A(C1733787n c1733787n) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1733787n.A0I == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c1733787n.A0K;
            c1ye.A02("messaging.threadview.initparams.core.implementations.rtc.RtcProviderImplementation");
            try {
                try {
                    Boolean boolBZU = c1733787n.A0M.BZU("com.facebook.messaging.threadview.initparams.plugins.core.ThreadviewInitparamsCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC1733887o.A00 != i || (bool = AbstractC1733887o.A01) == null) ? AbstractC1733887o.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1733787n.A06 = new RtcProviderImplementation();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1733787n.A0I = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c1733787n.A0I = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c1733787n.A0I != C1Y5.A03;
    }

    public static boolean A0B(C1733787n c1733787n) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1733787n.A0J == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c1733787n.A0K;
            c1ye.A02("messaging.threadview.initparams.core.implementations.threadviewsource.ThreadViewSourceProviderImplementation");
            try {
                try {
                    Boolean boolBZU = c1733787n.A0M.BZU("com.facebook.messaging.threadview.initparams.plugins.core.ThreadviewInitparamsCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC1733887o.A00 != i || (bool = AbstractC1733887o.A01) == null) ? AbstractC1733887o.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1733787n.A07 = new ThreadViewSourceProviderImplementation();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1733787n.A0J = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c1733787n.A0J = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c1733787n.A0J != C1Y5.A03;
    }
}
