package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.BitSet;

/* renamed from: X.3ia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77373ia extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Uri A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC89334Eq A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A05;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A06;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C50932Nd A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CommunityMessagingCommunityType A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44791xx A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44941yE A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C4KC A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27599CyL A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C22794Arm A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C3HH A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C3GZ A0G;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC28011By A0H;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A0J;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A0K;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC875945w A0L;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A0M;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0N;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0O;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0P;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0Q;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0R;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0S;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0T;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0U;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0V;

    public C77373ia() {
        super("FoldersLayout");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C52122Sr c52122Sr;
        String str;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C82753sd.A02(c89744Gn.A00.A00, (C92444Ty) obj);
            return null;
        }
        if (i == -974099156) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            boolean z = ((C26913Clc) obj).A00;
            C1GB c1gb = c41681s6.A02;
            if (z) {
                if (c1gb != null) {
                    c52122Sr = new C52122Sr(new Object[0], 0);
                    str = "updateState:FoldersLayout.setHeaderTitleVisible";
                    c41681s6.A0S(c52122Sr, str);
                }
            } else if (c1gb != null) {
                c52122Sr = new C52122Sr(C18N.A1Z(), 1);
                str = "updateState:FoldersLayout.setHeaderTitleInvisible";
                c41681s6.A0S(c52122Sr, str);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C93914aV c93914aVA2N;
        C25380Bvg c25380Bvg;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C4QQ c4qq = (C4QQ) anonymousClass260A0I.A00();
        MigColorScheme migColorScheme = this.A0I;
        FbUserSession fbUserSession = this.A04;
        boolean z = this.A0Q;
        boolean z2 = this.A0V;
        C27599CyL c27599CyL = this.A0D;
        InterfaceC36401HRb interfaceC36401HRb = this.A0K;
        C44941yE c44941yE = this.A0B;
        ImmutableList immutableList = this.A0N;
        C44791xx c44791xx = this.A0A;
        C4KC c4kc = this.A0C;
        C3GZ c3gz = this.A0G;
        AbstractC89334Eq abstractC89334Eq = this.A03;
        InterfaceC875945w interfaceC875945w = this.A0L;
        C22794Arm c22794Arm = this.A0E;
        EnumC28011By enumC28011By = this.A0H;
        boolean z3 = this.A0P;
        C0X0 c0x0 = this.A02;
        C50932Nd c50932Nd = this.A08;
        CommunityMessagingCommunityType communityMessagingCommunityType = this.A09;
        String str = this.A0O;
        Uri uri = this.A01;
        ImmutableList immutableList2 = this.A0M;
        C3HH c3hh = this.A0F;
        C1GB c1gb = this.A05;
        C1GB c1gb2 = this.A07;
        C1GB c1gb3 = this.A06;
        InterfaceC36401HRb interfaceC36401HRb2 = this.A0J;
        boolean z4 = this.A0S;
        boolean z5 = this.A0R;
        boolean z6 = this.A0U;
        int i = this.A00;
        boolean z7 = this.A0T;
        C57162hE c57162hE = c4qq.A00;
        C22947AuK c22947AuK = c4qq.A01;
        boolean z8 = c4qq.A02;
        C4C0 c4c0 = (C4C0) C28231Dh.A01(c41681s6.A0C, 82675);
        EnumC28021Bz enumC28021Bz = EnumC28021Bz.A0B;
        ImmutableMap immutableMap = EnumC28011By.A00;
        if (immutableMap.containsKey(enumC28011By)) {
            enumC28021Bz = enumC28011By == EnumC28011By.A0E ? communityMessagingCommunityType == CommunityMessagingCommunityType.A02 ? EnumC28021Bz.A10 : EnumC28021Bz.A0h : (EnumC28021Bz) immutableMap.get(enumC28011By);
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        if (!z || str == null) {
            c93914aVA2N = null;
        } else {
            C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
            c93934aXA05.A2c(true);
            c93934aXA05.A1m(c57162hE);
            Boolean boolValueOf = Boolean.valueOf(z6);
            Boolean boolValueOf2 = Boolean.valueOf(z7);
            Boolean boolValueOf3 = Boolean.valueOf(z8);
            Boolean boolValueOf4 = Boolean.valueOf(z5);
            String strA0Q = str;
            boolean zBooleanValue = boolValueOf.booleanValue();
            if (zBooleanValue && boolValueOf2.booleanValue()) {
                strA0Q = c41681s6.A0P(2132021940);
            } else if (zBooleanValue && i > 0) {
                strA0Q = c41681s6.A0Q(2132029386, AnonymousClass001.A1Z(i));
            } else if (!boolValueOf3.booleanValue() && !boolValueOf4.booleanValue()) {
                strA0Q = null;
            }
            c93934aXA05.A2X(strA0Q);
            c93934aXA05.A2U(z6 ? EnumC34121dP.A03 : z4 ? EnumC34121dP.A05 : EnumC34121dP.A02);
            c93934aXA05.A2a(false);
            c93934aXA05.A2V(interfaceC36401HRb);
            C93914aV c93914aV = c93934aXA05.A01;
            c93914aV.A07 = interfaceC36401HRb2;
            c93934aXA05.A2T(migColorScheme);
            c93934aXA05.A2Y(immutableList2);
            c93914aV.A01 = 0;
            c93914aV.A03 = (z6 || !z4) ? null : c4c0.A00;
            c93914aV.A05 = EnumC93924aW.A02;
            c93914aVA2N = c93934aXA05.A2N();
        }
        c26uA01.A2P(c93914aVA2N);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        if (c27599CyL == null) {
            c25380Bvg = null;
        } else {
            BXS bxsA05 = C25380Bvg.A05(c41681s6);
            C25380Bvg c25380Bvg2 = bxsA05.A01;
            c25380Bvg2.A00 = fbUserSession;
            BitSet bitSet = bxsA05.A02;
            bitSet.set(1);
            c25380Bvg2.A02 = migColorScheme;
            bitSet.set(0);
            c25380Bvg2.A01 = c27599CyL;
            bitSet.set(2);
            AbstractC88894Cm.A03(bitSet, bxsA05.A03);
            bxsA05.A0D();
            c25380Bvg = bxsA05.A01;
        }
        c2SdA05.A2S(c25380Bvg);
        c2SdA05.A2a(true);
        new C44101wk(c41681s6);
        C22787Are c22787Are = new C22787Are();
        c22787Are.A01 = fbUserSession;
        c22787Are.A06 = c44941yE;
        c22787Are.A0D = immutableList;
        c22787Are.A07 = c4kc;
        c22787Are.A09 = c3hh;
        c22787Are.A05 = c44791xx;
        c22787Are.A0B = migColorScheme;
        c22787Are.A02 = c1gb == null ? null : c1gb.makeShallowCopy();
        c22787Are.A03 = c1gb2 == null ? null : c1gb2.makeShallowCopy();
        c22787Are.A0A = c3gz;
        c22787Are.A0E = str;
        c22787Are.A00 = uri;
        c22787Are.A0F = z5;
        c22787Are.A0G = z2;
        c22787Are.A08 = c22794Arm;
        c22787Are.A04 = c41681s6.A06(C1GE.A03, C77373ia.class, "FoldersLayout", null, -974099156);
        c22787Are.A0C = interfaceC875945w;
        c2SdA05.A2W(c22787Are);
        int iAWt = migColorScheme.AWt();
        C2SV c2sv = c2SdA05.A01;
        c2sv.A05 = iAWt;
        c2sv.A0P = Integer.valueOf(migColorScheme.AeB());
        c2SdA05.A2R(abstractC89334Eq);
        c2SdA05.A2R(c22947AuK);
        c2sv.A0O = null;
        c2SdA05.A0W(1.0f);
        c26uA01.A2P(c2SdA05.A2N());
        c26uA01.A2O((z6 || !z3 || c0x0 == null) ? null : C50952Nf.A00.A01(c0x0, fbUserSession, c41681s6, c50932Nd, enumC28021Bz, migColorScheme, null, null, null, false));
        c26uA01.A2P(c1gb3);
        c26uA01.A0q(100.0f);
        c26uA01.A0b(100.0f);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C4QQ();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C4QQ c4qq = (C4QQ) abstractC64162vT;
        C57162hE c57162hE = new C57162hE();
        C22947AuK c22947AuK = new C22947AuK(c41681s6, c57162hE);
        c4qq.A00 = c57162hE;
        c4qq.A01 = c22947AuK;
        c4qq.A02 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[34];
        boolean zA1X = C18O.A1X(new Object[]{this.A0M, Boolean.valueOf(this.A0P), Boolean.valueOf(this.A0Q), this.A0I, this.A09, this.A0F, this.A04, this.A0H, this.A0D, this.A0E, Boolean.valueOf(this.A0R), this.A02, this.A0A, this.A0B, this.A0N, Boolean.valueOf(this.A0S), Boolean.valueOf(this.A0T), Boolean.valueOf(this.A0U), Boolean.valueOf(this.A0V), this.A0C, this.A0J, this.A08, Integer.valueOf(this.A00), this.A03, this.A01, this.A05, this.A0L}, objArr);
        System.arraycopy(new Object[]{this.A06, this.A07, this.A0O, Integer.valueOf(zA1X ? 1 : 0), null, this.A0K, this.A0G}, zA1X ? 1 : 0, objArr, 27, 7);
        return objArr;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C77373ia c77373ia = (C77373ia) super.makeShallowCopy();
        C1GB c1gb = c77373ia.A05;
        c77373ia.A05 = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = c77373ia.A06;
        c77373ia.A06 = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        C1GB c1gb3 = c77373ia.A07;
        c77373ia.A07 = c1gb3 != null ? c1gb3.makeShallowCopy() : null;
        return c77373ia;
    }
}
