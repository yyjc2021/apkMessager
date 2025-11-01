package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.aistudiotab.plugins.tab.tabcontent.AiStudioTabContentImplementation;
import com.facebook.messaging.aibot.aitab.plugins.tabcontent.AiTabContentImplementation;
import com.facebook.messaging.contactstab.tab.plugins.tabcontent.MontageTabContentImplementation;
import com.facebook.messaging.fbtab.plugins.core.tabcontent.FbTabContentImplementation;
import com.facebook.messaging.inbox.jewel.jeweltab.plugins.core.tabcontent.JewelTabContentImplementation;
import com.facebook.messaging.inbox.tab.plugins.core.tabcontent.InboxTabContentImplementation;
import com.facebook.messaging.montage.gating.MontageTabGatingUtil;
import com.facebook.messaging.moretab.plugins.core.tabcontent.MoreTabContentImplementation;
import com.facebook.messaging.nativepagereply.plugins.privatereplytab.tabcontent.PrivateReplyTabContentImplementation;
import com.facebook.messaging.nativepagereply.plugins.toolstab.tabcontent.BusinessToolsTabContentImplementation;
import com.facebook.messaging.peopletab.plugins.tab.tabcontent.PeopleTabContentImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.1e8 */
/* loaded from: classes2.dex */
public final class C34541e8 {
    public AiStudioTabContentImplementation A01;
    public AiTabContentImplementation A02;
    public MontageTabContentImplementation A03;
    public FbTabContentImplementation A04;
    public JewelTabContentImplementation A05;
    public InboxTabContentImplementation A06;
    public MoreTabContentImplementation A07;
    public PrivateReplyTabContentImplementation A08;
    public BusinessToolsTabContentImplementation A09;
    public PeopleTabContentImplementation A0A;
    public String[] A0B;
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
    public final C33931d2 A0M;
    public final C33941d3 A0N;
    public final int A0P;
    public final Context A0Q;
    public final FbUserSession A0R;
    public final InterfaceC883249o A0T;
    public final MigColorScheme A0U;
    public final boolean A0V;
    public final C4H2 A0S = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0O = C1YE.A01;

    public C34541e8(Context context, FbUserSession fbUserSession, C33931d2 c33931d2, C33941d3 c33941d3, InterfaceC883249o interfaceC883249o, MigColorScheme migColorScheme, int i, boolean z) {
        this.A0Q = context;
        this.A0M = c33931d2;
        this.A0T = interfaceC883249o;
        this.A0U = migColorScheme;
        this.A0N = c33941d3;
        this.A0R = fbUserSession;
        this.A0V = z;
        this.A0P = i;
    }

    @NeverInline
    public static PrivateReplyTabContentImplementation A00(Context context, FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C18Q.A0W(fbUserSession, migColorScheme, context);
        PrivateReplyTabContentImplementation privateReplyTabContentImplementation = new PrivateReplyTabContentImplementation();
        privateReplyTabContentImplementation.A01 = fbUserSession;
        privateReplyTabContentImplementation.A03 = migColorScheme;
        privateReplyTabContentImplementation.A00 = context;
        privateReplyTabContentImplementation.A02 = C273518x.A00(16710);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return privateReplyTabContentImplementation;
    }

    @NeverInline
    public static BusinessToolsTabContentImplementation A01(Context context, FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C18P.A1I(migColorScheme, context);
        BusinessToolsTabContentImplementation businessToolsTabContentImplementation = new BusinessToolsTabContentImplementation();
        businessToolsTabContentImplementation.A05 = migColorScheme;
        businessToolsTabContentImplementation.A00 = context;
        businessToolsTabContentImplementation.A01 = fbUserSession;
        businessToolsTabContentImplementation.A02 = C273518x.A00(16710);
        businessToolsTabContentImplementation.A03 = C273318u.A00(101357);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return businessToolsTabContentImplementation;
    }

