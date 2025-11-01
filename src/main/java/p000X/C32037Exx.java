package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Exx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32037Exx extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C31774Et9 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34025G0s A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C34175GAv A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public S2B A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0B;

    public C32037Exx() {
        super("OnlyActiveAdminLobbyLayout");
    }

    public static final C32033Ext A05(FbUserSession fbUserSession, C41681s6 c41681s6, C31774Et9 c31774Et9, C34025G0s c34025G0s, C8JM c8jm, C185128nE c185128nE, MigColorScheme migColorScheme, boolean z) {
        C57162hE c57162hE = new C57162hE();
        C31856EuV c31856EuVA05 = C32033Ext.A05(c41681s6);
        ImmutableList immutableListAwE = c31774Et9.AwE();
        C32033Ext c32033Ext = c31856EuVA05.A01;
        c32033Ext.A03 = immutableListAwE;
        BitSet bitSet = c31856EuVA05.A02;
        bitSet.set(5);
        c32033Ext.A07 = z;
        bitSet.set(3);
        c31856EuVA05.A2C("ringable_user_list_key");
        c32033Ext.A05 = c31774Et9.B4c();
        bitSet.set(8);
        c32033Ext.A06 = c31774Et9.BVo();
        bitSet.set(2);
        c32033Ext.A00 = fbUserSession;
        bitSet.set(1);
        String strAwi = c31774Et9.Awi();
        if (strAwi == null) {
            strAwi = "";
        }
        c32033Ext.A04 = strAwi;
        bitSet.set(7);
        c32033Ext.A09 = c31774Et9.BE3();
        bitSet.set(9);
        c32033Ext.A08 = true;
        bitSet.set(4);
        c32033Ext.A01 = new C35273GpG(fbUserSession, c41681s6, c31774Et9, c34025G0s, c8jm, c185128nE);
        bitSet.set(6);
        c32033Ext.A02 = migColorScheme;
        bitSet.set(0);
        c31856EuVA05.A1m(c57162hE);
        AbstractC88894Cm.A05(bitSet, c31856EuVA05.A03, 10);
        c31856EuVA05.A0D();
        return c31856EuVA05.A01;
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "ringable_user_list_key");
        c51932RwA00.A03(C2IU.A08);
        return c51932RwA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1803022739) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            C24750yX.A0I(c41681s6, ((C32037Exx) c4aq).A04);
            AbstractC29061Hl.A06(AbstractC175878It.A00(C41681s6.A00(c41681s6), "OnlyActiveAdminLobbyLayoutSpec"), 67152);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C31988Ews c31988Ews;
        C25457Bwv c25457BwvA2N;
        C9PZ c9pzA2N;
        C34025G0s c34025G0s;
        C8JM c8jm;
        C185128nE c185128nE;
        MigColorScheme migColorScheme;
        boolean z;
        C1GB c1gbA05;
        C32076Eya c32076Eya = (C32076Eya) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A03;
        C31774Et9 c31774Et9 = this.A04;
        View.OnClickListener onClickListener = this.A00;
        S2B s2b = this.A07;
        C34025G0s c34025G0s2 = this.A05;
        S2B s2b2 = this.A08;
        S2B s2b3 = this.A0A;
        MigColorScheme migColorScheme2 = this.A0B;
        C34175GAv c34175GAv = this.A06;
        S2B s2b4 = this.A09;
        View.OnClickListener onClickListener2 = this.A02;
        View.OnClickListener onClickListener3 = this.A01;
        boolean z2 = c32076Eya.A00;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A1V(c31774Et9, onClickListener, s2b, c34025G0s2, s2b2);
        AbstractC22360AkL.A1Q(s2b3, migColorScheme2);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67152);
        C29931Lm c29931LmA0J = ECF.A0J(fbUserSession, 68187);
        C272118f.A01(82057);
        AnonymousClass273 anonymousClass273A00 = null;
        C31854EuT c31854EuT = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        boolean z3 = c31774Et9.A09;
        c26uA01.A15(z3 ? 2130706432 : 1442840576);
        if (z2) {
            C185128nE c185128nE2 = (C185128nE) c29931LmA0L.get();
            c34025G0s = c34025G0s2;
            c8jm = (C8JM) c29931LmA0J.get();
            c185128nE = c185128nE2;
            migColorScheme = migColorScheme2;
            z = z2;
        } else {
            c26uA01.A1l(c41681s6.A0C(C32037Exx.class, "OnlyActiveAdminLobbyLayout"));
            boolean zBDq = c31774Et9.BDq();
            c26uA01.A2O(GFY.A01(fbUserSession, c41681s6, c31774Et9, c34175GAv, s2b, s2b2, s2b4, migColorScheme2, zBDq ? c31774Et9.Awi() : null, false, true));
            if (!zBDq) {
                anonymousClass273A00 = GFY.A00(fbUserSession, c41681s6, c31774Et9.AwZ(), migColorScheme2, c31774Et9.Agz(), c31774Et9.Awg(), c31774Et9.Awi(), c31774Et9.Awh(), c31774Et9.BO9(), false, z3, false, c31774Et9.BYl(), true, false, c31774Et9.BWa());
            }
            c26uA01.A2O(anonymousClass273A00);
            Integer num = c31774Et9.A04;
            if (num != null || zBDq) {
                c31988Ews = null;
            } else {
                C31988Ews c31988Ews2 = new C31988Ews();
                C31850EuP c31850EuP = new C31850EuP(c31988Ews2, c41681s6, 0, 0);
                c31850EuP.A03 = new String[]{"buttonClickListener", "colorScheme", "fbUserSession"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                c31850EuP.A02 = bitSetA1D;
                c31850EuP.A01 = c31988Ews2;
                c31850EuP.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c31988Ews2.A01 = fbUserSession;
                bitSetA1D.set(2);
                c31850EuP.A0G();
                c31850EuP.A0s(6.0f);
                C31988Ews c31988Ews3 = c31850EuP.A01;
                c31988Ews3.A02 = migColorScheme2;
                BitSet bitSet = c31850EuP.A02;
                bitSet.set(1);
                c31988Ews3.A00 = onClickListener;
                bitSet.set(0);
                AbstractC88894Cm.A05(bitSet, c31850EuP.A03, 3);
                c31850EuP.A0D();
                c31988Ews = c31850EuP.A01;
            }
            c26uA01.A2P(c31988Ews);
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A0K();
            c26uA01.A2O(anonymousClass273A01);
            if (num != null) {
                String strA0P = c41681s6.A0P(2132024820);
                C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
                c24067BZoA05.A2T(strA0P);
                c24067BZoA05.A2L("");
                c24067BZoA05.A0G();
                c24067BZoA05.A0s(16.0f);
                c24067BZoA05.A2R(migColorScheme2);
                c24067BZoA05.A2Q(onClickListener3);
                c25457BwvA2N = c24067BZoA05.A2N();
                C24750yX.A0C(c25457BwvA2N);
            } else {
                c25457BwvA2N = null;
            }
            c26uA01.A2P(c25457BwvA2N);
            if (c31774Et9.A08) {
                C9JX c9jxA05 = C9PZ.A05(c41681s6);
                c9jxA05.A01.A01 = fbUserSession;
                c9jxA05.A02.set(1);
                c9jxA05.A0G();
                C9PZ c9pz = c9jxA05.A01;
                c9pz.A02 = migColorScheme2;
                c9jxA05.A02.set(0);
                c9pz.A00 = onClickListener2;
                c9pzA2N = c9jxA05.A2N();
            } else {
                c9pzA2N = null;
            }
            c26uA01.A2P(c9pzA2N);
            if (c31774Et9.BE3()) {
                C31986Ewq c31986Ewq = new C31986Ewq();
                c31854EuT = new C31854EuT(c31986Ewq, c41681s6, 0, 0);
                c31854EuT.A03 = new String[]{"colorScheme", "fbUserSession", "legalDisclaimerTextRes"};
                BitSet bitSetA1D2 = AbstractC93734aB.A1D(3);
                c31854EuT.A02 = bitSetA1D2;
                c31854EuT.A01 = c31986Ewq;
                c31854EuT.A00 = c41681s6;
                bitSetA1D2.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c31986Ewq.A00 = c31774Et9.Aw1();
                bitSetA1D2.set(2);
                c31986Ewq.A01 = migColorScheme2;
                bitSetA1D2.set(0);
                c31854EuT.A0u(9.0f);
                c31854EuT.A0r(12.0f);
            }
            c26uA01.A2O(c31854EuT);
            if (zBDq) {
                C31848EuN c31848EuNA05 = C32028Exo.A05(c41681s6);
                String strBBC = c31774Et9.BBC();
                if (strBBC == null) {
                    throw AnonymousClass001.A0O();
                }
                c31848EuNA05.A01.A00 = strBBC;
                BitSet bitSet2 = c31848EuNA05.A02;
                bitSet2.set(0);
                c31848EuNA05.A0Y(100.0f);
                AbstractC88894Cm.A05(bitSet2, c31848EuNA05.A03, 1);
                c31848EuNA05.A0D();
                c1gbA05 = c31848EuNA05.A01;
                return AbstractC165607oQ.A0X(c26uA01, c1gbA05);
            }
            C185128nE c185128nE3 = (C185128nE) c29931LmA0L.get();
            c34025G0s = c34025G0s2;
            c8jm = (C8JM) c29931LmA0J.get();
            c185128nE = c185128nE3;
            migColorScheme = migColorScheme2;
            z = false;
        }
        c1gbA05 = A05(fbUserSession, c41681s6, c31774Et9, c34025G0s, c8jm, c185128nE, migColorScheme, z);
        return AbstractC165607oQ.A0X(c26uA01, c1gbA05);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32076Eya();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C32076Eya) abstractC64162vT).A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A05, this.A07, this.A0B, this.A01, this.A04, this.A03, this.A08, this.A09, this.A02, this.A0A, this.A06};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
