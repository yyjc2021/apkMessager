package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.tray.plugins.processor.apendcloseconnection.LowInventoryAppendCloseConnectionsProcessor;
import com.facebook.messaging.tray.plugins.processor.contacttypefilter.ContactTypeFilterProcessor;
import com.facebook.messaging.tray.plugins.processor.deduplicate.LoaderResultDeduplicationProcessor;
import com.facebook.messaging.tray.plugins.processor.pagesfilter.PagesFilterProcessor;
import com.facebook.messaging.tray.plugins.processor.presencelimit.LimitPresenceCountProcessor;
import com.facebook.messaging.tray.plugins.processor.presenceoffrank.PresenceOffLegacyRankingProcessor;
import com.facebook.messaging.tray.plugins.processor.ranktype.TrayRankingTypeProcessor;
import com.facebook.messaging.tray.plugins.processor.unreachable.UnreachableFilterProcessor;
import com.facebook.messaging.tray.plugins.processor.vmrank.LoaderResultValueModelRankingProcessor;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1ht */
/* loaded from: classes2.dex */
public final class C36511ht {
    public LowInventoryAppendCloseConnectionsProcessor A01;
    public ContactTypeFilterProcessor A02;
    public LoaderResultDeduplicationProcessor A03;
    public PagesFilterProcessor A04;
    public LimitPresenceCountProcessor A05;
    public PresenceOffLegacyRankingProcessor A06;
    public TrayRankingTypeProcessor A07;
    public UnreachableFilterProcessor A08;
    public LoaderResultValueModelRankingProcessor A09;
    public String[] A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public final Context A0N;
    public final FbUserSession A0O;
    public final C4H2 A0P = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0M = C1YE.A01;

    public C36511ht(FbUserSession fbUserSession, Context context) {
        this.A0N = context;
        this.A0O = fbUserSession;
    }

