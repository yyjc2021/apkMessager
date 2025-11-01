package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.BitSet;

/* renamed from: X.9Pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196949Pn extends AbstractC63432tz {
    public static final C273418w A0A = C273518x.A00(66944);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C8VH A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C8VC A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30148EAi A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C8VI A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A09;

    public C196949Pn() {
        super("ContextBannerButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1714935487) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            c41681s6.A0I();
            C26971CmZ c26971CmZ = (C26971CmZ) C272118f.A01(69402);
            C1CQ c1cq = c26971CmZ.A00;
            if (c1cq != null) {
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC165627oS.A0W(c1cq, 0), "updateState:ContextBannerButtonComponent.updateFriendshipStatusState");
                }
                c26971CmZ.A00 = null;
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x018c  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        C1CQ c1cq;
        int i2;
        AnonymousClass273 anonymousClass273;
        C190168xV c190168xV;
        Capabilities capabilities;
        C9QO c9qo = (C9QO) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A08;
        ThreadKey threadKey = this.A04;
        User user = this.A09;
        C0X0 c0x0 = this.A00;
        C8VI c8vi = this.A07;
        C8VC c8vc = this.A03;
        C8VH c8vh = this.A02;
        ThreadSummary threadSummary = this.A05;
        InterfaceC30148EAi interfaceC30148EAi = this.A06;
        C1CQ c1cq2 = c9qo.A00;
        boolean z = c9qo.A01;
        C18Q.A0J(1, fbUserSession, migColorScheme, threadKey, user);
        AbstractC93764aE.A14(c0x0, c8vi, c8vc);
        AbstractC165617oR.A1V(c8vh, 8, c1cq2);
        C22583Ao2 c22583Ao2 = (C22583Ao2) AbstractC272018e.A05(82505);
        boolean zA00 = (threadSummary == null || (capabilities = threadSummary.A13) == null) ? false : capabilities.A00(21);
        C2KN c2kn = C2KN.A0W;
        C2KO c2ko = C2KO.A1H;
        c22583Ao2.A07(c2kn, c2ko, c1cq2);
        c22583Ao2.A04(EnumC81693qi.A1Q, c2kn, c2ko, true);
        C1CQ c1cq3 = C1CQ.INCOMING_REQUEST;
        if (c1cq2 == c1cq3) {
            c22583Ao2.A00(Pj5.A03, AbstractC93734aB.A09(user.A17));
        }
        if (C18N.A1X(C1CO.A08(), 36321408848184872L) || c1cq2 != C1CQ.ARE_FRIENDS) {
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            AbstractC93744aC.A1E(anonymousClass273A00, EnumC45451zD.A04);
            C190168xV c190168xV2 = new C190168xV(c41681s6, new C190158xU());
            C190158xU c190158xU = c190168xV2.A01;
            c190158xU.A04 = fbUserSession;
            BitSet bitSet = c190168xV2.A02;
            bitSet.set(2);
            if (C1CQ.CAN_REQUEST == c1cq2) {
                i = 2132020806;
                c190168xV2.A2O(i);
                c190158xU.A06 = migColorScheme;
                bitSet.set(1);
                boolean z2 = zA00;
                c190158xU.A03 = new ViewOnClickListenerC34491GaP(1, c41681s6, fbUserSession, interfaceC30148EAi, c1cq2, user, c0x0, z2);
                bitSet.set(3);
                c1cq = C1CQ.OUTGOING_REQUEST;
                if (c1cq != c1cq2) {
                    i2 = 2132020825;
                } else if (c1cq3 == c1cq2) {
                    i2 = 2132020836;
                } else {
                    i2 = 2132020807;
                    if (C1CQ.ARE_FRIENDS == c1cq2) {
                        i2 = 2132020823;
                    }
                }
                c190168xV2.A2P(i2);
                c190168xV2.A2Q((c1cq3 != c1cq2 || C1CQ.ARE_FRIENDS == c1cq2) ? EnumC34141dR.A1g : c1cq == c1cq2 ? EnumC34141dR.A1d : EnumC34141dR.A1f);
                c190158xU.A07 = z;
                c190158xU.A08 = C18O.A1W(c1cq3, c1cq2);
                anonymousClass273A00.A2O(c190168xV2);
                C190168xV c190168xV3 = new C190168xV(c41681s6, new C190158xU());
                C190158xU c190158xU2 = c190168xV3.A01;
                c190158xU2.A04 = fbUserSession;
                BitSet bitSet2 = c190168xV3.A02;
                bitSet2.set(2);
                c190168xV3.A2O(2132020846);
                c190158xU2.A06 = migColorScheme;
                bitSet2.set(1);
                c190158xU2.A03 = new ViewOnClickListenerC34491GaP(2, c41681s6, fbUserSession, user, threadKey, c8vc, c0x0, z2);
                bitSet2.set(3);
                c190168xV3.A2P(2132020848);
                c190168xV3.A2Q(EnumC34141dR.A0A);
                c190158xU2.A07 = true;
                c190168xV = c190168xV3;
                anonymousClass273 = anonymousClass273A00;
            } else {
                if (C1CQ.OUTGOING_REQUEST == c1cq2) {
                    i = 2132020824;
                } else if (c1cq3 == c1cq2) {
                    i = 2132020835;
                } else {
                    i = 2132020822;
                    if (C1CQ.ARE_FRIENDS != c1cq2) {
                    }
                }
                c190168xV2.A2O(i);
                c190158xU.A06 = migColorScheme;
                bitSet.set(1);
                boolean z22 = zA00;
                c190158xU.A03 = new ViewOnClickListenerC34491GaP(1, c41681s6, fbUserSession, interfaceC30148EAi, c1cq2, user, c0x0, z22);
                bitSet.set(3);
                c1cq = C1CQ.OUTGOING_REQUEST;
                if (c1cq != c1cq2) {
                }
                c190168xV2.A2P(i2);
                if (c1cq3 != c1cq2) {
                    c190168xV2.A2Q((c1cq3 != c1cq2 || C1CQ.ARE_FRIENDS == c1cq2) ? EnumC34141dR.A1g : c1cq == c1cq2 ? EnumC34141dR.A1d : EnumC34141dR.A1f);
                    c190158xU.A07 = z;
                    c190158xU.A08 = C18O.A1W(c1cq3, c1cq2);
                    anonymousClass273A00.A2O(c190168xV2);
                    C190168xV c190168xV32 = new C190168xV(c41681s6, new C190158xU());
                    C190158xU c190158xU22 = c190168xV32.A01;
                    c190158xU22.A04 = fbUserSession;
                    BitSet bitSet22 = c190168xV32.A02;
                    bitSet22.set(2);
                    c190168xV32.A2O(2132020846);
                    c190158xU22.A06 = migColorScheme;
                    bitSet22.set(1);
                    c190158xU22.A03 = new ViewOnClickListenerC34491GaP(2, c41681s6, fbUserSession, user, threadKey, c8vc, c0x0, z22);
                    bitSet22.set(3);
                    c190168xV32.A2P(2132020848);
                    c190168xV32.A2Q(EnumC34141dR.A0A);
                    c190158xU22.A07 = true;
                    c190168xV = c190168xV32;
                    anonymousClass273 = anonymousClass273A00;
                }
            }
        } else {
            AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
            C114035Wo c114035WoA06 = C114025Wn.A06(c41681s6);
            c114035WoA06.A2Q(fbUserSession);
            c114035WoA06.A2L("");
            c114035WoA06.A2T(c41681s6.A0P(2132020847));
            AbstractC93744aC.A1E(c114035WoA06, EnumC45451zD.A04);
            c114035WoA06.A2R(migColorScheme);
            c114035WoA06.A01.A01 = new ViewOnClickListenerC34491GaP(0, c41681s6, fbUserSession, user, threadKey, c8vc, c0x0, zA00);
            c190168xV = c114035WoA06;
            anonymousClass273 = anonymousClass273A002;
        }
        anonymousClass273.A2O(c190168xV);
        return anonymousClass273.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QO();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C9QO c9qo = (C9QO) abstractC64162vT;
        User user = this.A09;
        C24750yX.A0G(user, 3);
        c9qo.A00 = user.A0e;
        c9qo.A01 = true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, this.A01, this.A00, this.A06, this.A07, this.A09, this.A04, this.A03, this.A05, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