    public static boolean A02(C34541e8 c34541e8) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c34541e8.A0C == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34541e8.A0O;
            c1ye.A02("messaging.aibot.aistudiotab.tab.tabcontent.AiStudioTabContentImplementation");
            try {
                try {
                    Boolean boolBZU = c34541e8.A0S.BZU("com.facebook.messaging.aibot.aistudiotab.plugins.tab.AibotAistudiotabTabKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC34661eT.A00;
                        if (i2 != i || (bool = AbstractC34661eT.A01) == null) {
                            if (AbstractC34661eT.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.aibot.aistudiotab.tab.AibotAistudiotabTabKillSwitch");
                                try {
                                    try {
                                        AbstractC34661eT.A01 = true;
                                        AbstractC34661eT.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC34661eT.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c34541e8.A01 = new AiStudioTabContentImplementation(c34541e8.A0Q, c34541e8.A0R, c34541e8.A0T, c34541e8.A0U);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34541e8.A0C = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c34541e8.A0C = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c34541e8.A0C != C1Y5.A03;
    }

    public static boolean A03(C34541e8 c34541e8) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c34541e8.A0D == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34541e8.A0O;
            c1ye.A02("messaging.aibot.aitab.tabcontent.AiTabContentImplementation");
            try {
                try {
                    Boolean boolBZU = c34541e8.A0S.BZU("com.facebook.messaging.aibot.aitab.plugins.AibotAitabKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC34621eM.A00;
                        if (i2 != i || (bool = AbstractC34621eM.A01) == null) {
                            if (AbstractC34621eM.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.aibot.aitab.AibotAitabKillSwitch");
                                try {
                                    try {
                                        AbstractC34621eM.A01 = true;
                                        AbstractC34621eM.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC34621eM.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c34541e8.A02 = new AiTabContentImplementation(c34541e8.A0Q, c34541e8.A0R, c34541e8.A0U);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34541e8.A0D = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c34541e8.A0D = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c34541e8.A0D != C1Y5.A03;
    }

    public static boolean A04(C34541e8 c34541e8) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c34541e8.A0E == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34541e8.A0O;
            c1ye.A02("messaging.contactstab.tab.tabcontent.MontageTabContentImplementation");
            try {
                try {
                    Boolean boolBZU = c34541e8.A0S.BZU("com.facebook.messaging.contactstab.tab.plugins.MontageTabKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC34571eC.A00;
                        if (i2 != i || (bool = AbstractC34571eC.A01) == null) {
                            if (AbstractC34571eC.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.contactstab.tab.MontageTabKillSwitch");
                                try {
                                    try {
                                        AbstractC34571eC.A01 = Boolean.valueOf(((MontageTabGatingUtil) C272118f.A01(98441)).A02());
                                        AbstractC34571eC.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC34571eC.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c34541e8.A03 = new MontageTabContentImplementation(c34541e8.A0Q, c34541e8.A0R, c34541e8.A0U);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34541e8.A0E = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c34541e8.A0E = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c34541e8.A0E != C1Y5.A03;
    }

    public static boolean A05(C34541e8 c34541e8) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c34541e8.A0F == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34541e8.A0O;
            c1ye.A02("messaging.fbtab.core.tabcontent.FbTabContentImplementation");
            try {
                try {
                    Boolean boolBZU = c34541e8.A0S.BZU("com.facebook.messaging.fbtab.plugins.core.FbtabCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC34651eR.A00;
                        if (i2 != i || (bool = AbstractC34651eR.A01) == null) {
                            if (AbstractC34651eR.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.fbtab.core.FbtabCoreKillSwitch");
                                try {
                                    try {
                                        AbstractC34651eR.A01 = true;
                                        AbstractC34651eR.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC34651eR.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c34541e8.A04 = new FbTabContentImplementation(c34541e8.A0Q, c34541e8.A0R, c34541e8.A0U);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34541e8.A0F = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c34541e8.A0F = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c34541e8.A0F != C1Y5.A03;
    }

    public static boolean A06(C34541e8 c34541e8) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c34541e8.A0G == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34541e8.A0O;
            c1ye.A02("messaging.inbox.jewel.jeweltab.core.tabcontent.JewelTabContentImplementation");
            try {
                try {
                    Boolean boolBZU = c34541e8.A0S.BZU("com.facebook.messaging.inbox.jewel.jeweltab.plugins.core.InboxJewelJeweltabCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC34671eV.A00;
                        if (i2 != i || (bool = AbstractC34671eV.A01) == null) {
                            if (AbstractC34671eV.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.inbox.jewel.jeweltab.core.InboxJewelJeweltabCoreKillSwitch");
                                try {
                                    try {
                                        AbstractC34671eV.A01 = true;
                                        AbstractC34671eV.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC34671eV.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c34541e8.A05 = new JewelTabContentImplementation(c34541e8.A0Q, c34541e8.A0R, c34541e8.A0M, c34541e8.A0U);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34541e8.A0G = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c34541e8.A0G = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c34541e8.A0G != C1Y5.A03;
    }

    public static boolean A07(C34541e8 c34541e8) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c34541e8.A0H == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34541e8.A0O;
            c1ye.A02("messaging.inbox.tab.core.tabcontent.InboxTabContentImplementation");
            try {
                try {
                    Boolean boolBZU = c34541e8.A0S.BZU("com.facebook.messaging.inbox.tab.plugins.core.InboxTabCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC34561eA.A00 != i || (bool = AbstractC34561eA.A01) == null) ? AbstractC34561eA.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c34541e8.A06 = new InboxTabContentImplementation(c34541e8.A0Q, c34541e8.A0R, c34541e8.A0T, c34541e8.A0U, c34541e8.A0P, c34541e8.A0V);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34541e8.A0H = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c34541e8.A0H = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c34541e8.A0H != C1Y5.A03;
    }

    public static boolean A08(C34541e8 c34541e8) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c34541e8.A0I == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34541e8.A0O;
            c1ye.A02("messaging.moretab.core.tabcontent.MoreTabContentImplementation");
            try {
                try {
                    Boolean boolBZU = c34541e8.A0S.BZU("com.facebook.messaging.moretab.plugins.core.MoretabCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC34641eP.A00 != i || (bool = AbstractC34641eP.A01) == null) ? AbstractC34641eP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c34541e8.A07 = new MoreTabContentImplementation(c34541e8.A0Q, c34541e8.A0R, c34541e8.A0M, c34541e8.A0T, c34541e8.A0U);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34541e8.A0I = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c34541e8.A0I = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c34541e8.A0I != C1Y5.A03;
    }

    public static boolean A09(C34541e8 c34541e8) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c34541e8.A0J == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34541e8.A0O;
            c1ye.A02("messaging.nativepagereply.privatereplytab.tabcontent.PrivateReplyTabContentImplementation");
            try {
                try {
                    Boolean boolBZU = c34541e8.A0S.BZU("com.facebook.messaging.nativepagereply.plugins.privatereplytab.PrivateReplyTabKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C1eK.A00 != i || (bool = C1eK.A01) == null) ? C1eK.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c34541e8.A08 = A00(c34541e8.A0Q, c34541e8.A0R, c34541e8.A0U);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34541e8.A0J = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c34541e8.A0J = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c34541e8.A0J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0053 A[Catch: Exception -> 0x0058, all -> 0x005e, TryCatch #0 {Exception -> 0x0058, blocks: (B:42:0x0013, B:44:0x001b, B:52:0x0035, B:54:0x0048, B:56:0x0055, B:55:0x0053, B:45:0x0020, B:47:0x0026, B:49:0x002a, B:50:0x002f), top: B:70:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0A(C34541e8 c34541e8) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c34541e8.A0K == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34541e8.A0O;
            c1ye.A02("messaging.nativepagereply.toolstab.tabcontent.BusinessToolsTabContentImplementation");
            try {
                try {
                    Boolean boolBZU = c34541e8.A0S.BZU("com.facebook.messaging.nativepagereply.plugins.toolstab.BusinessInboxToolsTabKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC34591eI.A00 != i || (bool = AbstractC34591eI.A01) == null) ? AbstractC34591eI.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c34541e8.A0Q;
                        FbUserSession fbUserSession = c34541e8.A0R;
                        C24750yX.A0G(fbUserSession, 1);
                        AbstractC272018e.A05(68105);
                        if (C34601eJ.A00(fbUserSession)) {
                            c34541e8.A09 = A01(context, fbUserSession, c34541e8.A0U);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c34541e8.A0K = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c34541e8.A0K = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c34541e8.A0K != C1Y5.A03;
    }

    public static boolean A0B(C34541e8 c34541e8) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c34541e8.A0L == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34541e8.A0O;
            c1ye.A02("messaging.peopletab.tab.tabcontent.PeopleTabContentImplementation");
            try {
                try {
                    Boolean boolBZU = c34541e8.A0S.BZU("com.facebook.messaging.peopletab.plugins.tab.PeopletabTabKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC34681eX.A00;
                        if (i2 != i || (bool = AbstractC34681eX.A01) == null) {
                            if (AbstractC34681eX.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.peopletab.tab.PeopletabTabKillSwitch");
                                try {
                                    try {
                                        AbstractC34681eX.A01 = true;
                                        AbstractC34681eX.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC34681eX.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c34541e8.A0A = new PeopleTabContentImplementation(c34541e8.A0Q, c34541e8.A0R, c34541e8.A0M, c34541e8.A0U);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34541e8.A0L = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c34541e8.A0L = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c34541e8.A0L != C1Y5.A03;
    }
}