    public static boolean A00(C36511ht c36511ht) {
        boolean zA00;
        Boolean bool;
        if (c36511ht.A0B == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c36511ht.A0M;
            c1ye.A02("messaging.tray.processor.aibotlimit.AiBotLimitProcessor");
            try {
                try {
                    Boolean boolBZU = c36511ht.A0P.BZU("com.facebook.messaging.tray.plugins.processor.TrayProcessorKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC56492fg.A00 != i || (bool = AbstractC56492fg.A01) == null) ? AbstractC56492fg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c36511ht.A0B = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c36511ht.A0B = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c36511ht.A0B != C1Y5.A03;
    }

    public static boolean A01(C36511ht c36511ht) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c36511ht.A0C == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c36511ht.A0M;
            c1ye.A02("messaging.tray.processor.apendcloseconnection.LowInventoryAppendCloseConnectionsProcessor");
            try {
                try {
                    Boolean boolBZU = c36511ht.A0P.BZU("com.facebook.messaging.tray.plugins.processor.TrayProcessorKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC56492fg.A00 != i || (bool = AbstractC56492fg.A01) == null) ? AbstractC56492fg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c36511ht.A01 = new LowInventoryAppendCloseConnectionsProcessor(c36511ht.A0O);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c36511ht.A0C = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c36511ht.A0C = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c36511ht.A0C != C1Y5.A03;
    }

    public static boolean A02(C36511ht c36511ht) {
        boolean zA00;
        Boolean bool;
        if (c36511ht.A0D == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c36511ht.A0M;
            c1ye.A02("messaging.tray.processor.closeconnections.CloseConnectionsLoadStatusProcessor");
            try {
                try {
                    Boolean boolBZU = c36511ht.A0P.BZU("com.facebook.messaging.tray.plugins.processor.TrayProcessorKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC56492fg.A00 != i || (bool = AbstractC56492fg.A01) == null) ? AbstractC56492fg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c36511ht.A0D = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c36511ht.A0D = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c36511ht.A0D != C1Y5.A03;
    }

    public static boolean A03(C36511ht c36511ht) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c36511ht.A0E == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c36511ht.A0M;
            c1ye.A02("messaging.tray.processor.contacttypefilter.ContactTypeFilterProcessor");
            try {
                try {
                    Boolean boolBZU = c36511ht.A0P.BZU("com.facebook.messaging.tray.plugins.processor.TrayProcessorKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC56492fg.A00 != i || (bool = AbstractC56492fg.A01) == null) ? AbstractC56492fg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00 && ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) C272118f.A01(68262))).Ac4(72340009614905199L)) {
                        c36511ht.A02 = new ContactTypeFilterProcessor(c36511ht.A0O);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c36511ht.A0E = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c36511ht.A0E = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c36511ht.A0E != C1Y5.A03;
    }

    public static boolean A04(C36511ht c36511ht) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c36511ht.A0F == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c36511ht.A0M;
            c1ye.A02("messaging.tray.processor.deduplicate.LoaderResultDeduplicationProcessor");
            try {
                try {
                    Boolean boolBZU = c36511ht.A0P.BZU("com.facebook.messaging.tray.plugins.processor.TrayProcessorKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC56492fg.A00 != i || (bool = AbstractC56492fg.A01) == null) ? AbstractC56492fg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c36511ht.A03 = new LoaderResultDeduplicationProcessor();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c36511ht.A0F = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c36511ht.A0F = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c36511ht.A0F != C1Y5.A03;
    }

    public static boolean A05(C36511ht c36511ht) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c36511ht.A0G == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c36511ht.A0M;
            c1ye.A02("messaging.tray.processor.pagesfilter.PagesFilterProcessor");
            try {
                try {
                    Boolean boolBZU = c36511ht.A0P.BZU("com.facebook.messaging.tray.plugins.processor.TrayProcessorKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC56492fg.A00 != i || (bool = AbstractC56492fg.A01) == null) ? AbstractC56492fg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c36511ht.A04 = new PagesFilterProcessor(c36511ht.A0O);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c36511ht.A0G = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c36511ht.A0G = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c36511ht.A0G != C1Y5.A03;
    }

    public static boolean A06(C36511ht c36511ht) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c36511ht.A0H == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c36511ht.A0M;
            c1ye.A02("messaging.tray.processor.presencelimit.LimitPresenceCountProcessor");
            try {
                try {
                    Boolean boolBZU = c36511ht.A0P.BZU("com.facebook.messaging.tray.plugins.processor.TrayProcessorKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC56492fg.A00 != i || (bool = AbstractC56492fg.A01) == null) ? AbstractC56492fg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c36511ht.A05 = new LimitPresenceCountProcessor(c36511ht.A0O);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c36511ht.A0H = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c36511ht.A0H = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c36511ht.A0H != C1Y5.A03;
    }

    public static boolean A07(C36511ht c36511ht) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c36511ht.A0I == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c36511ht.A0M;
            c1ye.A02("messaging.tray.processor.presenceoffrank.PresenceOffLegacyRankingProcessor");
            try {
                try {
                    Boolean boolBZU = c36511ht.A0P.BZU("com.facebook.messaging.tray.plugins.processor.TrayProcessorKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC56492fg.A00 != i || (bool = AbstractC56492fg.A01) == null) ? AbstractC56492fg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c36511ht.A06 = new PresenceOffLegacyRankingProcessor(c36511ht.A0O);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c36511ht.A0I = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c36511ht.A0I = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c36511ht.A0I != C1Y5.A03;
    }

    public static boolean A08(C36511ht c36511ht) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c36511ht.A0J == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c36511ht.A0M;
            c1ye.A02("messaging.tray.processor.ranktype.TrayRankingTypeProcessor");
            try {
                try {
                    Boolean boolBZU = c36511ht.A0P.BZU("com.facebook.messaging.tray.plugins.processor.TrayProcessorKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC56492fg.A00 != i || (bool = AbstractC56492fg.A01) == null) ? AbstractC56492fg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c36511ht.A07 = new TrayRankingTypeProcessor(c36511ht.A0O);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c36511ht.A0J = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c36511ht.A0J = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c36511ht.A0J != C1Y5.A03;
    }

    public static boolean A09(C36511ht c36511ht) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c36511ht.A0K == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c36511ht.A0M;
            c1ye.A02("messaging.tray.processor.unreachable.UnreachableFilterProcessor");
            try {
                try {
                    Boolean boolBZU = c36511ht.A0P.BZU("com.facebook.messaging.tray.plugins.processor.TrayProcessorKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC56492fg.A00 != i || (bool = AbstractC56492fg.A01) == null) ? AbstractC56492fg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00 && ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) C272118f.A01(68262))).Ac4(72340009620869003L)) {
                        c36511ht.A08 = new UnreachableFilterProcessor(c36511ht.A0O);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c36511ht.A0K = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c36511ht.A0K = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c36511ht.A0K != C1Y5.A03;
    }

    public static boolean A0A(C36511ht c36511ht) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c36511ht.A0L == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c36511ht.A0M;
            c1ye.A02("messaging.tray.processor.vmrank.LoaderResultValueModelRankingProcessor");
            try {
                try {
                    Boolean boolBZU = c36511ht.A0P.BZU("com.facebook.messaging.tray.plugins.processor.TrayProcessorKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC56492fg.A00 != i || (bool = AbstractC56492fg.A01) == null) ? AbstractC56492fg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c36511ht.A09 = new LoaderResultValueModelRankingProcessor(c36511ht.A0O, c36511ht.A0N);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c36511ht.A0L = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c36511ht.A0L = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c36511ht.A0L != C1Y5.A03;
    }
}
