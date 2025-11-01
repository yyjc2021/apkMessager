package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communityfacebookprofilebutton.CommunityFacebookProfileButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communityinvitebutton.CommunityInviteButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communitymanagebutton.CommunityManageButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.mutecommunitybutton.MuteCommunityButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.unmutecommunitybutton.UnmuteCommunityButtonImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gel */
/* loaded from: classes7.dex */
public final class C34754Gel implements HQS {
    public int A00;
    public Context A01;
    public AbstractC10740Re A02;
    public C0X0 A03;
    public FbUserSession A04;
    public C4H2 A05;
    public ThreadKey A06;
    public ThreadSummary A07;
    public C1YE A08;
    public HRZ A09;
    public InterfaceC30126E9m A0A;
    public HPU A0B;
    public InterfaceC30127E9n A0C;
    public User A0D;
    public Capabilities A0E;
    public C33901cz A0F;
    public CommunityFacebookProfileButtonImplementation A0G;
    public CommunityInviteButtonImplementation A0H;
    public CommunityManageButtonImplementation A0I;
    public MuteCommunityButtonImplementation A0J;
    public UnmuteCommunityButtonImplementation A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public String[] A0Q;

    /* JADX WARN: Removed duplicated region for block: B:63:0x0074 A[Catch: Exception -> 0x0079, all -> 0x007f, TryCatch #0 {Exception -> 0x0079, blocks: (B:45:0x0012, B:47:0x0016, B:49:0x001c, B:52:0x0027, B:54:0x003d, B:56:0x0046, B:57:0x0048, B:59:0x004c, B:61:0x005c, B:64:0x0076, B:63:0x0074, B:50:0x0021), top: B:76:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.communitymessaging.communityinfo.communityfacebookprofilebutton.CommunityFacebookProfileButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A04;
                        ThreadSummary threadSummary = this.A07;
                        C33901cz c33901cz = this.A0F;
                        int iA0A = AbstractC165627oS.A0A(fbUserSession, c33901cz, 1);
                        Community community = (Community) c33901cz.A01(Community.class);
                        if (community != null) {
                            C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                            if ((threadSummary != null ? threadSummary.A0c : null) == EnumC28011By.A0E && ((C52712Wn) c29931LmA0L.get()).A00(iA0A, AbstractC22357AkI.A0B(community))) {
                                C24750yX.A0G(context, 1);
                                CommunityFacebookProfileButtonImplementation communityFacebookProfileButtonImplementation = new CommunityFacebookProfileButtonImplementation();
                                communityFacebookProfileButtonImplementation.A00 = context;
                                communityFacebookProfileButtonImplementation.A02 = c33901cz;
                                communityFacebookProfileButtonImplementation.A01 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0G = communityFacebookProfileButtonImplementation;
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            this.A0L = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x007d A[Catch: Exception -> 0x0087, all -> 0x008d, TRY_ENTER, TryCatch #0 {Exception -> 0x0087, blocks: (B:45:0x0012, B:47:0x0016, B:49:0x001c, B:52:0x0027, B:54:0x0041, B:56:0x0051, B:58:0x0059, B:60:0x005f, B:63:0x0080, B:64:0x0084, B:62:0x007d, B:50:0x0021), top: B:76:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Community community;
        Boolean boolBZU;
        if (this.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.communitymessaging.communityinfo.communityinvitebutton.CommunityInviteButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A04;
                        C33901cz c33901cz = this.A0F;
                        ThreadKey threadKey = this.A06;
                        AbstractC93764aE.A0j(1, fbUserSession, c33901cz, threadKey);
                        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                        if (c33901cz.A01(Community.class) == null || !((C52712Wn) c29931LmA0L.get()).A00(45, threadKey.A04) || (community = (Community) c33901cz.A01(Community.class)) == null || AbstractC26328Cbf.A00(community)) {
                            obj = C1Y5.A03;
                        } else {
                            C24750yX.A0G(context, 2);
                            CommunityInviteButtonImplementation communityInviteButtonImplementation = new CommunityInviteButtonImplementation();
                            communityInviteButtonImplementation.A01 = fbUserSession;
                            communityInviteButtonImplementation.A00 = context;
                            communityInviteButtonImplementation.A04 = c33901cz;
                            communityInviteButtonImplementation.A03 = threadKey;
                            communityInviteButtonImplementation.A02 = C273318u.A00(82871);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0H = communityInviteButtonImplementation;
                            obj = C1Y5.A02;
                        }
                        this.A0M = obj;
                    }
                } catch (Exception e) {
                    this.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0M != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x00a6 A[Catch: Exception -> 0x00ab, all -> 0x00b1, TryCatch #1 {Exception -> 0x00ab, blocks: (B:56:0x0012, B:58:0x0016, B:60:0x001c, B:63:0x0027, B:65:0x003d, B:67:0x0041, B:69:0x0047, B:71:0x0053, B:72:0x0057, B:77:0x0066, B:78:0x0068, B:80:0x006c, B:82:0x0079, B:85:0x0087, B:87:0x00a8, B:86:0x00a6, B:61:0x0021), top: B:99:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        String str;
        Long lA0g;
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.communitymessaging.communityinfo.communitymanagebutton.CommunityManageButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A04;
                        ThreadSummary threadSummary = this.A07;
                        C33901cz c33901cz = this.A0F;
                        int iA0A = AbstractC165627oS.A0A(fbUserSession, c33901cz, 1);
                        Community community = (Community) c33901cz.A01(Community.class);
                        if (community == null || (str = community.A0U) == null || (lA0g = AbstractC18180ln.A0g(str)) == null) {
                            obj = C1Y5.A03;
                            this.A0N = obj;
                        } else {
                            long jLongValue = lA0g.longValue();
                            Community community2 = (Community) c33901cz.A01(Community.class);
                            boolean zA00 = community2 != null ? AbstractC26328Cbf.A00(community2) : false;
                            C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                            if ((threadSummary != null ? threadSummary.A0c : null) == EnumC28011By.A0E && ((C52712Wn) c29931LmA0L.get()).A00(2, jLongValue) && ((C52712Wn) c29931LmA0L.get()).A00(iA0A, jLongValue) && !zA00) {
                                C24750yX.A0G(context, 1);
                                CommunityManageButtonImplementation communityManageButtonImplementation = new CommunityManageButtonImplementation();
                                communityManageButtonImplementation.A00 = context;
                                communityManageButtonImplementation.A03 = c33901cz;
                                communityManageButtonImplementation.A01 = fbUserSession;
                                communityManageButtonImplementation.A02 = C273318u.A00(83053);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0I = communityManageButtonImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0N = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0N != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x006f A[Catch: Exception -> 0x0074, all -> 0x007a, TryCatch #1 {Exception -> 0x0074, blocks: (B:44:0x0012, B:46:0x0016, B:48:0x001c, B:51:0x0027, B:53:0x003b, B:54:0x003d, B:59:0x0046, B:61:0x004e, B:63:0x0071, B:62:0x006f, B:49:0x0021), top: B:75:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Object obj;
        Boolean boolBZU;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.communitymessaging.communityinfo.mutecommunitybutton.MuteCommunityButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A07;
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 2);
                        Community community = (Community) c33901cz.A01(Community.class);
                        if ((threadSummary != null ? threadSummary.A0c : null) == EnumC28011By.A0E && community != null && community.A0F == 0) {
                            ThreadKey threadKey = this.A06;
                            C0X0 c0x0 = this.A03;
                            C24750yX.A0G(context, 1);
                            C18O.A1N(threadKey, 2, c0x0);
                            MuteCommunityButtonImplementation muteCommunityButtonImplementation = new MuteCommunityButtonImplementation();
                            muteCommunityButtonImplementation.A00 = context;
                            muteCommunityButtonImplementation.A02 = threadKey;
                            muteCommunityButtonImplementation.A03 = threadSummary;
                            muteCommunityButtonImplementation.A04 = c33901cz;
                            muteCommunityButtonImplementation.A01 = c0x0;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0J = muteCommunityButtonImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0O = obj;
                    }
                } catch (Exception e) {
                    this.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x006c A[Catch: Exception -> 0x0071, all -> 0x0077, TryCatch #1 {Exception -> 0x0071, blocks: (B:44:0x0012, B:46:0x0016, B:48:0x001c, B:51:0x0027, B:53:0x003b, B:54:0x003d, B:59:0x0046, B:61:0x004e, B:63:0x006e, B:62:0x006c, B:49:0x0021), top: B:75:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Object obj;
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.communitymessaging.communityinfo.unmutecommunitybutton.UnmuteCommunityButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A07;
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 2);
                        Community community = (Community) c33901cz.A01(Community.class);
                        if ((threadSummary != null ? threadSummary.A0c : null) != EnumC28011By.A0E || community == null || community.A0F == 0) {
                            obj = C1Y5.A03;
                        } else {
                            C0X0 c0x0 = this.A03;
                            FbUserSession fbUserSession = this.A04;
                            AbstractC22361AkM.A0y(1, context, c0x0, fbUserSession);
                            UnmuteCommunityButtonImplementation unmuteCommunityButtonImplementation = new UnmuteCommunityButtonImplementation();
                            unmuteCommunityButtonImplementation.A00 = context;
                            unmuteCommunityButtonImplementation.A03 = threadSummary;
                            unmuteCommunityButtonImplementation.A04 = c33901cz;
                            unmuteCommunityButtonImplementation.A01 = c0x0;
                            unmuteCommunityButtonImplementation.A02 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0K = unmuteCommunityButtonImplementation;
                            obj = C1Y5.A02;
                        }
                        this.A0P = obj;
                    }
                } catch (Exception e) {
                    this.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0P != C1Y5.A03;
    }

    @Override // p000X.HQS
    public C209469xc AX8(String str) {
        C209469xc c209469xc;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05(AbstractC56223RyW.A00(12), "getActionButton");
        try {
            try {
                try {
                    if (str.equals("community_invite") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.communityinvitebutton.CommunityInviteButtonImplementation", "getActionButton");
                        c209469xc = new C209469xc(null, ViewOnClickListenerC34510Gai.A00(this.A0H, 21), EnumC34141dR.A1f, 2132024413, 2132024416, true, false, false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("mute_community") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.mutecommunitybutton.MuteCommunityButtonImplementation", "getActionButton");
                        MuteCommunityButtonImplementation muteCommunityButtonImplementation = this.A0J;
                        Object objA02 = muteCommunityButtonImplementation.A04.A02(null, Community.class);
                        if (objA02 == null) {
                            throw C18N.A0j();
                        }
                        c209469xc = new C209469xc(null, new ViewOnClickListenerC34508Gag((Community) objA02, muteCommunityButtonImplementation, 15), EnumC34141dR.A0U, 2132020520, 2132020520, true, false, false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("unmute_community") && A04()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.unmutecommunitybutton.UnmuteCommunityButtonImplementation", "getActionButton");
                        UnmuteCommunityButtonImplementation unmuteCommunityButtonImplementation = this.A0K;
                        Object objA022 = unmuteCommunityButtonImplementation.A04.A02(null, Community.class);
                        if (objA022 == null) {
                            throw C18N.A0j();
                        }
                        c209469xc = new C209469xc(null, new GaD(3, (Community) objA022, C273318u.A00(101066), unmuteCommunityButtonImplementation), EnumC34141dR.A0V, 2132020521, 2132020521, true, false, false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("facebook_home") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.communityfacebookprofilebutton.CommunityFacebookProfileButtonImplementation", "getActionButton");
                        c209469xc = new C209469xc(null, ViewOnClickListenerC34510Gai.A00(this.A0G, 20), EnumC34141dR.A0A, 2132020388, 2132020389, true, false, false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("manage_community") || !A02()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.communitymanagebutton.CommunityManageButtonImplementation", "getActionButton");
                        c209469xc = new C209469xc(null, ViewOnClickListenerC34510Gai.A00(this.A0I, 22), EnumC34141dR.A3H, 2132020419, 2132020420, true, false, false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c209469xc;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    @Override // p000X.HQS
    public String[] B1f() {
        String[] strArr = this.A0Q;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
            int i3 = A1N;
            if (A03()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A04()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A00()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A02()) {
                i6 = i5 + 1;
            }
            this.A00 = i6;
            i2 = i6;
        }
        String[] strArr2 = new String[i2];
        int i7 = 0;
        if (A01()) {
            strArr2[0] = "community_invite";
            i7 = 1;
        }
        if (A03()) {
            strArr2[i7] = "mute_community";
            i7++;
        }
        if (A04()) {
            strArr2[i7] = "unmute_community";
            i7++;
        }
        if (A00()) {
            strArr2[i7] = "facebook_home";
            i7++;
        }
        if (A02()) {
            strArr2[i7] = "manage_community";
        }
        this.A0Q = strArr2;
        return strArr2;
    }

    @Override // p000X.HQS
    public C31732ErX BPC(String str) {
        C18N.A19();
        C1YE c1ye = this.A08;
        c1ye.A05(AbstractC56223RyW.A00(12), "getXappActionButton");
        c1ye.A00();
        return null;
    }

    @Override // p000X.HQS
    public HOZ Bub(String str) {
        C18N.A19();
        C1YE c1ye = this.A08;
        c1ye.A05(AbstractC56223RyW.A00(12), "onClick");
        c1ye.A00();
        return null;
    }
}
