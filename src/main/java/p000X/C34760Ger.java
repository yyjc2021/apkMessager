package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.bumpcommunitycontainerrow.BumpCommunityContainerRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communitynicknamerow.CommunityNicknameRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.unbumpcommunitycontainerrow.UnbumpCommunityContainerRowImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ger, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34760Ger implements HQT {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public C1YE A07;
    public HRZ A08;
    public InterfaceC30126E9m A09;
    public HPU A0A;
    public InterfaceC30127E9n A0B;
    public MigColorScheme A0C;
    public User A0D;
    public Capabilities A0E;
    public C33901cz A0F;
    public C31759Es8 A0G;
    public ImmutableList A0H;
    public BumpCommunityContainerRowImplementation A0I;
    public CommunityNicknameRowImplementation A0J;
    public UnbumpCommunityContainerRowImplementation A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public String[] A0O;

    private boolean A00() {
        Object obj;
        ThreadSummary threadSummary;
        Boolean boolBZU;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.communitymessaging.communityinfo.bumpcommunitycontainerrow.BumpCommunityContainerRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) && (threadSummary = this.A06) != null && threadSummary.A0h == null) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        C33901cz c33901cz = this.A0F;
                        AbstractC93764aE.A0k(1, context, fbUserSession, c33901cz);
                        BumpCommunityContainerRowImplementation bumpCommunityContainerRowImplementation = new BumpCommunityContainerRowImplementation();
                        bumpCommunityContainerRowImplementation.A00 = context;
                        bumpCommunityContainerRowImplementation.A02 = threadSummary;
                        bumpCommunityContainerRowImplementation.A01 = fbUserSession;
                        bumpCommunityContainerRowImplementation.A03 = c33901cz;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0I = bumpCommunityContainerRowImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0L = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:23:0x007c A[Catch: Exception -> 0x0081, all -> 0x0087, TryCatch #1 {Exception -> 0x0081, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0044, B:15:0x0046, B:20:0x004f, B:22:0x0061, B:24:0x007e, B:23:0x007c, B:10:0x0021), top: B:36:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.communitymessaging.communityinfo.communitynicknamerow.CommunityNicknameRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        C33901cz c33901cz = this.A0F;
                        Context context = this.A01;
                        int iA04 = AbstractC93754aD.A04(fbUserSession, c33901cz, 1);
                        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                        Community community = (Community) c33901cz.A01(Community.class);
                        if ((threadSummary != null ? threadSummary.A0c : null) == EnumC28011By.A0E && community != null && ((C52712Wn) c29931LmA0L.get()).A00(37, AbstractC22357AkI.A0B(community))) {
                            C0X0 c0x0 = this.A02;
                            C24750yX.A0G(context, 1);
                            C24750yX.A0G(c0x0, iA04);
                            CommunityNicknameRowImplementation communityNicknameRowImplementation = new CommunityNicknameRowImplementation();
                            communityNicknameRowImplementation.A00 = context;
                            communityNicknameRowImplementation.A01 = c0x0;
                            communityNicknameRowImplementation.A02 = c33901cz;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0J = communityNicknameRowImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[Catch: Exception -> 0x0061, all -> 0x0067, TryCatch #1 {Exception -> 0x0061, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x002b, B:16:0x002f, B:17:0x0033, B:19:0x003b, B:22:0x0057, B:24:0x005e, B:23:0x005c, B:10:0x0021), top: B:36:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        ThreadSummary threadSummary;
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.communitymessaging.communityinfo.unbumpcommunitycontainerrow.UnbumpCommunityContainerRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (!((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) || (threadSummary = this.A06) == null) {
                        obj = C1Y5.A03;
                        this.A0N = obj;
                    } else {
                        ThreadKey threadKey = threadSummary.A0h;
                        if (C24750yX.areEqual(threadKey != null ? AbstractC165607oQ.A12(threadKey) : null, ThreadKey.A0A)) {
                            Context context = this.A01;
                            FbUserSession fbUserSession = this.A03;
                            C33901cz c33901cz = this.A0F;
                            AbstractC93764aE.A0k(1, context, fbUserSession, c33901cz);
                            UnbumpCommunityContainerRowImplementation unbumpCommunityContainerRowImplementation = new UnbumpCommunityContainerRowImplementation();
                            unbumpCommunityContainerRowImplementation.A00 = context;
                            unbumpCommunityContainerRowImplementation.A02 = threadSummary;
                            unbumpCommunityContainerRowImplementation.A01 = fbUserSession;
                            unbumpCommunityContainerRowImplementation.A03 = c33901cz;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0K = unbumpCommunityContainerRowImplementation;
                            obj = C1Y5.A02;
                        }
                        this.A0N = obj;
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

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0O;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
            int i3 = A1N;
            if (A00()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A02()) {
                i4 = i3 + 1;
            }
            this.A00 = i4;
            i2 = i4;
        }
        String[] strArr2 = new String[i2];
        int i5 = 0;
        if (A01()) {
            strArr2[0] = "community_nickname_row";
            i5 = 1;
        }
        if (A00()) {
            strArr2[i5] = "bump_community_container_row";
            i5++;
        }
        if (A02()) {
            strArr2[i5] = "unbump_community_container_row";
        }
        this.A0O = strArr2;
        return strArr2;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        C35533Gtw c35533GtwA01;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRow");
        try {
            try {
                try {
                    if (str.equals("community_nickname_row") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.communitynicknamerow.CommunityNicknameRowImplementation", "getRow");
                        CommunityNicknameRowImplementation communityNicknameRowImplementation = this.A0J;
                        GS9 gs9A00 = GS9.A00();
                        GS9.A01(communityNicknameRowImplementation.A00, gs9A00, 2132017883);
                        gs9A00.A02 = FND.A0l;
                        gs9A00.A00 = -1899437675L;
                        GS9.A02(EnumC34141dR.A3X, null, gs9A00);
                        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A7S, null, null);
                        c35533GtwA01 = C35533Gtw.A01(gs9A00, communityNicknameRowImplementation, 23);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("bump_community_container_row") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.bumpcommunitycontainerrow.BumpCommunityContainerRowImplementation", "getRow");
                        BumpCommunityContainerRowImplementation bumpCommunityContainerRowImplementation = this.A0I;
                        GS9 gs9A002 = GS9.A00();
                        GS9.A01(bumpCommunityContainerRowImplementation.A00, gs9A002, 2132017885);
                        gs9A002.A02 = FND.A0Y;
                        gs9A002.A00 = 583249726L;
                        GS9.A02(EnumC34141dR.A2G, null, gs9A002);
                        gs9A002.A05 = new GL2(null, null, EnumC34131dQ.A50, null, null);
                        c35533GtwA01 = C35533Gtw.A01(gs9A002, bumpCommunityContainerRowImplementation, 19);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("unbump_community_container_row") || !A02()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.unbumpcommunitycontainerrow.UnbumpCommunityContainerRowImplementation", "getRow");
                        UnbumpCommunityContainerRowImplementation unbumpCommunityContainerRowImplementation = this.A0K;
                        GS9 gs9A003 = GS9.A00();
                        GS9.A01(unbumpCommunityContainerRowImplementation.A00, gs9A003, 2132017884);
                        gs9A003.A02 = FND.A2m;
                        gs9A003.A00 = 1659788933L;
                        GS9.A02(EnumC34141dR.A1O, null, gs9A003);
                        gs9A003.A05 = new GL2(null, null, EnumC34131dQ.A31, null, null);
                        c35533GtwA01 = C35533Gtw.A01(gs9A003, unbumpCommunityContainerRowImplementation, 26);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c35533GtwA01;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQT
    public ImmutableList BBQ(String str) {
        C18N.A19();
        return ECK.A13(this.A07);
    }

    @Override // p000X.HQT
    public C31788EtO BPD(String str) {
        C18N.A19();
        return ECI.A0g(this.A07);
    }
}
