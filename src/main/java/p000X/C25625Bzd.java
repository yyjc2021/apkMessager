package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bzd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25625Bzd extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EAG A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C23916BQt A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C25625Bzd() {
        super("FriendsTabRecommendedPublicChannelsSection");
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C25532By8) abstractC64162vT2).A00 = ((C25532By8) abstractC64162vT).A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        boolean z3 = ((C25532By8) super.A03).A00;
        FbUserSession fbUserSession = this.A00;
        C23916BQt c23916BQt = this.A02;
        C18O.A1Q(c44101wk, 0, fbUserSession);
        C24750yX.A0G(c23916BQt, 10);
        if (z3) {
            return;
        }
        if (c44101wk.A0V() != null) {
            AbstractC22364AkP.A10(c44101wk, true);
        }
        C272118f.A01(68126);
        List list = c23916BQt.A00;
        C272118f.A01(68619);
        List listA0p = AbstractC12100Xa.A0p(list, C18N.A08(C1CO.A08(), 36603463643306832L));
        C24750yX.A0G(listA0p, 0);
        C22369AkV.A04(CO7.A0P, null, null, null, C05A.A03(AbstractC93754aD.A1b("channels", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, listA0p, C29898E0r.A00))), 176, 2, 20, 3);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        ((C25532By8) super.A03).A00 = false;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        C23916BQt c23916BQt = this.A02;
        EAG eag = this.A01;
        C24750yX.A0G(c44101wk, 0);
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, c23916BQt, eag);
        C272118f.A01(68619);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C113425Ts c113425TsA05 = C113415Tr.A05(c44101wk);
        c113425TsA05.A2S(c44101wk.A0P(2132033687));
        c113425TsA05.A2R(migColorScheme);
        int size = c23916BQt.A00.size();
        C272118f.A01(68619);
        if (size > C18N.A08(C1CO.A08(), 36603463643306832L)) {
            c113425TsA05.A2P(2132033685);
            C113415Tr c113415Tr = c113425TsA05.A01;
            c113415Tr.A06 = "";
            c113415Tr.A08 = true;
            c113415Tr.A01 = DFJ.A01(fbUserSession, eag, c23916BQt, 34);
        }
        C113415Tr c113415TrA2N = c113425TsA05.A2N();
        C24750yX.A0C(c113415TrA2N);
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        c51502PvA00.A05(c113415TrA2N);
        AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA00);
        int iA08 = C18N.A08(C1CO.A08(), 36603463643503441L);
        C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
        BZA bzaA05 = C25406Bw6.A05(c44101wk);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c44101wk);
        AbstractC93744aC.A1D(anonymousClass273A00, EnumC45451zD.A03);
        EnumC681138n enumC681138n = EnumC681138n.ALL;
        float fA02 = AbstractC22353AkE.A02();
        AnonymousClass205 anonymousClass205 = ((AbstractC63432tz) anonymousClass273A00.A00).A00;
        if (anonymousClass205 != null) {
            anonymousClass205.A0e(enumC681138n, AbstractC22352AkD.A01(anonymousClass273A00, fA02));
        }
        for (BQI bqi : AbstractC12100Xa.A0p(c23916BQt.A00, iA08)) {
            C24750yX.A0G(bqi, 3);
            C24401BfC c24401BfC = new C24401BfC();
            c24401BfC.A00 = fbUserSession;
            c24401BfC.A03 = migColorScheme;
            c24401BfC.A02 = bqi;
            c24401BfC.A01 = eag;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass273A00.A2P(c24401BfC);
        }
        bzaA05.A2P(anonymousClass273A00);
        c51502PvA002.A05(bzaA05.A2N());
        return AbstractC22356AkH.A0O(c45131yYA0W, c51502PvA002.A01());
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C25532By8();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25625Bzd c25625Bzd = (C25625Bzd) abstractC874845h;
                MigColorScheme migColorScheme = this.A03;
                MigColorScheme migColorScheme2 = c25625Bzd.A03;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25625Bzd.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                EAG eag = this.A01;
                EAG eag2 = c25625Bzd.A01;
                if (eag != null) {
                    if (!eag.equals(eag2)) {
                        return false;
                    }
                } else if (eag2 != null) {
                    return false;
                }
                C23916BQt c23916BQt = this.A02;
                C23916BQt c23916BQt2 = c25625Bzd.A02;
                if (c23916BQt != null) {
                    if (!c23916BQt.equals(c23916BQt2)) {
                        return false;
                    }
                } else if (c23916BQt2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
