package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.messaging.navigation.plugins.communities.fbcommunitiesdrawerfolder.FbCommunitiesDrawerFolderImplementation;
import com.facebook.messaging.navigation.plugins.communities.standalonecommunitiesdrawerfolder.StandaloneCommunitiesDrawerFolderImplementation;
import com.facebook.messaging.navigation.plugins.communities.zerochatsuggestioncommunitiesdrawerfolder.ZeroChatSuggestionCommunitiesDrawerFolderImplementation;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.chatsfoldersection.ChatsDrawerFolderImplementation;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.morefoldersection.MoreDrawerFolderImplementation;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.settingsfoldersection.SettingsDrawerFolderSectionImplementation;
import com.facebook.messaging.navigation.plugins.travel.traveldrawerfolder.TravelDrawerFolderImplementation;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public final class EM0 implements InterfaceC164127ld {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public CKX A04;
    public C1YE A05;
    public C22598AoH A06;
    public FbCommunitiesDrawerFolderImplementation A07;
    public StandaloneCommunitiesDrawerFolderImplementation A08;
    public ZeroChatSuggestionCommunitiesDrawerFolderImplementation A09;
    public ChatsDrawerFolderImplementation A0A;
    public MoreDrawerFolderImplementation A0B;
    public SettingsDrawerFolderSectionImplementation A0C;
    public TravelDrawerFolderImplementation A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A06() ? 1 : 0);
            int i3 = A1N;
            if (A04()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A05()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A02()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A01()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A03()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A07()) {
                i8 = i7 + 1;
            }
            this.A00 = i8;
            i2 = i8;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0052 A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:42:0x0016, B:44:0x001a, B:46:0x0020, B:54:0x003a, B:56:0x0042, B:58:0x0054, B:57:0x0052, B:47:0x0025, B:49:0x002b, B:51:0x002f, B:52:0x0034), top: B:70:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = AbstractC165597oP.A00(18);
            c1ye.A02("messaging.navigation.communities.fbcommunitiesdrawerfolder.FbCommunitiesDrawerFolderImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33596FsE.A00 != i || (bool = AbstractC33596FsE.A01) == null) ? AbstractC33596FsE.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A02;
                        if (AbstractC33219Flv.A00(fbUserSession)) {
                            this.A07 = new FbCommunitiesDrawerFolderImplementation(this.A01, fbUserSession, this.A04, this.A06);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0E = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:57:0x003b A[Catch: Exception -> 0x0071, all -> 0x0077, TryCatch #1 {Exception -> 0x0071, blocks: (B:44:0x0016, B:46:0x001a, B:48:0x0020, B:58:0x003e, B:60:0x0059, B:62:0x005f, B:63:0x006e, B:57:0x003b, B:49:0x0025, B:51:0x002b, B:53:0x002f, B:54:0x0034), top: B:75:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = AbstractC165597oP.A00(18);
            c1ye.A02("messaging.navigation.communities.standalonecommunitiesdrawerfolder.StandaloneCommunitiesDrawerFolderImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33596FsE.A00 != i || (bool = AbstractC33596FsE.A01) == null) ? AbstractC33596FsE.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A02;
                        C24750yX.A0G(fbUserSession, 0);
                        C41121qz c41121qz = (C41121qz) C272118f.A01(83029);
                        if (ECI.A0L().A03(fbUserSession, 66) && c41121qz.A00()) {
                            this.A08 = new StandaloneCommunitiesDrawerFolderImplementation(this.A01, fbUserSession, this.A04, this.A06);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0F = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:57:0x0052 A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:42:0x0016, B:44:0x001a, B:46:0x0020, B:54:0x003a, B:56:0x0042, B:58:0x0054, B:57:0x0052, B:47:0x0025, B:49:0x002b, B:51:0x002f, B:52:0x0034), top: B:70:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = AbstractC165597oP.A00(18);
            c1ye.A02("messaging.navigation.communities.zerochatsuggestioncommunitiesdrawerfolder.ZeroChatSuggestionCommunitiesDrawerFolderImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33596FsE.A00 != i || (bool = AbstractC33596FsE.A01) == null) ? AbstractC33596FsE.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A02;
                        if (AbstractC33220Flw.A00(fbUserSession)) {
                            this.A09 = new ZeroChatSuggestionCommunitiesDrawerFolderImplementation(this.A01, fbUserSession, this.A04, this.A06);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0G = obj;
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

    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0H == null) {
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
                        this.A0A = new ChatsDrawerFolderImplementation(this.A01, this.A02, this.A04, this.A06);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0H = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:56:0x004e A[Catch: Exception -> 0x0053, all -> 0x0059, TryCatch #1 {Exception -> 0x0053, blocks: (B:41:0x0012, B:43:0x0016, B:45:0x001c, B:53:0x0036, B:55:0x003e, B:57:0x0050, B:56:0x004e, B:46:0x0021, B:48:0x0027, B:50:0x002b, B:51:0x0030), top: B:69:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0I == null) {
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
                            this.A0B = new MoreDrawerFolderImplementation(this.A01, fbUserSession, this.A04, this.A06);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0I = obj;
                    }
                } catch (Exception e) {
                    this.A0I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0I != C1Y5.A03;
    }

    private boolean A06() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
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
                        this.A0C = AbstractC33221Flx.A00(this.A01, this.A02, this.A06);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0J = obj;
                } catch (Exception e) {
                    this.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x003b A[Catch: Exception -> 0x0061, all -> 0x0067, TryCatch #1 {Exception -> 0x0061, blocks: (B:42:0x0016, B:44:0x001a, B:46:0x0020, B:56:0x003e, B:58:0x0051, B:59:0x005e, B:55:0x003b, B:47:0x0025, B:49:0x002b, B:51:0x002f, B:52:0x0034), top: B:71:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = AbstractC165597oP.A00(89);
            c1ye.A02("messaging.navigation.travel.traveldrawerfolder.TravelDrawerFolderImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33601FsJ.A00 != i || (bool = AbstractC33601FsJ.A01) == null) ? AbstractC33601FsJ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A02;
                        if (C18N.A1X(C1CO.A0B(fbUserSession, 1), 36319312902044854L)) {
                            this.A0D = new TravelDrawerFolderImplementation(context, fbUserSession, this.A04, this.A06);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0K = obj;
                    }
                } catch (Exception e) {
                    this.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0K != C1Y5.A03;
    }

    @Override // p000X.InterfaceC164127ld
    public ArrayList ApH() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.navigation.drawer.folder.foldersection.HomeDrawerFolderSectionInterfaceSpec", "getFolderSection");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            try {
                if (A06()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.drawerfoldersections.settingsfoldersection.SettingsDrawerFolderSectionImplementation", "getFolderSection");
                    try {
                        arrayListA0u.add(this.A0C.A00());
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.drawerfoldersections.chatsfoldersection.ChatsDrawerFolderImplementation", "getFolderSection");
                    arrayListA0u.add(this.A0A.A00());
                    C18P.A18(c1ye);
                }
                if (A05()) {
                    ECH.A1P(c1ye, "getFolderSection", atomicIntegerA15);
                    arrayListA0u.add(this.A0B.A02());
                    C18P.A18(c1ye);
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.communities.standalonecommunitiesdrawerfolder.StandaloneCommunitiesDrawerFolderImplementation", "getFolderSection");
                    StandaloneCommunitiesDrawerFolderImplementation standaloneCommunitiesDrawerFolderImplementation = this.A08;
                    arrayListA0u.add(((C22750Ar1) C273418w.A0D(standaloneCommunitiesDrawerFolderImplementation.A01)).A00(standaloneCommunitiesDrawerFolderImplementation.A00, CommunityMessagingCommunityType.A03, standaloneCommunitiesDrawerFolderImplementation.A02));
                    C18P.A18(c1ye);
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.communities.fbcommunitiesdrawerfolder.FbCommunitiesDrawerFolderImplementation", "getFolderSection");
                    FbCommunitiesDrawerFolderImplementation fbCommunitiesDrawerFolderImplementation = this.A07;
                    arrayListA0u.add(((C22750Ar1) C273418w.A0D(fbCommunitiesDrawerFolderImplementation.A01)).A00(fbCommunitiesDrawerFolderImplementation.A00, CommunityMessagingCommunityType.A02, fbCommunitiesDrawerFolderImplementation.A02));
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.communities.zerochatsuggestioncommunitiesdrawerfolder.ZeroChatSuggestionCommunitiesDrawerFolderImplementation", "getFolderSection");
                    arrayListA0u.add(this.A09.A00());
                    C18P.A18(c1ye);
                }
                if (A07()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.travel.traveldrawerfolder.TravelDrawerFolderImplementation", "getFolderSection");
                    arrayListA0u.add(this.A0D.A01());
                }
                while (arrayListA0u.size() < A00()) {
                    arrayListA0u.add(null);
                }
                return arrayListA0u;
            } finally {
                C18P.A18(c1ye);
            }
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
                if (A06()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.drawerfoldersections.settingsfoldersection.SettingsDrawerFolderSectionImplementation", "subscribe");
                    try {
                        this.A0C.A03.A00.A00.DDt();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.drawerfoldersections.chatsfoldersection.ChatsDrawerFolderImplementation", "subscribe");
                    ChatsDrawerFolderImplementation chatsDrawerFolderImplementation = this.A0A;
                    chatsDrawerFolderImplementation.A04.A04(chatsDrawerFolderImplementation.A01, chatsDrawerFolderImplementation.A03);
                    chatsDrawerFolderImplementation.A06.A00.A00.DDt();
                    C18P.A18(c1ye);
                }
                if (A05()) {
                    ECH.A1P(c1ye, "subscribe", atomicIntegerA15);
                    this.A0B.A03();
                    C18P.A18(c1ye);
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.communities.standalonecommunitiesdrawerfolder.StandaloneCommunitiesDrawerFolderImplementation", "subscribe");
                    StandaloneCommunitiesDrawerFolderImplementation standaloneCommunitiesDrawerFolderImplementation = this.A08;
                    ((C22750Ar1) C273418w.A0D(standaloneCommunitiesDrawerFolderImplementation.A01)).A01(standaloneCommunitiesDrawerFolderImplementation.A00, CommunityMessagingCommunityType.A03, standaloneCommunitiesDrawerFolderImplementation.A03);
                    C18P.A18(c1ye);
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.communities.fbcommunitiesdrawerfolder.FbCommunitiesDrawerFolderImplementation", "subscribe");
                    FbCommunitiesDrawerFolderImplementation fbCommunitiesDrawerFolderImplementation = this.A07;
                    ((C22750Ar1) C273418w.A0D(fbCommunitiesDrawerFolderImplementation.A01)).A01(fbCommunitiesDrawerFolderImplementation.A00, CommunityMessagingCommunityType.A02, fbCommunitiesDrawerFolderImplementation.A03);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.communities.zerochatsuggestioncommunitiesdrawerfolder.ZeroChatSuggestionCommunitiesDrawerFolderImplementation", "subscribe");
                    this.A09.A01();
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
            try {
                if (A06()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.drawerfoldersections.settingsfoldersection.SettingsDrawerFolderSectionImplementation", "unsubscribe");
                    try {
                        this.A0C.A03.A00.A00.DHE();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.drawerfoldersections.chatsfoldersection.ChatsDrawerFolderImplementation", "unsubscribe");
                    ChatsDrawerFolderImplementation chatsDrawerFolderImplementation = this.A0A;
                    chatsDrawerFolderImplementation.A04.A03(chatsDrawerFolderImplementation.A01, chatsDrawerFolderImplementation.A03);
                    chatsDrawerFolderImplementation.A06.A00.A00.DHE();
                    C18P.A18(c1ye);
                }
                if (A05()) {
                    ECH.A1P(c1ye, "unsubscribe", atomicIntegerA15);
                    this.A0B.A04();
                    C18P.A18(c1ye);
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.communities.standalonecommunitiesdrawerfolder.StandaloneCommunitiesDrawerFolderImplementation", "unsubscribe");
                    ((C22750Ar1) C273418w.A0D(this.A08.A01)).A03(CommunityMessagingCommunityType.A03);
                    C18P.A18(c1ye);
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.communities.fbcommunitiesdrawerfolder.FbCommunitiesDrawerFolderImplementation", "unsubscribe");
                    ((C22750Ar1) C273418w.A0D(this.A07.A01)).A03(CommunityMessagingCommunityType.A02);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.communities.zerochatsuggestioncommunitiesdrawerfolder.ZeroChatSuggestionCommunitiesDrawerFolderImplementation", "unsubscribe");
                    ZeroChatSuggestionCommunitiesDrawerFolderImplementation zeroChatSuggestionCommunitiesDrawerFolderImplementation = this.A09;
                    ListenableFuture listenableFuture = zeroChatSuggestionCommunitiesDrawerFolderImplementation.A04;
                    if (listenableFuture != null) {
                        listenableFuture.cancel(true);
                    }
                    zeroChatSuggestionCommunitiesDrawerFolderImplementation.A04 = null;
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
