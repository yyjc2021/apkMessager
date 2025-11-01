package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.chatsfoldersection.ChatsDrawerFolderImplementation;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.fbshortcutsfoldersection.FacebookShortcutsFolderSection;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.morefoldersection.MoreDrawerFolderImplementation;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.settingsfoldersection.SettingsDrawerFolderSectionImplementation;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeL */
/* loaded from: classes7.dex */
public final class C34728GeL implements InterfaceC164127ld {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public CKX A04;
    public C1YE A05;
    public C22598AoH A06;
    public ChatsDrawerFolderImplementation A07;
    public FacebookShortcutsFolderSection A08;
    public MoreDrawerFolderImplementation A09;
    public SettingsDrawerFolderSectionImplementation A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A04() ? 1 : 0);
            int i3 = A1N;
            if (A01()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A03()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A02()) {
                i5 = i4 + 1;
            }
            this.A00 = i5;
            i2 = i5;
        }
        return i2;
    }

    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.navigation.drawerfoldersections.chatsfoldersection.ChatsDrawerFolderImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.plugins.drawerfoldersections.NavigationDrawerfoldersectionsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33598FsG.A00 != i || (bool = AbstractC33598FsG.A01) == null) ? AbstractC33598FsG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        this.A07 = new ChatsDrawerFolderImplementation(this.A01, this.A02, this.A04, this.A06);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0B = obj;
                } catch (Exception e) {
                    this.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0B != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x007f A[Catch: Exception -> 0x0084, all -> 0x008a, TryCatch #1 {Exception -> 0x0084, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x004e, B:59:0x007a, B:61:0x0081, B:60:0x007f, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:73:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.navigation.drawerfoldersections.fbshortcutsfoldersection.FacebookShortcutsFolderSection");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.plugins.drawerfoldersections.NavigationDrawerfoldersectionsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33598FsG.A00 != i || (bool = AbstractC33598FsG.A01) == null) ? AbstractC33598FsG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A02;
                        C24750yX.A0G(fbUserSession, 0);
                        if (C18N.A1X(ECF.A0w(99777), 2378185823440610478L)) {
                            Context context = this.A01;
                            C22598AoH c22598AoH = this.A06;
                            CKX ckx = this.A04;
                            AbstractC93764aE.A0k(1, context, c22598AoH, ckx);
                            FacebookShortcutsFolderSection facebookShortcutsFolderSection = new FacebookShortcutsFolderSection();
                            facebookShortcutsFolderSection.A00 = context;
                            facebookShortcutsFolderSection.A01 = fbUserSession;
                            facebookShortcutsFolderSection.A05 = c22598AoH;
                            facebookShortcutsFolderSection.A02 = ckx;
                            facebookShortcutsFolderSection.A04 = new C35235Gnu(facebookShortcutsFolderSection, 1);
                            facebookShortcutsFolderSection.A06 = C17700kr.A00;
                            facebookShortcutsFolderSection.A03 = (C124205t1) C272118f.A01(99777);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = facebookShortcutsFolderSection;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0C = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:56:0x004e A[Catch: Exception -> 0x0053, all -> 0x0059, TryCatch #1 {Exception -> 0x0053, blocks: (B:41:0x0012, B:43:0x0016, B:45:0x001c, B:53:0x0036, B:55:0x003e, B:57:0x0050, B:56:0x004e, B:46:0x0021, B:48:0x0027, B:50:0x002b, B:51:0x0030), top: B:69:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.navigation.drawerfoldersections.morefoldersection.MoreDrawerFolderImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.plugins.drawerfoldersections.NavigationDrawerfoldersectionsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33598FsG.A00 != i || (bool = AbstractC33598FsG.A01) == null) ? AbstractC33598FsG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A02;
                        if (MoreDrawerFolderImplementation.A01(fbUserSession)) {
                            this.A09 = new MoreDrawerFolderImplementation(this.A01, fbUserSession, this.A04, this.A06);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0D = obj;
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

    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.navigation.drawerfoldersections.settingsfoldersection.SettingsDrawerFolderSectionImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.plugins.drawerfoldersections.NavigationDrawerfoldersectionsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33598FsG.A00 != i || (bool = AbstractC33598FsG.A01) == null) ? AbstractC33598FsG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        this.A0A = AbstractC33221Flx.A00(this.A01, this.A02, this.A06);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0E = obj;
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

    @Override // p000X.InterfaceC164127ld
    public ArrayList ApH() {
        EnumC32465FLh enumC32465FLh;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.navigation.drawer.folder.foldersection.HomeDrawerFolderSectionInterfaceSpec", "getFolderSection");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            if (A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.navigation.drawerfoldersections.settingsfoldersection.SettingsDrawerFolderSectionImplementation", "getFolderSection");
                try {
                    try {
                        arrayListA0u.add(this.A0A.A00());
                        C18P.A18(c1ye);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.navigation.drawerfoldersections.chatsfoldersection.ChatsDrawerFolderImplementation", "getFolderSection");
                arrayListA0u.add(this.A07.A00());
                C18P.A18(c1ye);
            }
            if (A03()) {
                ECH.A1P(c1ye, "getFolderSection", atomicIntegerA15);
                arrayListA0u.add(this.A09.A02());
                C18P.A18(c1ye);
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.navigation.drawerfoldersections.fbshortcutsfoldersection.FacebookShortcutsFolderSection", "getFolderSection");
                FacebookShortcutsFolderSection facebookShortcutsFolderSection = this.A08;
                Integer num = C0RG.A15;
                String string = facebookShortcutsFolderSection.A00.getString(2132022592);
                List<C46109LqY> list = facebookShortcutsFolderSection.A06;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (C46109LqY c46109LqY : list) {
                    CKX ckx = facebookShortcutsFolderSection.A02;
                    Context context = facebookShortcutsFolderSection.A00;
                    AbstractC93764aE.A13(c46109LqY, ckx, context);
                    long j = c46109LqY.A00;
                    if (j == 1606854132932955L) {
                        enumC32465FLh = EnumC32465FLh.A06;
                    } else if (j == 2392950137L) {
                        enumC32465FLh = EnumC32465FLh.A07;
                    } else if (j == 2361831622L) {
                        enumC32465FLh = EnumC32465FLh.A05;
                    } else if (j == 513746992167374L) {
                        enumC32465FLh = EnumC32465FLh.A04;
                    } else if (j == 156413425187200L) {
                        enumC32465FLh = EnumC32465FLh.A02;
                    } else if (j == 2344061033L) {
                        enumC32465FLh = EnumC32465FLh.A03;
                    }
                    String string2 = enumC32465FLh.title;
                    if (string2 == null) {
                        string2 = context.getString(2132023577, c46109LqY.A01);
                        C24750yX.A0C(string2);
                    }
                    arrayListA0t.add(new BRJ(context, ckx, enumC32465FLh.icon, enumC32465FLh.key, ECF.A12(), null, string2, null));
                }
                arrayListA0u.add(new BRK(null, num, C0RG.A01, string, null, null, AbstractC12100Xa.A0p(arrayListA0t, C18N.A08(AbstractC93734aB.A0o(facebookShortcutsFolderSection.A01, 0), 72624289203684952L)), false));
            }
            while (arrayListA0u.size() < A00()) {
                arrayListA0u.add(null);
            }
            return arrayListA0u;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC164127ld
    public void DDt() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.navigation.drawer.folder.foldersection.HomeDrawerFolderSectionInterfaceSpec", "subscribe");
        try {
            try {
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.drawerfoldersections.settingsfoldersection.SettingsDrawerFolderSectionImplementation", "subscribe");
                    try {
                        this.A0A.A03.A00.A00.DDt();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.drawerfoldersections.chatsfoldersection.ChatsDrawerFolderImplementation", "subscribe");
                    ChatsDrawerFolderImplementation chatsDrawerFolderImplementation = this.A07;
                    chatsDrawerFolderImplementation.A04.A04(chatsDrawerFolderImplementation.A01, chatsDrawerFolderImplementation.A03);
                    chatsDrawerFolderImplementation.A06.A00.A00.DDt();
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    ECH.A1P(c1ye, "subscribe", atomicIntegerA15);
                    this.A09.A03();
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.drawerfoldersections.fbshortcutsfoldersection.FacebookShortcutsFolderSection", "subscribe");
                    FacebookShortcutsFolderSection facebookShortcutsFolderSection = this.A08;
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A06("product_folder", "ALL_BLENDED");
                    graphQlQueryParamSetA0U.A06("query_source", "PLAZA");
                    graphQlQueryParamSetA0U.A06("locale", facebookShortcutsFolderSection.A00.getResources().getConfiguration().locale.toString());
                    C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31251EjX.class, null, "ShortcutsOrderQuery", null, "fbandroid", null, -218410190, 0, 459849583L, 459849583L, false, true));
                    FbUserSession fbUserSession = facebookShortcutsFolderSection.A01;
                    c84793wtA0F.A0B(C18N.A0B(AbstractC93734aB.A0o(fbUserSession, 0), 72624289203816025L));
                    C1OB c1obA02 = C1O9.A02(fbUserSession);
                    AbstractC93734aB.A1N(c84793wtA0F, 612618412962237L);
                    C1E6.A0D(EDM.A00(facebookShortcutsFolderSection, 54), c1obA02.A06(c84793wtA0F));
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC164127ld
    public void DHE() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.navigation.drawer.folder.foldersection.HomeDrawerFolderSectionInterfaceSpec", "unsubscribe");
        try {
            if (A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.navigation.drawerfoldersections.settingsfoldersection.SettingsDrawerFolderSectionImplementation", "unsubscribe");
                try {
                    try {
                        this.A0A.A03.A00.A00.DHE();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.navigation.drawerfoldersections.chatsfoldersection.ChatsDrawerFolderImplementation", "unsubscribe");
                ChatsDrawerFolderImplementation chatsDrawerFolderImplementation = this.A07;
                chatsDrawerFolderImplementation.A04.A03(chatsDrawerFolderImplementation.A01, chatsDrawerFolderImplementation.A03);
                chatsDrawerFolderImplementation.A06.A00.A00.DHE();
            }
            if (A03()) {
                ECH.A1P(c1ye, "unsubscribe", atomicIntegerA15);
                this.A09.A04();
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
