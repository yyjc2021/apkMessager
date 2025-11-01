package p000X;

import android.graphics.drawable.ColorDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import redex.C$StoreFenceHelper;

/* renamed from: X.9PP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PP extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A07;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2ZY A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21908AcS A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22073Af9 A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    public C9PP() {
        super("FailRetryDecoratorComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1338247159) {
            C9PP c9pp = (C9PP) c89744Gn.A00.A01;
            FbUserSession fbUserSession = c9pp.A07;
            InterfaceC21908AcS interfaceC21908AcS = c9pp.A0A;
            InterfaceC22073Af9 interfaceC22073Af9 = c9pp.A0B;
            C18P.A1I(fbUserSession, interfaceC21908AcS);
            if (interfaceC22073Af9 != null) {
                interfaceC22073Af9.CQm(interfaceC21908AcS);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0051  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        C9QL c9ql = (C9QL) AbstractC165617oR.A0K(c41681s6);
        C2ZY c2zy = this.A09;
        String strA0P = this.A0C;
        C1GB c1gbA2N = this.A08;
        FbUserSession fbUserSession = this.A07;
        InterfaceC21908AcS interfaceC21908AcS = this.A0A;
        boolean z2 = this.A0D;
        int i = this.A03;
        int i2 = this.A01;
        int i3 = this.A00;
        int i4 = this.A05;
        int i5 = this.A06;
        int i6 = this.A04;
        InterfaceC22073Af9 interfaceC22073Af9 = this.A0B;
        ColorDrawable colorDrawable = c9ql.A00;
        AbstractC93764aE.A0k(1, c2zy, c1gbA2N, fbUserSession);
        C24750yX.A0G(interfaceC21908AcS, 5);
        C24750yX.A0G(colorDrawable, 14);
        if (c2zy != C2ZY.A04 || interfaceC22073Af9 == null) {
            z = false;
        } else {
            C4A5 c4a5A03 = C1CO.A03();
            if (((C131016Ek) interfaceC21908AcS).A00 instanceof C5WZ) {
                boolean zA1X = C18N.A1X(c4a5A03, 72340525009343891L);
                z = true;
                if (!zA1X) {
                }
            }
        }
        if (strA0P == null || strA0P.length() == 0) {
            if (!z) {
                i6 = 2132029171;
            }
            strA0P = c41681s6.A0P(i6);
        }
        if (!z2) {
            C2GO c2goA00 = C2GL.A00(c41681s6);
            c2goA00.A1R(colorDrawable);
            c2goA00.A2P(c1gbA2N);
            c1gbA2N = c2goA00.A2N();
        }
        C26u c26uA00 = C26D.A00(c41681s6);
        C28u c28u = C28u.FLEX_END;
        c26uA00.A2R(c28u);
        c26uA00.A0K();
        c26uA00.A21(AnonymousClass277.RIGHT, C01882._name_removed__res_0x7f190004);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2P(c1gbA2N);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A1z(AnonymousClass277.LEFT, 2132344837);
        c2ggA05.A1A(C01882._name_removed__res_0x7f19001b);
        c2ggA05.A1K(C01882._name_removed__res_0x7f19001b);
        c2ggA05.A1o(c28u);
        int i7 = i2;
        if (z) {
            i7 = i;
        }
        c2ggA05.A2P(i7);
        c2ggA05.A2S(C01892.fb_ic_caution_circle_filled_24);
        c2ggA05.A0D();
        anonymousClass273A01.A2P(c2ggA05.A00);
        AbstractC165607oQ.A1K(c26uA00, anonymousClass273A01);
        if (z) {
            i2 = i;
        }
        C29Y c29y = C29X.A02;
        C24750yX.A0G(c29y, 6);
        C195949Lp c195949Lp = new C195949Lp();
        c195949Lp.A05 = strA0P;
        c195949Lp.A00 = i3;
        c195949Lp.A01 = i4;
        c195949Lp.A03 = i5;
        c195949Lp.A02 = i2;
        c195949Lp.A04 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA00.A2P(c195949Lp);
        if (z && interfaceC22073Af9 != null) {
            c26uA00.A1a(c41681s6.A0E(C9PP.class, "FailRetryDecoratorComponent", -1338247159));
        }
        return c26uA00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QL();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        int i = this.A02;
        C24750yX.A0G(c41681s6, 0);
        ((C9QL) abstractC64162vT).A00 = new ColorDrawable(AbstractC43351vP.A06(i, 128));
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A0D), this.A0C, this.A0B, this.A07, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A0A, this.A08, Integer.valueOf(this.A03), Integer.valueOf(this.A04), Integer.valueOf(this.A05), this.A09, Integer.valueOf(this.A06)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C9PP c9pp = (C9PP) super.makeShallowCopy();
        c9pp.A08 = AbstractC93754aD.A0R(c9pp.A08);
        return c9pp;
    }
}
