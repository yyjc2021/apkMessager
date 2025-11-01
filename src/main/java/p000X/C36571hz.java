package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.1hz */
/* loaded from: classes2.dex */
public final class C36571hz {
    public static final C36591i1 A0G = C36591i1.A00("thread_tile_data_factory", "thread_no_participants");
    public final FbUserSession A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final Context A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;

    public C36571hz(FbUserSession fbUserSession) {
        this.A0D = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A0A = new C271818c(16782);
        this.A01 = new C271818c(32880);
        this.A06 = new C271818c(68201);
        this.A0E = new C271818c(67978);
        this.A08 = new C271818c(68311);
        this.A04 = new C271918d(68121);
        this.A0C = new C271918d(66147);
        this.A0F = new C271918d(67416);
        this.A05 = new C271818c(65608);
        this.A02 = new C271918d(68485);
        this.A03 = new C271818c(163937);
        Integer num = C1C7.A00;
        this.A07 = new C29931Lm(fbUserSession, 16774);
        this.A0B = new C29931Lm(fbUserSession, 16785);
        this.A09 = new C29931Lm(fbUserSession, 65744);
        this.A00 = fbUserSession;
    }

    private Uri A00() {
        int iA04 = ((C45761zk) C272118f.A01(16710)).A04(EnumC34131dQ.A5w);
        Resources resources = this.A0D.getResources();
        return new Uri.Builder().scheme("android.resource").authority(resources.getResourcePackageName(iA04)).appendPath(resources.getResourceTypeName(iA04)).appendPath(resources.getResourceEntryName(iA04)).build();
    }

