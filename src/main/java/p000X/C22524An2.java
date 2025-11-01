package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.An2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22524An2 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A06;
    public C52052Sj A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C169547w8 A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC164647mX A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30142EAc A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C144636p9 A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0C;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A0D;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Set A0E;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0I;

    public C22524An2() {
        super("ReactionsAndActionDrawerComponent");
    }

    public static BZ1 A05(C41681s6 c41681s6) {
        C22524An2 c22524An2 = new C22524An2();
        BZ1 bz1 = new BZ1(c22524An2, c41681s6, 0, 0);
        bz1.A03 = new String[]{"actionDrawerComponent", "actionDrawerCreatorHeight", "animatedReactionsEnabled", "containerWidthSize", "currentUserReactions", "fbUserSession", "isAuthorViewer", "messageId", "reactionsBarBackgroundColor", "reactionsBarInteractor", "reactionsBarYPosition", "reactionsList", "selectedReactionBackgroundColor", "shouldShowReactionsBar", "shouldUseContextMenu"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(15);
        bz1.A02 = bitSetA1D;
        bz1.A01 = c22524An2;
        bz1.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bz1;
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        float fA00;
        boolean z = this.A0I;
        C24750yX.A0G(c41681s6, 0);
        C51932Rw c51932RwA02 = AbstractC51872Rq.A02("ACTION_DRAWER_TRANSITION_KEY");
        if (z) {
            AbstractC22352AkD.A1L(c51932RwA02);
            AbstractC165607oQ.A1R(c51932RwA02, 50);
            fA00 = 0.0f;
        } else {
            c51932RwA02.A03(C2IU.A08);
            AbstractC165607oQ.A1R(c51932RwA02, 250);
            fA00 = AbstractC1732086v.A00(C41681s6.A00(c41681s6));
        }
        c51932RwA02.A01(fA00);
        return c51932RwA02;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C22528An6 c22528An6 = (C22528An6) C1GB.A01(c1gf.A00).A00();
            InterfaceC30142EAc interfaceC30142EAc = ((C22524An2) c4aq).A0A;
            boolean z = c22528An6.A00;
            C24750yX.A0G(interfaceC30142EAc, 1);
            if (!z) {
                interfaceC30142EAc.DC1();
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C22521Amz c22521Amz;
        C22528An6 c22528An6 = (C22528An6) C1GB.A01(c41681s6).A00();
        FbUserSession fbUserSession = this.A05;
        C1GB c1gb = this.A06;
        int i = this.A00;
        Set set = this.A0E;
        String str = this.A0C;
        InterfaceC30142EAc interfaceC30142EAc = this.A0A;
        int i2 = this.A03;
        List list = this.A0D;
        boolean z = this.A0H;
        boolean z2 = this.A0I;
        boolean z3 = this.A0G;
        boolean z4 = this.A0F;
        int i3 = this.A02;
        int i4 = this.A04;
        C169547w8 c169547w8 = this.A08;
        C144636p9 c144636p9 = this.A0B;
        InterfaceC164647mX interfaceC164647mX = this.A09;
        boolean z5 = c22528An6.A00;
        boolean zA1W = AbstractC93744aC.A1W(fbUserSession);
        int iA03 = AbstractC22357AkI.A03(set, str, 4);
        C24750yX.A0G(interfaceC30142EAc, 6);
        C24750yX.A0G(list, 8);
        C26u c26uA01 = C26D.A01(c41681s6, null, zA1W ? 1 : 0);
        C1GB c1gbA2N = null;
        if (z) {
            C22525An3 c22525An3 = new C22525An3(c41681s6, new C22521Amz());
            c22521Amz = c22525An3.A01;
            c22521Amz.A03 = fbUserSession;
            BitSet bitSet = c22525An3.A02;
            bitSet.set(3);
            c22521Amz.A0A = set;
            bitSet.set(1);
            c22521Amz.A04 = c169547w8;
            bitSet.set(2);
            c22521Amz.A0C = z5;
            c22521Amz.A08 = str;
            bitSet.set(6);
            c22521Amz.A05 = interfaceC164647mX;
            bitSet.set(iA03);
            c22521Amz.A00 = i3;
            bitSet.set(7);
            c22521Amz.A06 = interfaceC30142EAc;
            bitSet.set(8);
            c22521Amz.A09 = list;
            bitSet.set(9);
            c22521Amz.A01 = i4;
            bitSet.set(10);
            c22521Amz.A02 = i2;
            bitSet.set(13);
            c22521Amz.A07 = c144636p9;
            bitSet.set(12);
            c22521Amz.A0D = z3;
            bitSet.set(4);
            c22521Amz.A0E = z2;
            bitSet.set(11);
            c22521Amz.A0B = z4;
            bitSet.set(zA1W ? 1 : 0);
            AbstractC165627oS.A1F(c22525An3, bitSet, c22525An3.A03, 14);
        } else {
            c22521Amz = null;
        }
        c26uA01.A2P(c22521Amz);
        if (!z5) {
            if (z2) {
                C26u c26uA012 = C26D.A01(c41681s6, null, zA1W ? 1 : 0);
                c26uA012.A19(i);
                C2GO c2goA0e = AbstractC165607oQ.A0e(c1gb, c41681s6);
                c2goA0e.A2C("ACTION_DRAWER_TRANSITION_KEY");
                c2goA0e.A0S();
                c2goA0e.A22(AnonymousClass277.TOP, (-i2) + i);
                c2goA0e.A22(z3 ? AnonymousClass277.END : AnonymousClass277.START, AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19001b));
                c2goA0e.A1o(z3 ? C28u.FLEX_END : C28u.FLEX_START);
                c1gbA2N = AbstractC165607oQ.A0X(c26uA012, c2goA0e.A2N());
            } else {
                C2GO c2goA0e2 = AbstractC165607oQ.A0e(c1gb, c41681s6);
                c2goA0e2.A2C("ACTION_DRAWER_TRANSITION_KEY");
                c2goA0e2.A0S();
                c1gbA2N = c2goA0e2.A2N();
            }
        }
        c26uA01.A2P(c1gbA2N);
        AbstractC165607oQ.A1N(c26uA01, c41681s6, C22524An2.class, "ReactionsAndActionDrawerComponent");
        c26uA01.A0K();
        c26uA01.A0b(100.0f);
        c26uA01.A2S(EnumC49622Gn.FLEX_END);
        c26uA01.A0q(100.0f);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C22528An6();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == 892946138) {
            C41681s6 c41681s6 = c52052Sj.A00;
            C22524An2 c22524An2 = (C22524An2) c52052Sj.A01;
            InterfaceC30142EAc interfaceC30142EAc = c22524An2.A0A;
            boolean z = c22524An2.A0I;
            C18O.A1K(c41681s6, 0, interfaceC30142EAc);
            float fA00 = AbstractC1732086v.A00(C41681s6.A00(c41681s6));
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22352AkD.A0U(new Object[]{Float.valueOf(fA00), interfaceC30142EAc, Boolean.valueOf(z)}, 0), "updateState:ReactionsAndActionDrawerComponent.beginDismissalAnimation");
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A07;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, Integer.valueOf(this.A00), Boolean.valueOf(this.A0F), Integer.valueOf(this.A01), this.A0E, this.A08, this.A05, Boolean.valueOf(this.A0G), this.A09, this.A0C, Integer.valueOf(this.A02), this.A0A, Integer.valueOf(this.A03), this.A0D, Integer.valueOf(this.A04), Boolean.valueOf(this.A0H), Boolean.valueOf(this.A0I), this.A0B};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C22524An2 c22524An2 = (C22524An2) super.makeShallowCopy();
        c22524An2.A06 = AbstractC93754aD.A0R(c22524An2.A06);
        return c22524An2;
    }
}
