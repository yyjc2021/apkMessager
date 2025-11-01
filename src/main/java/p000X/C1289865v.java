package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import java.util.BitSet;

/* renamed from: X.65v */
/* loaded from: classes4.dex */
public final class C1289865v extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1290065y A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C96O A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    public C1289865v() {
        super("OverlayComponent");
        this.A01 = 1;
    }

    public static C65w A05(C41681s6 c41681s6) {
        return new C65w(c41681s6, new C1289865v());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C96L c96lA2N;
        AnonymousClass273 anonymousClass273A00;
        C1GB c183458kG;
        FbUserSession fbUserSession = this.A03;
        C1GB c1gb = this.A04;
        int i = this.A02;
        boolean z = this.A07;
        C1290065y c1290065y = this.A05;
        C96O c96o = this.A06;
        int iA03 = this.A00;
        int i2 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c1gb, 2);
        C273418w c273418wA00 = C273318u.A00(67388);
        C1GB c1gb2 = c1gb;
        if (c1290065y != null || c96o != null) {
            if (iA03 == 0) {
                iA03 = c41681s6.A0E.A03(C01872._name_removed__res_0x7f1800d2);
            }
            if (c96o != null) {
                C96K c96k = new C96K(c41681s6, new C96L());
                c96k.A2Q(iA03);
                c96k.A2R(c96o);
                c96k.A2P(i2);
                c96k.A0R();
                c96k.A0Q();
                c96lA2N = c96k.A2N();
            } else {
                c96lA2N = null;
            }
            if (c1290065y == null) {
                c183458kG = c1gb;
                anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            } else if (z) {
                c273418wA00.get();
                AnonymousClass660 anonymousClass660 = new AnonymousClass660(c41681s6, new C65z());
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A2P(c1gb);
                C29Y c29y = C29X.A02;
                anonymousClass273A01.A2P(new AnonymousClass661(new C29X(new C29X(null, new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), new C61682qx(C0RG.A01, 1, Double.doubleToRawLongBits(0.0d))), c1290065y));
                anonymousClass273A01.A2P(c96lA2N);
                AnonymousClass271 anonymousClass271 = anonymousClass273A01.A00;
                C65z c65z = anonymousClass660.A01;
                c65z.A00 = anonymousClass271 == null ? null : anonymousClass271.makeShallowCopy();
                BitSet bitSet = anonymousClass660.A02;
                bitSet.set(0);
                AbstractC88894Cm.A05(bitSet, anonymousClass660.A03, 1);
                c1gb2 = c65z;
                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                    anonymousClass660.A0D();
                    return c65z;
                }
            } else {
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A012.A2P(c1gb);
                C29Y c29y2 = C29X.A02;
                c183458kG = new C183458kG(new C29X(new C29X(null, new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), new C61682qx(C0RG.A01, 1, Double.doubleToRawLongBits(0.0d))), c1290065y, i);
                anonymousClass273A00 = anonymousClass273A012;
            }
            anonymousClass273A00.A2P(c183458kG);
            anonymousClass273A00.A2P(c96lA2N);
            return anonymousClass273A00.A00;
        }
        return c1gb2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A07), this.A04, this.A05, this.A03, this.A06, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C1289865v c1289865v = (C1289865v) super.makeShallowCopy();
        c1289865v.A04 = AbstractC93754aD.A0R(c1289865v.A04);
        return c1289865v;
    }
}
