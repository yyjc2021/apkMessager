package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.merlin.plugins.core.reelsviewer.MessengerReelsViewerVPVProcessor;
import com.facebook.messaging.analytics.merlin.plugins.core.stories.MessengerStoriesVPVProcessor;
import com.facebook.messaging.analytics.merlin.plugins.core.threadview.MessengerThreadViewMessagesVPVProcessor;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.ELu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30409ELu {
    public MessengerReelsViewerVPVProcessor A01;
    public MessengerStoriesVPVProcessor A02;
    public MessengerThreadViewMessagesVPVProcessor A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final FbUserSession A09;
    public final C4H2 A0A = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A08 = C1YE.A01;

    public C30409ELu(FbUserSession fbUserSession) {
        this.A09 = fbUserSession;
    }

    public static boolean A00(C30409ELu c30409ELu) {
        boolean zA00;
        Boolean bool;
        if (c30409ELu.A04 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c30409ELu.A08;
            c1ye.A02("messaging.analytics.merlin.core.highlightstab.MessengerHighlightsTabVPVProcessor");
            try {
                try {
                    Boolean boolBZU = c30409ELu.A0A.BZU("com.facebook.messaging.analytics.merlin.plugins.core.AnalyticsMerlinCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33563Frh.A00 != i || (bool = AbstractC33563Frh.A01) == null) ? AbstractC33563Frh.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c30409ELu.A04 = C1Y5.A02;
                    } else {
                        c30409ELu.A04 = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c30409ELu.A04 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c30409ELu.A04 != C1Y5.A03;
    }

    public static boolean A01(C30409ELu c30409ELu) {
        boolean zA00;
        Boolean bool;
        if (c30409ELu.A05 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c30409ELu.A08;
            c1ye.A02("messaging.analytics.merlin.core.reelsviewer.MessengerReelsViewerVPVProcessor");
            try {
                try {
                    Boolean boolBZU = c30409ELu.A0A.BZU("com.facebook.messaging.analytics.merlin.plugins.core.AnalyticsMerlinCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33563Frh.A00 != i || (bool = AbstractC33563Frh.A01) == null) ? AbstractC33563Frh.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c30409ELu.A01 = new MessengerReelsViewerVPVProcessor(c30409ELu.A09);
                        c30409ELu.A05 = C1Y5.A02;
                    } else {
                        c30409ELu.A05 = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c30409ELu.A05 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c30409ELu.A05 != C1Y5.A03;
    }

    public static boolean A02(C30409ELu c30409ELu) {
        boolean zA00;
        Boolean bool;
        if (c30409ELu.A06 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c30409ELu.A08;
            c1ye.A02("messaging.analytics.merlin.core.stories.MessengerStoriesVPVProcessor");
            try {
                try {
                    Boolean boolBZU = c30409ELu.A0A.BZU("com.facebook.messaging.analytics.merlin.plugins.core.AnalyticsMerlinCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33563Frh.A00 != i || (bool = AbstractC33563Frh.A01) == null) ? AbstractC33563Frh.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c30409ELu.A02 = new MessengerStoriesVPVProcessor(c30409ELu.A09);
                        c30409ELu.A06 = C1Y5.A02;
                    } else {
                        c30409ELu.A06 = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c30409ELu.A06 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c30409ELu.A06 != C1Y5.A03;
    }

    public static boolean A03(C30409ELu c30409ELu) {
        boolean zA00;
        Boolean bool;
        if (c30409ELu.A07 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c30409ELu.A08;
            c1ye.A02("messaging.analytics.merlin.core.threadview.MessengerThreadViewMessagesVPVProcessor");
            try {
                try {
                    Boolean boolBZU = c30409ELu.A0A.BZU("com.facebook.messaging.analytics.merlin.plugins.core.AnalyticsMerlinCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33563Frh.A00 != i || (bool = AbstractC33563Frh.A01) == null) ? AbstractC33563Frh.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c30409ELu.A03 = new MessengerThreadViewMessagesVPVProcessor(c30409ELu.A09);
                        c30409ELu.A07 = C1Y5.A02;
                    } else {
                        c30409ELu.A07 = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c30409ELu.A07 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c30409ELu.A07 != C1Y5.A03;
    }
}