    private C3UA A01(C51332Ox c51332Ox) {
        C4MP c4mp = (C4MP) AbstractC272018e.A05(115486);
        Context contextA00 = FbInjector.A00();
        FbUserSession fbUserSession = this.A00;
        AbstractC272018e.A0F(c4mp);
        try {
            C24750yX.A0G(contextA00, 1);
            C3UA c3ua = new C3UA();
            c3ua.A00 = contextA00;
            c3ua.A02 = C273318u.A01(contextA00, 99623);
            c3ua.A03 = c51332Ox;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P(" fbUserSession cannot be null!");
            }
            c3ua.A01 = fbUserSession;
            c3ua.A04 = new C35875H5n(fbUserSession, c3ua);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3ua;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    private C51162Od A02(Uri uri, ThreadSummary threadSummary, EnumC51172Oe enumC51172Oe, String str, boolean z, boolean z2) {
        C51162Od c51162Od = new C51162Od();
        c51162Od.A03 = (C51182Of) this.A0A.get();
        c51162Od.A01(A05(threadSummary, enumC51172Oe, str, z, z2));
        c51162Od.A01 = uri;
        EnumC28011By enumC28011By = threadSummary.A0c;
        boolean z3 = false;
        if (enumC28011By != null) {
            boolean z4 = ThreadKey.A0a(threadSummary.A0i);
            if (enumC28011By == EnumC28011By.A0F || (enumC28011By == EnumC28011By.A0E && !z4)) {
                z3 = true;
            }
        }
        c51162Od.A0B = z3;
        return c51162Od;
    }

    @NeverInline
    public static C51162Od A03(C36571hz c36571hz) {
        C51162Od c51162Od = new C51162Od();
        c51162Od.A03 = (C51182Of) c36571hz.A0A.get();
        return c51162Od;
    }

    public static InterfaceC78183kB A04(ThreadSummary threadSummary, C36571hz c36571hz, int i, boolean z, boolean z2) {
        C51332Ox c51332OxA0H = c36571hz.A0H(threadSummary, null, XplatRemoteAsset.UNKNOWN, i, z, z2, false);
        Uri uri = threadSummary.A0Q;
        if (uri == null || !threadSummary.A0i.A17()) {
            return c51332OxA0H;
        }
        AbstractC272018e.A05(147911);
        C3UB c3ub = new C3UB();
        c3ub.A00 = uri;
        c3ub.A01 = c51332OxA0H;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3ub;
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x009c, code lost:
    
        if (r7.A04 > 0) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private EnumC51172Oe A05(ThreadSummary threadSummary, EnumC51172Oe enumC51172Oe, String str, boolean z, boolean z2) {
        if (enumC51172Oe != null) {
            return enumC51172Oe;
        }
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A15() && !"universal_search".equals(str) && !"omnipicker".equals(str) && !"broadcast_flow".equals(str)) {
            if (!z2 || !A0A(threadSummary)) {
                if (!z || !A0B(threadSummary, "bottom_sharesheet_suggestions")) {
                }
                return EnumC51172Oe.A0a;
            }
            return EnumC51172Oe.A01;
        }
        C272118f.A01(67864);
        EnumC28011By enumC28011By = threadSummary.A0c;
        if (enumC28011By != null && enumC28011By == EnumC28011By.A0E && !str.equals("universal_search")) {
            FbUserSession fbUserSession = this.A00;
            C24750yX.A0G(fbUserSession, 0);
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320820435436417L) || C57282hQ.A00(fbUserSession)) {
            }
            return EnumC51172Oe.A0T;
        }
        if (!z || !A0B(threadSummary, str)) {
            if (z2) {
                if (!A0A(threadSummary)) {
                    C272118f.A01(67864);
                    if (threadKey.A17()) {
                        if (!threadSummary.A2W) {
                            if (C57282hQ.A00(this.A00)) {
                            }
                        }
                    }
                }
                return EnumC51172Oe.A01;
            }
            this.A0C.get();
            return EnumC51172Oe.A0T;
        }
        return EnumC51172Oe.A0a;
    }

    @NeverInline
    public static ImmutableList A06(ThreadSummary threadSummary) {
        Uri uri;
        ImmutableList immutableList = threadSummary.A18;
        if (immutableList != null) {
            return immutableList;
        }
        Uri uri2 = threadSummary.A0S;
        if (uri2 == null || (uri = threadSummary.A0Q) == null) {
            return null;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) uri);
        builder.add((Object) uri2);
        return builder.build();
    }

    public static ImmutableList A07(C36571hz c36571hz, ImmutableList immutableList, boolean z) {
        ArrayList arrayListA00 = ((C51302Ou) c36571hz.A0F.get()).A00(c36571hz.A00, immutableList);
        ImmutableList.Builder builder = ImmutableList.builder();
        int iMin = Math.min(3, arrayListA00.size());
        for (int i = 0; i < iMin; i++) {
            builder.add((Object) ((ParticipantInfo) arrayListA00.get(i)).A0G);
        }
        if (iMin < 3 && z) {
            builder.add(AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 66271));
        }
        return builder.build();
    }

    public static ImmutableList A08(List list) {
        ImmutableList.Builder builder = ImmutableList.builder();
        int iMin = Math.min(list.size(), 3);
        for (int i = 0; i < iMin; i++) {
            builder.add(list.get(i));
        }
        return builder.build();
    }

    public static void A09(ThreadSummary threadSummary, C36571hz c36571hz, int i) {
        C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
        if (C66242zE.A00 == null) {
            synchronized (C66242zE.class) {
                if (C66242zE.A00 == null) {
                    C66242zE.A00 = new C66242zE(c35291fi);
                }
            }
        }
        C66242zE c66242zE = C66242zE.A00;
        C63082tI c63082tIA3v = c66242zE.A00.A3v(A0G);
        if (c63082tIA3v.A0F()) {
            c63082tIA3v.A0D("thread_type", threadSummary.A0i.A06.name());
            c63082tIA3v.A0B("is_self_participant", Boolean.valueOf(((C2NJ) c36571hz.A07.get()).A0F(threadSummary)));
            c63082tIA3v.A0C("raw_participant_count", Integer.valueOf(threadSummary.A1B.size()));
            c63082tIA3v.A0C("participant_count", Integer.valueOf(i));
            c63082tIA3v.A09();
        }
    }

    private boolean A0A(ThreadSummary threadSummary) {
        C0M4 c0m4 = this.A08;
        if (c0m4.get() == null) {
            throw AnonymousClass001.A0R("Badges experiment helper cannot be null");
        }
        c0m4.get();
        AnonymousClass066.A01(c0m4.get(), "Badges experiment helper cannot be null");
        if (threadSummary.A1B.size() > 1000) {
            return false;
        }
        C51222Ok c51222Ok = (C51222Ok) C1C7.A04(this.A00, 16783);
        if (c51222Ok.A02(threadSummary)) {
            return true;
        }
        boolean z = threadSummary.A04 > 0;
        c51222Ok.A03.get();
        return ThreadKey.A0a(threadSummary.A0i) && threadSummary.A2W && z;
    }

    private boolean A0B(ThreadSummary threadSummary, String str) {
        C51272Or c51272Or = (C51272Or) C1C7.A04(this.A00, 16784);
        return !c51272Or.A00(((C2NJ) c51272Or.A01.get()).A09(threadSummary)).isEmpty() && "bottom_sharesheet_suggestions".equals(str);
    }

    public Uri A0C(ThreadSummary threadSummary) {
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey != null && threadKey.A1O()) {
            return A00();
        }
        String str = threadSummary.A1v;
        if (str == null && threadSummary.A0S == null) {
            return null;
        }
        Uri uriBuild = threadSummary.A0S;
        if (uriBuild == null || C0CU.A02(uriBuild)) {
            Uri.Builder builderA01 = ((C83353tw) this.A01.get()).A01(null);
            builderA01.appendQueryParameter("tid", AbstractC10760Rg.A0W("t_", threadKey.A0w()));
            if (str != null) {
                builderA01.appendQueryParameter("hash", str);
            }
            uriBuild = builderA01.build();
        }
        if (uriBuild.isAbsolute()) {
            return uriBuild;
        }
        return null;
    }

    public C51332Ox A0D() {
        C51162Od c51162Od = new C51162Od();
        c51162Od.A03 = (C51182Of) this.A0A.get();
        c51162Od.A0A = true;
        return c51162Od.A00();
    }

    public C51332Ox A0E(Uri uri, EnumC51172Oe enumC51172Oe) {
        C51162Od c51162OdA03 = A03(this);
        c51162OdA03.A01 = uri;
        c51162OdA03.A04 = enumC51172Oe;
        return c51162OdA03.A00();
    }

    public C51332Ox A0F(Uri uri, List list) {
        C51162Od c51162OdA03 = A03(this);
        if (uri != null) {
            c51162OdA03.A01 = uri;
        } else {
            c51162OdA03.A07 = A08(list);
        }
        return c51162OdA03.A00();
    }

    public C51332Ox A0G(ThreadSummary threadSummary, int i, boolean z, boolean z2) {
        return A0H(threadSummary, null, XplatRemoteAsset.UNKNOWN, i, z, z2, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:198:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x031f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C51332Ox A0H(ThreadSummary threadSummary, EnumC51172Oe enumC51172Oe, String str, int i, boolean z, boolean z2, boolean z3) {
        ImmutableList immutableListA06;
        C51162Od c51162Od;
        ImmutableList immutableListA07;
        EnumC51172Oe enumC51172OeA05;
        EnumC51172Oe enumC51172Oe2;
        AnonymousClass066.A01(this.A0E.get(), "Gating util cannot be null");
        Uri uriA0C = A0C(threadSummary);
        if (uriA0C != null) {
            C24750yX.A0G(threadSummary, 0);
            Uri uri = threadSummary.A0P;
            if (uri != null) {
                c51162Od = A02(uriA0C, threadSummary, enumC51172Oe, str, z, z2);
                c51162Od.A00 = uri;
            } else {
                boolean zA0a = ThreadKey.A0a(threadSummary.A0i);
                if (zA0a && str.equals("broadcast_flow") && A06(threadSummary) != null) {
                    this.A06.get();
                } else {
                    if (zA0a) {
                        if (!str.equals("universal_search") || threadSummary.A0Q == null || A06(threadSummary) == null) {
                            if (str.equals("activity_tab") && A06(threadSummary) != null) {
                                C24750yX.A0G(this.A00, 0);
                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319269952765097L)) {
                                }
                            } else if (str.equals("inbox_subtab") && A06(threadSummary) != null && ((C35701gQ) this.A03.get()).A04(this.A00)) {
                            }
                        }
                    }
                    c51162Od = A02(uriA0C, threadSummary, enumC51172Oe, str, z, z2);
                }
                if (A06(threadSummary) != null) {
                    immutableListA06 = A06(threadSummary);
                    AnonymousClass066.A01(immutableListA06, "uri list shouldn't be null for community chats");
                    c51162Od = A03(this);
                    c51162Od.A0B = true;
                    c51162Od.A01(A05(threadSummary, enumC51172Oe, str, z, z2));
                    C24750yX.A0G(immutableListA06, 0);
                    c51162Od.A06 = immutableListA06;
                }
                c51162Od = A02(uriA0C, threadSummary, enumC51172Oe, str, z, z2);
            }
        } else {
            C24750yX.A0G(threadSummary, 0);
            ImmutableList immutableList = threadSummary.A16;
            if (immutableList == null || immutableList.isEmpty()) {
                immutableListA06 = threadSummary.A1A;
                if (immutableListA06 == null || immutableListA06.isEmpty()) {
                    ImmutableList immutableListA05 = threadSummary.A1B;
                    int size = immutableListA05.size();
                    c51162Od = new C51162Od();
                    c51162Od.A03 = (C51182Of) this.A0A.get();
                    if (size == 1) {
                        ParticipantInfo participantInfo = ((ThreadParticipant) immutableListA05.get(0)).A05;
                        this.A0C.get();
                        ThreadKey threadKey = threadSummary.A0i;
                        if (enumC51172Oe != null) {
                            c51162Od.A04 = enumC51172Oe;
                        }
                        if (ThreadKey.A0Y(threadKey)) {
                            c51162Od.A01(EnumC51172Oe.A0T);
                        }
                        UserKey userKey = participantInfo.A0G;
                        C24750yX.A0G(userKey, 0);
                        c51162Od.A07 = ImmutableList.m411of((Object) userKey);
                        c51162Od.A02(participantInfo.A0A.A00);
                    } else {
                        ThreadKey threadKey2 = threadSummary.A0i;
                        if (size == 2) {
                            C0M4 c0m4 = this.A07;
                            if (!((C2NJ) c0m4.get()).A0F(threadSummary) || ((threadKey2 != null && threadKey2.A14()) || ThreadKey.A0m(threadKey2) || ThreadKey.A0o(threadKey2) || ThreadKey.A0b(threadKey2) || ThreadKey.A0j(threadKey2) || ThreadKey.A0V(threadKey2))) {
                                if (size == 2) {
                                    C0M4 c0m42 = this.A07;
                                    boolean z4 = true;
                                    if (!((C2NJ) c0m42.get()).A0F(threadSummary)) {
                                        z4 = false;
                                        c0m42 = this.A07;
                                        C2NJ c2nj = (C2NJ) c0m42.get();
                                        if (threadKey2.A06 == C2M9.A0M) {
                                            ThreadParticipant threadParticipantA03 = C2NJ.A03(c2nj, threadSummary);
                                            immutableListA05 = threadParticipantA03 != null ? ImmutableList.m411of((Object) threadParticipantA03) : ImmutableList.m410of();
                                        } else {
                                            immutableListA05 = C2NJ.A05(c2nj, threadSummary);
                                        }
                                    }
                                    boolean z5 = ThreadKey.A0m(threadKey2) || ThreadKey.A0V(threadKey2);
                                    c0m42.get();
                                    ImmutableList immutableListA062 = C2NJ.A06(immutableListA05, z5);
                                    if (!ThreadKey.A0V(threadKey2)) {
                                        if (z2 && A0A(threadSummary)) {
                                        }
                                        if (z) {
                                            if (A0B(threadSummary, str)) {
                                            }
                                        }
                                        if (this.A0B.get() == null) {
                                        }
                                    } else if (!z2 || !A0A(threadSummary)) {
                                        if (z) {
                                            if (A0B(threadSummary, "bottom_sharesheet_suggestions")) {
                                                c51162Od.A01(EnumC51172Oe.A0a);
                                            }
                                            if (A0B(threadSummary, str)) {
                                                c51162Od.A01(EnumC51172Oe.A0a);
                                            }
                                        }
                                        if (this.A0B.get() == null) {
                                            throw AnonymousClass001.A0R("Tile factory cannot be null");
                                        }
                                        this.A04.get();
                                        if (enumC51172Oe != null) {
                                            c51162Od.A04 = enumC51172Oe;
                                        }
                                        if (immutableListA05.size() < 2) {
                                            A09(threadSummary, this, immutableListA05.size());
                                            c51162Od.A0A = true;
                                        } else {
                                            if (z3) {
                                                ImmutableList.Builder builder = ImmutableList.builder();
                                                C4GG it = immutableListA062.iterator();
                                                while (it.hasNext()) {
                                                    builder.add((Object) ((ParticipantInfo) it.next()).A0G);
                                                }
                                                immutableListA07 = builder.build();
                                            } else {
                                                immutableListA07 = A07(this, immutableListA062, !z4);
                                            }
                                            c51162Od.A07 = immutableListA07;
                                        }
                                    }
                                    c51162Od.A01(EnumC51172Oe.A01);
                                    if (z) {
                                    }
                                    if (this.A0B.get() == null) {
                                    }
                                }
                            } else {
                                C0M4 c0m43 = this.A0B;
                                AnonymousClass066.A01(c0m43.get(), "Tile factory cannot be null");
                                AnonymousClass066.A01(c0m4.get(), "Participant utils cannot be null");
                                ThreadParticipant threadParticipantA08 = ((C2NJ) c0m4.get()).A08(threadSummary);
                                if (threadParticipantA08 != null) {
                                    ParticipantInfo participantInfo2 = threadParticipantA08.A05;
                                    UserKey userKey2 = participantInfo2.A0G;
                                    C24750yX.A0B(userKey2);
                                    c51162Od.A07 = ImmutableList.m411of((Object) userKey2);
                                    c51162Od.A02(participantInfo2.A0A.A00);
                                    if (enumC51172Oe != null) {
                                        c51162Od.A04 = enumC51172Oe;
                                    } else {
                                        this.A0C.get();
                                        if (!ThreadKey.A0k(threadKey2)) {
                                            if (ThreadKey.A0Y(threadKey2)) {
                                                if (z2 && A0A(threadSummary)) {
                                                    enumC51172Oe2 = EnumC51172Oe.A01;
                                                } else if (z && A0B(threadSummary, "bottom_sharesheet_suggestions")) {
                                                    enumC51172Oe2 = EnumC51172Oe.A0a;
                                                }
                                                c51162Od.A04 = enumC51172Oe2;
                                            } else {
                                                enumC51172OeA05 = ((C51282Os) c0m43.get()).A05(userKey2, i, z, z2);
                                                User userA00 = ((C48332Ba) this.A09.get()).A00(userKey2);
                                                if (userA00 != null && !userA00.A0D() && ((enumC51172OeA05 == EnumC51172Oe.A01 || enumC51172OeA05 == EnumC51172Oe.A0a) && ((C46M) this.A05.get()).B6u(userKey2, i).A06 == C0RG.A01)) {
                                                    enumC51172OeA05 = EnumC51172Oe.A0T;
                                                }
                                                c51162Od.A01(enumC51172OeA05);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    c51162Od = A03(this);
                    c51162Od.A06 = immutableListA06;
                }
            } else {
                c51162Od = A03(this);
                c51162Od.A06 = immutableList;
                c51162Od.A01(A05(threadSummary, null, str, z, z2));
                if (!ThreadKey.A0c(threadSummary.A0i)) {
                    enumC51172OeA05 = EnumC51172Oe.A0f;
                    c51162Od.A01(enumC51172OeA05);
                }
            }
        }
        return c51162Od.A00();
    }

    public C51332Ox A0I(ThreadSummary threadSummary, boolean z) {
        return A0H(threadSummary, null, XplatRemoteAsset.UNKNOWN, 60, true, true, z);
    }

    public C51332Ox A0J(ThreadSummary threadSummary, boolean z) {
        return A0H(threadSummary, null, XplatRemoteAsset.UNKNOWN, 0, false, false, z);
    }

    public C51332Ox A0K(UserKey userKey) {
        C0M4 c0m4 = this.A0B;
        AnonymousClass066.A01(c0m4.get(), "Tile factory cannot be null");
        return A0L(userKey, ((C51282Os) c0m4.get()).A05(userKey, 0, false, true));
    }

    public C51332Ox A0L(UserKey userKey, EnumC51172Oe enumC51172Oe) {
        C51162Od c51162Od = new C51162Od();
        C24750yX.A0G(userKey, 0);
        c51162Od.A07 = ImmutableList.m411of((Object) userKey);
        c51162Od.A01(enumC51172Oe);
        c51162Od.A03 = (C51182Of) this.A0A.get();
        return c51162Od.A00();
    }

    public C51332Ox A0M(UserKey userKey, EnumC51172Oe enumC51172Oe, Integer num) {
        C51162Od c51162Od = new C51162Od();
        c51162Od.A07 = ImmutableList.m411of((Object) userKey);
        c51162Od.A01(enumC51172Oe);
        c51162Od.A03 = (C51182Of) this.A0A.get();
        c51162Od.A08 = num;
        return c51162Od.A00();
    }

    public C51332Ox A0N(PicSquare picSquare, EnumC51172Oe enumC51172Oe) {
        C51162Od c51162OdA03 = A03(this);
        c51162OdA03.A02 = picSquare;
        c51162OdA03.A01(enumC51172Oe);
        return c51162OdA03.A00();
    }

    @NeverInline
    public C51332Ox A0O(ImmutableList immutableList, boolean z) {
        C51162Od c51162OdA03 = A03(this);
        if (!z) {
            immutableList = A08(immutableList);
        }
        c51162OdA03.A07 = immutableList;
        return c51162OdA03.A00();
    }

    public InterfaceC78183kB A0P(ThreadSummary threadSummary) {
        return A0G(threadSummary, 0, false, true);
    }

    public InterfaceC78183kB A0Q(User user) {
        C0M4 c0m4 = this.A0B;
        AnonymousClass066.A01(c0m4.get(), "Tile factory cannot be null");
        return A0S(user, ((C51282Os) c0m4.get()).A02(user));
    }

    @NeverInline
    public InterfaceC78183kB A0R(User user, int i, boolean z, boolean z2) {
        C0M4 c0m4 = this.A0B;
        AnonymousClass066.A01(c0m4.get(), "Tile factory cannot be null");
        return A0S(user, ((C51282Os) c0m4.get()).A04(user, i, z, z2));
    }

    public InterfaceC78183kB A0S(User user, EnumC51172Oe enumC51172Oe) {
        return A0T(user, enumC51172Oe, C0RG.A00);
    }

    public InterfaceC78183kB A0T(User user, EnumC51172Oe enumC51172Oe, Integer num) {
        C0M4 c0m4 = this.A0B;
        if (c0m4.get() == null) {
            throw AnonymousClass001.A0R("Tile factory cannot be null");
        }
        UserKey userKey = user.A0n;
        C51162Od c51162Od = new C51162Od();
        c51162Od.A03 = (C51182Of) this.A0A.get();
        c51162Od.A01(((C51282Os) c0m4.get()).A02(user));
        c51162Od.A02 = user.A04();
        c51162Od.A07 = ImmutableList.m411of((Object) userKey);
        c51162Od.A02(user.A0a.A00());
        c51162Od.A01(enumC51172Oe);
        C24750yX.A0G(num, 0);
        c51162Od.A08 = num;
        if (user.A0C()) {
            return A01(c51162Od.A00());
        }
        if (user.A1R != null) {
            c51162Od.A01 = A00();
        }
        return c51162Od.A00();
    }

    public InterfaceC78183kB A0U(User user, Integer num, boolean z) {
        C0M4 c0m4 = this.A0B;
        if (c0m4.get() != null) {
            return A0T(user, ((C51282Os) c0m4.get()).A04(user, 0, false, z), num);
        }
        throw AnonymousClass001.A0R("Tile factory cannot be null");
    }
}
