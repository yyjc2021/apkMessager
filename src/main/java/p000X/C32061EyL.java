package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableSet;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.EyL, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32061EyL extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC28011By A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC30148EAi A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EBN A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Long A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;
    public static final ImmutableSet A0D = ImmutableSet.A03("search_null_state_suggested", "search_result");
    public static final C22583Ao2 A0C = (C22583Ao2) AbstractC272018e.A05(82505);

    public C32061EyL() {
        super("ProfileActionBarComponent");
    }

    public static C31838EuD A05(C41681s6 c41681s6) {
        C32061EyL c32061EyL = new C32061EyL();
        C31838EuD c31838EuD = new C31838EuD(c32061EyL, c41681s6, 0, 0);
        c31838EuD.A03 = new String[]{"colorScheme", "contextualProfileActionsListener", "entryPoint", "fbUserSession", "folderName", "profileId", "threadSummary", "user"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(8);
        c31838EuD.A02 = bitSetA1D;
        c31838EuD.A01 = c32061EyL;
        c31838EuD.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31838EuD;
    }

    public static void A06(C41681s6 c41681s6, @Prop String str, @Prop FbUserSession fbUserSession, @Prop String str2, @Prop ThreadSummary threadSummary) {
        AnonymousClass463 anonymousClass463 = (AnonymousClass463) C1C7.A04(fbUserSession, 66124);
        Context context = c41681s6.A0C;
        C34225GDi c34225GDi = (C34225GDi) C28231Dh.A01(context, 100129);
        c34225GDi.A03(str, "profile_in_messenger_action_button");
        c34225GDi.A02 = "voice_call";
        c34225GDi.A01();
        if (A08(context, fbUserSession, threadSummary == null ? null : threadSummary.A0i, anonymousClass463, str, str2, false)) {
            return;
        }
        ((C51S) C28231Dh.A01(context, 65901)).A07(new GmA(fbUserSession, c41681s6, anonymousClass463, str, str2, 1), UserKey.A00(C18O.A0c(str)));
    }

    public static void A07(C41681s6 c41681s6, @Prop String str, @Prop String str2, @Prop FbUserSession fbUserSession, @Prop ThreadSummary threadSummary) {
        AnonymousClass463 anonymousClass463 = (AnonymousClass463) C1C7.A04(fbUserSession, 66124);
        Context context = c41681s6.A0C;
        C34225GDi c34225GDi = (C34225GDi) C28231Dh.A01(context, 100129);
        c34225GDi.A03(str, "profile_in_messenger_action_button");
        c34225GDi.A02 = "video_call";
        c34225GDi.A01();
        if (A08(context, fbUserSession, threadSummary == null ? null : threadSummary.A0i, anonymousClass463, str, str2, true)) {
            return;
        }
        ((C51S) C28231Dh.A01(context, 65901)).A07(new GmA(fbUserSession, c41681s6, anonymousClass463, str, str2, 0), UserKey.A00(C18O.A0c(str)));
    }

    public static boolean A08(Context context, FbUserSession fbUserSession, ThreadKey threadKey, AnonymousClass463 anonymousClass463, String str, String str2, boolean z) {
        if (threadKey == null || !threadKey.A1F() || !Long.toString(threadKey.A02).equals(str)) {
            return false;
        }
        anonymousClass463.A0F(context, fbUserSession, new C9UY(threadKey, null, C18O.A0e(), A0D.contains(str2) ? "contextual_profile_action_bar_from_search" : "contextual_profile_action_bar", null, AbstractC22351AkC.A00(180), null, Long.parseLong(str), z, true, false, false));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c A[PHI: r5
      0x001c: PHI (r5v1 boolean) = (r5v0 boolean), (r5v3 boolean), (r5v3 boolean) binds: [B:7:0x000d, B:9:0x0015, B:11:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000f A[PHI: r5
      0x000f: PHI (r5v3 boolean) = (r5v0 boolean), (r5v4 boolean) binds: [B:7:0x000d, B:5:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A09(EnumC28011By enumC28011By, ThreadSummary threadSummary, User user, C4IH c4ih, Boolean bool, InterfaceC12750aj interfaceC12750aj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (threadSummary != null) {
            z = true;
            if (!ThreadKey.A0i(threadSummary.A0i)) {
                z = false;
                if (threadSummary != null) {
                    if (ThreadKey.A0o(threadSummary.A0i)) {
                        z2 = user.A1h;
                    }
                }
            }
        }
        if (enumC28011By != null) {
            z3 = enumC28011By == EnumC28011By.A0F;
        }
        if (C2TH.A04(threadSummary)) {
            z4 = user.A1h;
        }
        return (!C18P.A1Y(interfaceC12750aj) || user.A02() != C2MA.NOT_BLOCKED || threadSummary == null || c4ih.A03(C5T5.A02(threadSummary)) || z || z3 || !z2 || !z4 || bool.booleanValue() || user.A0B()) ? false : true;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) throws NumberFormatException {
        switch (c89744Gn.A01) {
            case -1666506476:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                Boolean bool = (Boolean) c89744Gn.A03[0];
                C32061EyL c32061EyL = (C32061EyL) c4aq;
                String str = c32061EyL.A0A;
                String str2 = c32061EyL.A09;
                FbUserSession fbUserSession = c32061EyL.A01;
                ThreadSummary threadSummary = c32061EyL.A03;
                MigColorScheme migColorScheme = c32061EyL.A06;
                C35284GpR c35284GpR = new C35284GpR(c41681s6, str, fbUserSession, str2, threadSummary);
                View viewA04 = c41681s6.A04("merged_call_button_tag");
                C06D.A02(viewA04);
                new G5L(viewA04, fbUserSession, c35284GpR, migColorScheme, bool.booleanValue()).A00.A01();
                return null;
            case -1636846347:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                C32061EyL c32061EyL2 = (C32061EyL) c4aq2;
                FbUserSession fbUserSession2 = c32061EyL2.A01;
                User user = c32061EyL2.A07;
                String str3 = c32061EyL2.A0A;
                String str4 = c32061EyL2.A09;
                EBN ebn = c32061EyL2.A05;
                String str5 = ((FbUserSessionImpl) fbUserSession2).A00;
                C34225GDi c34225GDi = (C34225GDi) C28231Dh.A01(c41681s62.A0C, 100129);
                boolean zA0B = user.A0B();
                long j = Long.parseLong(str3);
                long j2 = Long.parseLong(str5);
                ThreadKey threadKeyA0K = zA0B ? ThreadKey.A0K(j, j2) : ThreadKey.A0N(j, j2);
                c34225GDi.A03(str3, "profile_in_messenger_action_button");
                c34225GDi.A02 = "message";
                c34225GDi.A02("thread_key", threadKeyA0K.A0y());
                c34225GDi.A01();
                ebn.C1F(threadKeyA0K, A0D.contains(str4) ? "contextual_profile_action_bar_from_search" : "contextual_profile_action_bar");
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -469023482:
                C1GF c1gf3 = c89744Gn.A00;
                C32061EyL c32061EyL3 = (C32061EyL) c1gf3.A01;
                A06(c1gf3.A00, c32061EyL3.A0A, c32061EyL3.A01, c32061EyL3.A09, c32061EyL3.A03);
                return null;
            case -38941247:
                C1GF c1gf4 = c89744Gn.A00;
                C32061EyL c32061EyL4 = (C32061EyL) c1gf4.A01;
                A07(c1gf4.A00, c32061EyL4.A0A, c32061EyL4.A09, c32061EyL4.A01, c32061EyL4.A03);
                return null;
            case 6982328:
                C32061EyL c32061EyL5 = (C32061EyL) c89744Gn.A00.A01;
                c32061EyL5.A05.Bvf(null, c32061EyL5.A0A, c32061EyL5.A09);
                return null;
            case 1124424203:
                C1GF c1gf5 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf5.A01;
                C41681s6 c41681s63 = c1gf5.A00;
                View view = ((C4b5) obj).A00;
                Object[] objArr = c89744Gn.A03;
                Object obj2 = objArr[0];
                User user2 = (User) objArr[1];
                Number number = (Number) objArr[2];
                C0X0 c0x0 = (C0X0) objArr[4];
                ThreadSummary threadSummary2 = (ThreadSummary) objArr[5];
                FbUserSession fbUserSession3 = ((C32061EyL) c4aq3).A01;
                DAU dau = (DAU) AbstractC272018e.A05(82533);
                Capabilities capabilities = threadSummary2.A13;
                boolean zA00 = capabilities != null ? capabilities.A00(21) : false;
                C21209ACq c21209ACq = new C21209ACq(c41681s63, 1);
                Context context = c41681s63.A0C;
                Object objA07 = AbstractC272018e.A07(context, 67082);
                Object objA072 = AbstractC272018e.A07(context, 66203);
                if (C1CQ.CAN_REQUEST == obj2 && c0x0 != null) {
                    dau.A07(context, C2KN.A0B, C2KO.A0K, fbUserSession3, c21209ACq, new C35252Gol(1, c41681s63, objA07, view, objA072), user2, Pj5.A01.toString(), zA00);
                    return null;
                }
                if (C1CQ.OUTGOING_REQUEST == obj2 && c0x0 != null) {
                    dau.A06(context, C2KN.A0B, C2KO.A0K, fbUserSession3, c21209ACq, new C35252Gol(2, c41681s63, objA07, view, objA072), user2, Pj5.A01.toString(), zA00);
                    return null;
                }
                if (C1CQ.INCOMING_REQUEST == obj2 && c0x0 != null) {
                    dau.A08(c0x0, Pj5.A01, C2KN.A0B, C2KO.A0K, fbUserSession3, c21209ACq, new C35252Gol(3, c41681s63, objA07, view, objA072), user2, null, zA00);
                    return null;
                }
                if (C1CQ.ARE_FRIENDS == obj2) {
                    dau.A09(c0x0, C2KN.A0B, C2KO.A0K, fbUserSession3, c21209ACq, number.longValue(), zA00);
                    return null;
                }
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c1  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C196999Ps c196999PsA2N;
        C196999Ps c196999PsA2N2;
        C196999Ps c196999PsA2N3;
        C196999Ps c196999PsA2N4;
        C196999Ps c196999PsA2N5;
        C2LD c2ld;
        int i;
        C1CQ c1cq;
        C32074EyY c32074EyY = (C32074EyY) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A06;
        ThreadSummary threadSummary = this.A03;
        EnumC28011By enumC28011By = this.A02;
        User user = this.A07;
        C0X0 c0x0 = this.A00;
        boolean z = this.A0B;
        C1CQ c1cq2 = c32074EyY.A00;
        InterfaceC30148EAi interfaceC30148EAi = this.A04;
        Long lA0c = this.A08;
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C4IH c4ih = (C4IH) C272118f.A01(67605);
        Boolean bool = (Boolean) AbstractC272018e.A05(98344);
        boolean zA00 = ((C1YA) C272118f.A01(67656)).A00();
        if (lA0c == null) {
            lA0c = C18O.A0c(user.A17);
        }
        boolean zA09 = A09(enumC28011By, threadSummary, user, c4ih, bool, new C30262EFp(7));
        boolean zA092 = A09(enumC28011By, threadSummary, user, c4ih, bool, new C30262EFp(8));
        boolean zA002 = ((C5TU) C1C7.A04(fbUserSession, 68219)).A00();
        C196999Ps c196999PsA2N6 = null;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0T();
        anonymousClass273A01.A2V();
        if (lA0c == null || threadSummary == null) {
            c196999PsA2N = null;
        } else if (C18N.A1X(C22937Au9.A01((C22937Au9) C272118f.A01(82551)), 36321408848119335L) && !user.A0r.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1) && !user.A05 && (((c2ld = user.A0g) == C2LD.A05 || c2ld == C2LD.A06 || c2ld == C2LD.A0F) && c1cq2 != C1CQ.ARE_FRIENDS && C1CQ.CANNOT_REQUEST != c1cq2 && C1CQ.UNKNOWN != c1cq2)) {
            C1CQ c1cq3 = C1CQ.CAN_REQUEST;
            if (c1cq3 == c1cq2) {
                i = 2132020885;
                C22583Ao2 c22583Ao2 = A0C;
                c22583Ao2.A07(C2KN.A0B, C2KO.A0K, c1cq2);
                c1cq = C1CQ.INCOMING_REQUEST;
                if (c1cq2.equals(c1cq)) {
                    c22583Ao2.A00(Pj5.A01, Long.parseLong(user.A17));
                }
                if (c0x0 == null) {
                    C195329Jf c195329JfA05 = C196999Ps.A05(c41681s6);
                    c195329JfA05.A2R(fbUserSession);
                    c195329JfA05.A2P(c45761zkA0O.A02(c1cq != c1cq2 ? (c1cq3 == c1cq2 || C1CQ.OUTGOING_REQUEST != c1cq2) ? EnumC34141dR.A1f : EnumC34141dR.A1d : EnumC34141dR.A1g));
                    c195329JfA05.A2Q(i);
                    c195329JfA05.A2S(migColorScheme);
                    c195329JfA05.A01.A04 = Boolean.valueOf(C18O.A1W(c1cq, c1cq2));
                    c195329JfA05.A1a(c41681s6.A0G(C32061EyL.class, "ProfileActionBarComponent", new Object[]{c1cq2, user, lA0c, interfaceC30148EAi, c0x0, threadSummary}, 1124424203));
                    AbstractC165607oQ.A1M(c195329JfA05);
                    c195329JfA05.A17(i);
                    c196999PsA2N = c195329JfA05.A2N();
                } else {
                    c196999PsA2N = null;
                }
            } else {
                if (C1CQ.INCOMING_REQUEST == c1cq2) {
                    i = 2132020888;
                } else {
                    i = 2132020886;
                    if (C1CQ.OUTGOING_REQUEST != c1cq2) {
                    }
                }
                C22583Ao2 c22583Ao22 = A0C;
                c22583Ao22.A07(C2KN.A0B, C2KO.A0K, c1cq2);
                c1cq = C1CQ.INCOMING_REQUEST;
                if (c1cq2.equals(c1cq)) {
                }
                if (c0x0 == null) {
                }
            }
        }
        anonymousClass273A01.A2P(c196999PsA2N);
        if (bool.booleanValue()) {
            boolean zA003 = C5S5.A00(user);
            if (((C182648ig) AbstractC272018e.A05(67775)).A02(threadSummary, user) || zA003) {
                c196999PsA2N2 = null;
            } else if (user.A1m) {
                C195329Jf c195329JfA052 = C196999Ps.A05(c41681s6);
                c195329JfA052.A2R(fbUserSession);
                c195329JfA052.A2P(c45761zkA0O.A02(EnumC34141dR.A2G));
                c195329JfA052.A2Q(2132020889);
                c195329JfA052.A2S(migColorScheme);
                AbstractC22354AkF.A1H(c195329JfA052, c41681s6, C32061EyL.class, "ProfileActionBarComponent", -1636846347);
                AbstractC165607oQ.A1M(c195329JfA052);
                c195329JfA052.A17(2132020889);
                c196999PsA2N2 = c195329JfA052.A2N();
            } else {
                c196999PsA2N2 = null;
            }
        }
        anonymousClass273A01.A2P(c196999PsA2N2);
        if (!zA09 || zA002) {
            c196999PsA2N3 = null;
        } else {
            C195329Jf c195329JfA053 = C196999Ps.A05(c41681s6);
            c195329JfA053.A2R(fbUserSession);
            c195329JfA053.A2P(c45761zkA0O.A02(EnumC34141dR.A2h));
            c195329JfA053.A2Q(2132020878);
            c195329JfA053.A2S(migColorScheme);
            AbstractC22354AkF.A1H(c195329JfA053, c41681s6, C32061EyL.class, "ProfileActionBarComponent", -469023482);
            AbstractC165607oQ.A1M(c195329JfA053);
            c195329JfA053.A17(2132035505);
            c196999PsA2N3 = c195329JfA053.A2N();
        }
        anonymousClass273A01.A2P(c196999PsA2N3);
        if (!zA092 || zA002) {
            c196999PsA2N4 = null;
        } else {
            C195329Jf c195329JfA054 = C196999Ps.A05(c41681s6);
            c195329JfA054.A2R(fbUserSession);
            c195329JfA054.A2P(c45761zkA0O.A02(EnumC34141dR.A0i));
            c195329JfA054.A2Q(2132020890);
            c195329JfA054.A2S(migColorScheme);
            AbstractC22354AkF.A1H(c195329JfA054, c41681s6, C32061EyL.class, "ProfileActionBarComponent", -38941247);
            AbstractC165607oQ.A1M(c195329JfA054);
            c195329JfA054.A17(2132035509);
            c196999PsA2N4 = c195329JfA054.A2N();
        }
        anonymousClass273A01.A2P(c196999PsA2N4);
        if (zA09 && zA002) {
            Boolean boolValueOf = Boolean.valueOf(zA092);
            C195329Jf c195329JfA055 = C196999Ps.A05(c41681s6);
            c195329JfA055.A2R(fbUserSession);
            c195329JfA055.A2P(c45761zkA0O.A02(zA092 ? EnumC34141dR.A0i : EnumC34141dR.A2h));
            c195329JfA055.A2Q(2132020879);
            c195329JfA055.A2S(migColorScheme);
            c195329JfA055.A1a(c41681s6.A0G(C32061EyL.class, "ProfileActionBarComponent", new Object[]{boolValueOf}, -1666506476));
            AbstractC165607oQ.A1M(c195329JfA055);
            c195329JfA055.A17(2132020880);
            c195329JfA055.A27("merged_call_button_tag");
            c196999PsA2N5 = c195329JfA055.A2N();
        } else {
            c196999PsA2N5 = null;
        }
        anonymousClass273A01.A2P(c196999PsA2N5);
        if (z && user.A1m && !zA00) {
            C195329Jf c195329JfA056 = C196999Ps.A05(c41681s6);
            c195329JfA056.A2R(fbUserSession);
            c195329JfA056.A2P(c45761zkA0O.A02(EnumC34141dR.A0A));
            c195329JfA056.A2Q(2132020881);
            c195329JfA056.A2S(migColorScheme);
            AbstractC22354AkF.A1H(c195329JfA056, c41681s6, C32061EyL.class, "ProfileActionBarComponent", 6982328);
            AbstractC165607oQ.A1M(c195329JfA056);
            c195329JfA056.A17(2132020881);
            c196999PsA2N6 = c195329JfA056.A2N();
        }
        anonymousClass273A01.A2P(c196999PsA2N6);
        anonymousClass273A01.A0v(8.0f);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32074EyY();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C32074EyY) abstractC64162vT).A00 = this.A07.A0e;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A05, this.A09, this.A01, this.A02, this.A00, this.A04, Boolean.valueOf(this.A0B), this.A08, this.A0A, this.A03, this.A07};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
