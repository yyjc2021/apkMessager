package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.plugins.loader.activenow.ContactsTabActiveNowLoader;
import com.facebook.messaging.contactstab.plugins.loader.customstatus.ContactsTabCustomStatusLoader;
import com.facebook.messaging.contactstab.plugins.loader.lifeevents.ContactsTabLifeEventsLoader;
import com.facebook.messaging.contactstab.plugins.loader.montage.ContactsTabMontageLoader;
import com.facebook.messaging.contactstab.plugins.loader.trendingchannels.ContactsTabTrendingChannelsLoader;
import com.facebook.messaging.contactstab.plugins.loader.trendingcommunities.ContactsTabTrendingCommunitiesLoader;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ge2 */
/* loaded from: classes7.dex */
public final class C34710Ge2 implements InterfaceC36396HQv {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public C61632qs A03;
    public C33746Fuv A04;
    public C1YE A05;
    public ContactsTabActiveNowLoader A06;
    public ContactsTabCustomStatusLoader A07;
    public ContactsTabLifeEventsLoader A08;
    public ContactsTabMontageLoader A09;
    public ContactsTabTrendingChannelsLoader A0A;
    public ContactsTabTrendingCommunitiesLoader A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;

    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.contactstab.loader.activenow.ContactsTabActiveNowLoader");
            try {
                try {
                    C4H2 c4h2 = this.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.contactstab.plugins.loader.ContactstabLoaderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33579Frx.A00 != i || (bool = AbstractC33579Frx.A01) == null) ? AbstractC33579Frx.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        this.A06 = AbstractC33055FjC.A00(this.A00, this.A01, this.A04);
                        this.A0C = C1Y5.A02;
                    } else {
                        this.A0C = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0C != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x006b A[Catch: Exception -> 0x0070, all -> 0x0076, TRY_LEAVE, TryCatch #0 {Exception -> 0x0070, blocks: (B:40:0x0012, B:42:0x0016, B:44:0x001c, B:52:0x0036, B:54:0x004a, B:55:0x006b, B:45:0x0021, B:47:0x0027, B:49:0x002b, B:50:0x0030), top: B:67:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.contactstab.loader.customstatus.ContactsTabCustomStatusLoader");
            try {
                try {
                    C4H2 c4h2 = this.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.contactstab.plugins.loader.ContactstabLoaderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33579Frx.A00 != i || (bool = AbstractC33579Frx.A01) == null) ? AbstractC33579Frx.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A01;
                        Context context = this.A00;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(68418);
                        if (C35791gc.A04(fbUserSession)) {
                            C33746Fuv c33746Fuv = this.A04;
                            C24750yX.A0H(context, 1, c33746Fuv);
                            ContactsTabCustomStatusLoader contactsTabCustomStatusLoader = new ContactsTabCustomStatusLoader();
                            contactsTabCustomStatusLoader.A00 = context;
                            contactsTabCustomStatusLoader.A02 = c33746Fuv;
                            contactsTabCustomStatusLoader.A01 = fbUserSession;
                            contactsTabCustomStatusLoader.A03 = new C30226EDx(contactsTabCustomStatusLoader, 1);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A07 = contactsTabCustomStatusLoader;
                            this.A0D = C1Y5.A02;
                        } else {
                            this.A0D = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0D != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x006f A[Catch: Exception -> 0x0074, all -> 0x007a, TRY_LEAVE, TryCatch #1 {Exception -> 0x0074, blocks: (B:41:0x0012, B:43:0x0016, B:45:0x001c, B:53:0x0036, B:55:0x0049, B:57:0x004f, B:58:0x006f, B:46:0x0021, B:48:0x0027, B:50:0x002b, B:51:0x0030), top: B:70:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.contactstab.loader.lifeevents.ContactsTabLifeEventsLoader");
            try {
                try {
                    C4H2 c4h2 = this.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.contactstab.plugins.loader.ContactstabLoaderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33579Frx.A00 != i || (bool = AbstractC33579Frx.A01) == null) ? AbstractC33579Frx.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A00;
                        FbUserSession fbUserSession = this.A01;
                        C24750yX.A0G(fbUserSession, 1);
                        C272118f.A01(68201);
                        if (C31351Sk.A03(fbUserSession) || C31351Sk.A00()) {
                            C33746Fuv c33746Fuv = this.A04;
                            C18O.A1L(context, 1, c33746Fuv);
                            ContactsTabLifeEventsLoader contactsTabLifeEventsLoader = new ContactsTabLifeEventsLoader();
                            contactsTabLifeEventsLoader.A00 = context;
                            contactsTabLifeEventsLoader.A01 = fbUserSession;
                            contactsTabLifeEventsLoader.A03 = c33746Fuv;
                            contactsTabLifeEventsLoader.A02 = C273518x.A00(68201);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = contactsTabLifeEventsLoader;
                            this.A0E = C1Y5.A02;
                        } else {
                            this.A0E = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0E = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0E != C1Y5.A03;
    }

    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.contactstab.loader.montage.ContactsTabMontageLoader");
            try {
                try {
                    C4H2 c4h2 = this.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.contactstab.plugins.loader.ContactstabLoaderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33579Frx.A00 != i || (bool = AbstractC33579Frx.A01) == null) ? AbstractC33579Frx.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        this.A09 = AbstractC33056FjD.A00(this.A00, this.A01, this.A04);
                        this.A0F = C1Y5.A02;
                    } else {
                        this.A0F = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0066 A[Catch: Exception -> 0x006b, all -> 0x0071, TRY_LEAVE, TryCatch #1 {Exception -> 0x006b, blocks: (B:39:0x0012, B:41:0x0016, B:43:0x001c, B:51:0x0036, B:53:0x0043, B:54:0x0066, B:44:0x0021, B:46:0x0027, B:48:0x002b, B:49:0x0030), top: B:66:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.contactstab.loader.trendingchannels.ContactsTabTrendingChannelsLoader");
            try {
                try {
                    C4H2 c4h2 = this.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.contactstab.plugins.loader.ContactstabLoaderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33579Frx.A00 != i || (bool = AbstractC33579Frx.A01) == null) ? AbstractC33579Frx.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A00;
                        FbUserSession fbUserSession = this.A01;
                        C24750yX.A0G(fbUserSession, 1);
                        if (AbstractC50342Jp.A01(fbUserSession)) {
                            C33746Fuv c33746Fuv = this.A04;
                            C24750yX.A0H(context, 1, c33746Fuv);
                            ContactsTabTrendingChannelsLoader contactsTabTrendingChannelsLoader = new ContactsTabTrendingChannelsLoader();
                            contactsTabTrendingChannelsLoader.A00 = context;
                            contactsTabTrendingChannelsLoader.A03 = c33746Fuv;
                            contactsTabTrendingChannelsLoader.A01 = fbUserSession;
                            contactsTabTrendingChannelsLoader.A02 = C273318u.A00(99830);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0A = contactsTabTrendingChannelsLoader;
                            this.A0G = C1Y5.A02;
                        } else {
                            this.A0G = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0068 A[Catch: Exception -> 0x006d, all -> 0x0073, TRY_LEAVE, TryCatch #1 {Exception -> 0x006d, blocks: (B:41:0x0012, B:43:0x0016, B:45:0x001c, B:53:0x0036, B:55:0x0047, B:57:0x0061, B:58:0x0068, B:46:0x0021, B:48:0x0027, B:50:0x002b, B:51:0x0030), top: B:70:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.contactstab.loader.trendingcommunities.ContactsTabTrendingCommunitiesLoader");
            try {
                try {
                    C4H2 c4h2 = this.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.contactstab.plugins.loader.ContactstabLoaderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33579Frx.A00 != i || (bool = AbstractC33579Frx.A01) == null) ? AbstractC33579Frx.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A01;
                        if (C18N.A1X(C1CO.A0A(fbUserSession), 36319269952568488L)) {
                            C33746Fuv c33746Fuv = this.A04;
                            C24750yX.A0G(c33746Fuv, 1);
                            ContactsTabTrendingCommunitiesLoader contactsTabTrendingCommunitiesLoader = new ContactsTabTrendingCommunitiesLoader();
                            contactsTabTrendingCommunitiesLoader.A02 = c33746Fuv;
                            contactsTabTrendingCommunitiesLoader.A00 = fbUserSession;
                            contactsTabTrendingCommunitiesLoader.A01 = C273318u.A00(99831);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0B = contactsTabTrendingCommunitiesLoader;
                            this.A0H = C1Y5.A02;
                        } else {
                            this.A0H = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0H != C1Y5.A03;
    }

    @Override // p000X.InterfaceC36396HQv
    public void Bym() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.contactstab.loader.ContactsTabLoaderInterfaceSpec", "onCreateView");
        try {
            if (A00()) {
                ECH.A1R(c1ye, "onCreateView", atomicIntegerA15);
            }
            if (A01()) {
                ECH.A1Q(c1ye, "onCreateView", atomicIntegerA15);
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contactstab.loader.lifeevents.ContactsTabLifeEventsLoader", "onCreateView");
            }
            if (A03()) {
                ECG.A1L(c1ye, "onCreateView", atomicIntegerA15);
                try {
                    try {
                        this.A09.A01();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36396HQv
    public void CCY(boolean z) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.contactstab.loader.ContactsTabLoaderInterfaceSpec", "onLoadMoreContent");
        try {
            if (A03()) {
                ECG.A1L(c1ye, "onLoadMoreContent", atomicIntegerA15);
                try {
                    try {
                        ContactsTabMontageLoader contactsTabMontageLoader = this.A09;
                        if (z) {
                            contactsTabMontageLoader.A02();
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36396HQv
    public void init() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.contactstab.loader.ContactsTabLoaderInterfaceSpec", "init");
        try {
            try {
                if (A00()) {
                    ECH.A1R(c1ye, "init", atomicIntegerA15);
                    try {
                        this.A06.A01();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A01()) {
                    ECH.A1Q(c1ye, "init", atomicIntegerA15);
                    C18P.A18(c1ye);
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.contactstab.loader.lifeevents.ContactsTabLifeEventsLoader", "init");
                    ContactsTabLifeEventsLoader contactsTabLifeEventsLoader = this.A08;
                    AbstractC272018e.A05(98536);
                    C30217EDn c30217EDn = new C30217EDn(contactsTabLifeEventsLoader.A01, contactsTabLifeEventsLoader.A00);
                    contactsTabLifeEventsLoader.A04 = c30217EDn;
                    c30217EDn.A02 = new C35500GtP(contactsTabLifeEventsLoader);
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    ECG.A1L(c1ye, "init", atomicIntegerA15);
                    C18P.A18(c1ye);
                }
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.contactstab.loader.trendingchannels.ContactsTabTrendingChannelsLoader", "init");
                    ContactsTabTrendingChannelsLoader contactsTabTrendingChannelsLoader = this.A0A;
                    ((EE3) C273418w.A0D(contactsTabTrendingChannelsLoader.A02)).A00 = new C34993Gil(contactsTabTrendingChannelsLoader, 4);
                }
                if (A05()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.contactstab.loader.trendingcommunities.ContactsTabTrendingCommunitiesLoader", "init");
                    ContactsTabTrendingCommunitiesLoader contactsTabTrendingCommunitiesLoader = this.A0B;
                    ((EE2) C273418w.A0D(contactsTabTrendingCommunitiesLoader.A01)).A00 = new C34995Gin(contactsTabTrendingCommunitiesLoader);
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36396HQv
    public void onDestroy() {
        C18N.A19();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.contactstab.loader.ContactsTabLoaderInterfaceSpec", "onDestroy");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC36396HQv
    public void start() {
        int iA08;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.contactstab.loader.ContactsTabLoaderInterfaceSpec", "start");
        try {
            if (A00()) {
                ECH.A1R(c1ye, "start", atomicIntegerA15);
                try {
                    try {
                        this.A06.A02();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (A01()) {
                ECH.A1Q(c1ye, "start", atomicIntegerA15);
                ContactsTabCustomStatusLoader contactsTabCustomStatusLoader = this.A07;
                ((EB7) AbstractC29061Hl.A06(contactsTabCustomStatusLoader.A01, 65623)).CmL(contactsTabCustomStatusLoader.A03);
                ContactsTabCustomStatusLoader.A00(contactsTabCustomStatusLoader);
                C18P.A18(c1ye);
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contactstab.loader.lifeevents.ContactsTabLifeEventsLoader", "start");
                ContactsTabLifeEventsLoader contactsTabLifeEventsLoader = this.A08;
                C273418w.A0G(contactsTabLifeEventsLoader.A02);
                boolean zA00 = C31351Sk.A00();
                C30217EDn c30217EDn = contactsTabLifeEventsLoader.A04;
                if (c30217EDn != null) {
                    C273418w.A0G(contactsTabLifeEventsLoader.A02);
                    if (zA00) {
                        C1BN.A09();
                        iA08 = C18N.A08(C1CO.A08(), 36600083504174285L);
                    } else {
                        C1BN.A09();
                        iA08 = C18N.A08(C1CO.A08(), 36597407741382469L);
                    }
                    c30217EDn.A04(iA08 + 1, zA00);
                }
                C18P.A18(c1ye);
            }
            if (A03()) {
                ECG.A1L(c1ye, "start", atomicIntegerA15);
                this.A09.A02();
                C18P.A18(c1ye);
            }
            if (A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contactstab.loader.trendingchannels.ContactsTabTrendingChannelsLoader", "start");
                ContactsTabTrendingChannelsLoader contactsTabTrendingChannelsLoader = this.A0A;
                FbUserSession fbUserSession = contactsTabTrendingChannelsLoader.A01;
                ((EE3) C273418w.A0D(contactsTabTrendingChannelsLoader.A02)).A02(fbUserSession, 1 - C0RG.A01.intValue() != 0 ? 3 : 1, ((int) AbstractC50342Jp.A00(fbUserSession)) + 1, C18N.A08(C1CO.A0B(fbUserSession, 0), 36600744929990185L), false, true, false);
            }
            if (A05()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contactstab.loader.trendingcommunities.ContactsTabTrendingCommunitiesLoader", "start");
                ContactsTabTrendingCommunitiesLoader contactsTabTrendingCommunitiesLoader = this.A0B;
                FbUserSession fbUserSession2 = contactsTabTrendingCommunitiesLoader.A00;
                ((EE2) C273418w.A0D(contactsTabTrendingCommunitiesLoader.A01)).A02(fbUserSession2, AbstractC50342Jp.A00(fbUserSession2) + 1, false);
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36396HQv
    public void stop() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.contactstab.loader.ContactsTabLoaderInterfaceSpec", "stop");
        try {
            if (A00()) {
                ECH.A1R(c1ye, "stop", atomicIntegerA15);
                try {
                    try {
                        this.A06.A03();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (A01()) {
                ECH.A1Q(c1ye, "stop", atomicIntegerA15);
                ContactsTabCustomStatusLoader contactsTabCustomStatusLoader = this.A07;
                ((EB7) AbstractC29061Hl.A06(contactsTabCustomStatusLoader.A01, 65623)).DGu(contactsTabCustomStatusLoader.A03);
                C18P.A18(c1ye);
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contactstab.loader.lifeevents.ContactsTabLifeEventsLoader", "stop");
                C30217EDn c30217EDn = this.A08.A04;
                if (c30217EDn != null) {
                    c30217EDn.A03();
                }
                C18P.A18(c1ye);
            }
            if (A03()) {
                ECG.A1L(c1ye, "stop", atomicIntegerA15);
                this.A09.A03();
                C18P.A18(c1ye);
            }
            if (A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contactstab.loader.trendingchannels.ContactsTabTrendingChannelsLoader", "stop");
                ContactsTabTrendingChannelsLoader contactsTabTrendingChannelsLoader = this.A0A;
                ((EE3) C273418w.A0D(contactsTabTrendingChannelsLoader.A02)).A01(contactsTabTrendingChannelsLoader.A01);
            }
            if (A05()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contactstab.loader.trendingcommunities.ContactsTabTrendingCommunitiesLoader", "stop");
                ContactsTabTrendingCommunitiesLoader contactsTabTrendingCommunitiesLoader = this.A0B;
                ((EE2) C273418w.A0D(contactsTabTrendingCommunitiesLoader.A01)).A01(contactsTabTrendingCommunitiesLoader.A00);
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
