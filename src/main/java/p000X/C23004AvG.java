package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.folderaccessorycomponents.bellcrossaccessorycomponent.BellCrossAccessoryComponentImplementation;
import com.facebook.messaging.communitymessaging.plugins.folderaccessorycomponents.cmcustombadgecomponent.CMCustomBadgeComponentImplementation;
import com.facebook.messaging.communitymessaging.plugins.folderaccessorycomponents.communityinviteaccessorycomponent.CommunityInviteAccessoryComponentImplementation;
import com.facebook.messaging.navigation.home.drawer.components.plugins.folderaccessorycomponents.badgetextcountcomponent.BadgeTextCountComponentImplementation;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.AvG */
/* loaded from: classes6.dex */
public final class C23004AvG implements E76 {
    public BellCrossAccessoryComponentImplementation A01;
    public CMCustomBadgeComponentImplementation A02;
    public CommunityInviteAccessoryComponentImplementation A03;
    public BadgeTextCountComponentImplementation A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public final Context A09;
    public final FbUserSession A0A;
    public final C26960CmO A0C;
    public final DrawerFolderKey A0D;
    public final MigColorScheme A0F;
    public final C4H2 A0B = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0E = C1YE.A01;

    public C23004AvG(Context context, FbUserSession fbUserSession, C26960CmO c26960CmO, DrawerFolderKey drawerFolderKey, MigColorScheme migColorScheme) {
        this.A09 = context;
        this.A0F = migColorScheme;
        this.A0D = drawerFolderKey;
        this.A0C = c26960CmO;
        this.A0A = fbUserSession;
    }

    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A05 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = this.A0E;
            c1ye.A02("messaging.communitymessaging.folderaccessorycomponents.bellcrossaccessorycomponent.BellCrossAccessoryComponentImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0B.BZU("com.facebook.messaging.communitymessaging.plugins.folderaccessorycomponents.CommunitymessagingFolderaccessorycomponentsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26681Chp.A00 != i || (bool = AbstractC26681Chp.A01) == null) ? AbstractC26681Chp.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        this.A01 = new BellCrossAccessoryComponentImplementation(this.A0A, this.A0F);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A05 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    this.A05 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return this.A05 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0036 A[Catch: Exception -> 0x0055, all -> 0x005b, TryCatch #1 {Exception -> 0x0055, blocks: (B:44:0x0013, B:46:0x001b, B:56:0x0039, B:58:0x0043, B:60:0x0047, B:61:0x0052, B:55:0x0036, B:47:0x0020, B:49:0x0026, B:51:0x002a, B:52:0x002f), top: B:75:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A06 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = this.A0E;
            c1ye.A02("messaging.communitymessaging.folderaccessorycomponents.cmcustombadgecomponent.CMCustomBadgeComponentImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0B.BZU("com.facebook.messaging.communitymessaging.plugins.folderaccessorycomponents.CommunitymessagingFolderaccessorycomponentsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26681Chp.A00 != i || (bool = AbstractC26681Chp.A01) == null) ? AbstractC26681Chp.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        DrawerFolderKey drawerFolderKey = this.A0D;
                        C24750yX.A0G(drawerFolderKey, 0);
                        if ((drawerFolderKey instanceof CommunityDrawerFolderKey) || (drawerFolderKey instanceof HM5)) {
                            this.A02 = new CMCustomBadgeComponentImplementation(this.A0F);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A06 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    this.A06 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return this.A06 != C1Y5.A03;
    }

    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A07 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = this.A0E;
            c1ye.A02("messaging.communitymessaging.folderaccessorycomponents.communityinviteaccessorycomponent.CommunityInviteAccessoryComponentImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0B.BZU("com.facebook.messaging.communitymessaging.plugins.folderaccessorycomponents.CommunitymessagingFolderaccessorycomponentsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26681Chp.A00 != i || (bool = AbstractC26681Chp.A01) == null) ? AbstractC26681Chp.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        this.A03 = new CommunityInviteAccessoryComponentImplementation(this.A09, this.A0A, this.A0C, this.A0F);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A07 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    this.A07 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return this.A07 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0051 A[Catch: Exception -> 0x0077, all -> 0x007d, TryCatch #2 {Exception -> 0x0077, blocks: (B:58:0x0013, B:60:0x001b, B:76:0x0054, B:78:0x005e, B:80:0x0062, B:81:0x006d, B:75:0x0051, B:61:0x0020, B:63:0x0026, B:65:0x002a, B:66:0x002f, B:72:0x0048, B:69:0x0035, B:71:0x0045, B:85:0x0073, B:86:0x0076), top: B:103:0x0013, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A08 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = this.A0E;
            c1ye.A02("messaging.navigation.home.drawer.components.folderaccessorycomponents.badgetextcountcomponent.BadgeTextCountComponentImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0B.BZU("com.facebook.messaging.navigation.home.drawer.components.plugins.folderaccessorycomponents.NavigationHomeDrawerComponentsFolderaccessorycomponentsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = CQS.A00;
                        if (i2 != i || (bool = CQS.A01) == null) {
                            if (CQS.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.navigation.home.drawer.components.folderaccessorycomponents.NavigationHomeDrawerComponentsFolderaccessorycomponentsKillSwitch");
                                try {
                                    try {
                                        CQS.A01 = true;
                                        CQS.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = CQS.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        DrawerFolderKey drawerFolderKey = this.A0D;
                        C24750yX.A0G(drawerFolderKey, 0);
                        if ((drawerFolderKey instanceof CommunityDrawerFolderKey) || (drawerFolderKey instanceof HM5)) {
                            obj = C1Y5.A03;
                        } else {
                            this.A04 = new BadgeTextCountComponentImplementation(drawerFolderKey, this.A0F);
                            obj = C1Y5.A02;
                        }
                        this.A08 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    this.A08 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return this.A08 != C1Y5.A03;
    }

    @Override // p000X.E76
    public ArrayList AX4(C0Kf c0Kf, C41681s6 c41681s6, HeterogeneousMap heterogeneousMap) {
        String str;
        C49302Fg c49302FgA2N;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = this.A0E;
        c1ye.A05("messaging.navigation.home.drawer.components.folderaccessorycomponents.FolderAccessoryComponentsInterfaceSpec", "getAccessoryComponent");
        try {
            int i = this.A00;
            if (i == -1) {
                i = A02() ? 1 : 0;
                if (A00()) {
                    i++;
                }
                if (A01()) {
                    i++;
                }
                if (A03()) {
                    i++;
                }
                this.A00 = i;
            }
            ArrayList arrayList = new ArrayList(i);
            try {
                if (A02()) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.folderaccessorycomponents.communityinviteaccessorycomponent.CommunityInviteAccessoryComponentImplementation", "getAccessoryComponent");
                    try {
                        CommunityInviteAccessoryComponentImplementation communityInviteAccessoryComponentImplementation = this.A03;
                        BVr bVr = (BVr) heterogeneousMap.A00(BVr.A06);
                        C2GI c2gi = null;
                        if ((bVr != null ? bVr.A01 : null) == EnumC182918jA.A03) {
                            C79063lu c79063luA05 = C79053lt.A05(c41681s6);
                            FbUserSession fbUserSession = communityInviteAccessoryComponentImplementation.A00;
                            c79063luA05.A2R(fbUserSession);
                            c79063luA05.A2S(EnumC34141dR.A0t);
                            c79063luA05.A2Q();
                            MigColorScheme migColorScheme = communityInviteAccessoryComponentImplementation.A02;
                            c79063luA05.A2Y(migColorScheme);
                            C41731sB c41731sB = c41681s6.A0E;
                            AbstractC22354AkF.A1T(c79063luA05, c41731sB, 2132017745);
                            AbstractC22356AkH.A1L(c79063luA05, new C22732Aqe(29, bVr, communityInviteAccessoryComponentImplementation, c41681s6));
                            C79053lt c79053ltA2O = c79063luA05.A2O();
                            C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c41681s6);
                            AbstractC22356AkH.A1K(c79063luA0f);
                            c79063luA0f.A2Y(migColorScheme);
                            AbstractC22354AkF.A1T(c79063luA0f, c41731sB, 2132021473);
                            AbstractC22356AkH.A1L(c79063luA0f, new C22732Aqe(30, bVr, communityInviteAccessoryComponentImplementation, c41681s6));
                            ImmutableList immutableListM412of = ImmutableList.m412of((Object) c79053ltA2O, (Object) c79063luA0f.A2O());
                            C24750yX.A0C(immutableListM412of);
                            C2GK c2gkA05 = C2GI.A05(c41681s6);
                            c2gkA05.A2Q(immutableListM412of);
                            c2gkA05.A01.A00 = c2gkA05.A02.A05(C01882._name_removed__res_0x7f19001b);
                            c2gkA05.A0D();
                            c2gi = c2gkA05.A01;
                        }
                        if (c0Kf.test(c2gi)) {
                            arrayList.add(c2gi);
                        }
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A00()) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.folderaccessorycomponents.bellcrossaccessorycomponent.BellCrossAccessoryComponentImplementation", "getAccessoryComponent");
                    BellCrossAccessoryComponentImplementation bellCrossAccessoryComponentImplementation = this.A01;
                    if (heterogeneousMap.A00(DPB.A01) == null) {
                        c49302FgA2N = null;
                    } else {
                        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                        AbstractC22353AkE.A1D(EnumC34131dQ.A15, c45761zkA0O, c49312FhA05, bellCrossAccessoryComponentImplementation.A00.CsG(C29V.A0B));
                        c49312FhA05.A1K(C01882._name_removed__res_0x7f190014);
                        c49312FhA05.A1A(C01882._name_removed__res_0x7f190014);
                        c49302FgA2N = c49312FhA05.A2N();
                    }
                    if (c0Kf.test(c49302FgA2N)) {
                        arrayList.add(c49302FgA2N);
                    }
                    long j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                    }
                }
                if (A01()) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.folderaccessorycomponents.cmcustombadgecomponent.CMCustomBadgeComponentImplementation", "getAccessoryComponent");
                    CMCustomBadgeComponentImplementation cMCustomBadgeComponentImplementation = this.A02;
                    C23974BVp c23974BVp = (C23974BVp) heterogeneousMap.A00(C23974BVp.A01);
                    Object c24875Bmq = null;
                    if (c23974BVp == null || (str = c23974BVp.A00) == null || str.length() == 0) {
                        C23973BVo c23973BVo = (C23973BVo) heterogeneousMap.A00(C23973BVo.A01);
                        int i2 = c23973BVo != null ? c23973BVo.A00 : 0;
                        BVr bVr2 = (BVr) heterogeneousMap.A00(BVr.A06);
                        boolean z = (bVr2 != null ? bVr2.A01 : null) == EnumC182918jA.A06;
                        if (i2 > 0 || z) {
                            c24875Bmq = new C24875Bmq(cMCustomBadgeComponentImplementation.A00);
                        }
                    } else {
                        c24875Bmq = new C24889Bn4(cMCustomBadgeComponentImplementation.A00, str);
                    }
                    if (c0Kf.test(c24875Bmq)) {
                        arrayList.add(c24875Bmq);
                    }
                    long j3 = c1ye.A00;
                    if (Systrace.A0F(j3)) {
                        C0CT.A00(j3, 820237276);
                    }
                }
                if (A03()) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.navigation.home.drawer.components.folderaccessorycomponents.badgetextcountcomponent.BadgeTextCountComponentImplementation", "getAccessoryComponent");
                    C1H4 c1h4A00 = this.A04.A00(heterogeneousMap);
                    if (c0Kf.test(c1h4A00)) {
                        arrayList.add(c1h4A00);
                    }
                    C18P.A18(c1ye);
                }
                return arrayList;
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }
}
