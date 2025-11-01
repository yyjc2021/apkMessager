package p000X;

import android.content.Context;
import android.view.ViewConfiguration;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bxc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25500Bxc extends AbstractC63432tz {
    public static final InterfaceC44603KzN A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A02;
    public C89744Gn A03;
    public C89744Gn A04;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A05;
    public C52052Sj A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44603KzN A07;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    static {
        C2SW c2sw = new C2SW();
        c2sw.A01 = 0;
        c2sw.A02 = Integer.MAX_VALUE;
        A0A = c2sw.ACS();
    }

    public C25500Bxc() {
        super("ViewPagerComponent");
        this.A00 = 0;
        this.A09 = false;
        this.A07 = A0A;
    }

    public static C52082Sn A05(C41681s6 c41681s6) {
        String strA0O = c41681s6.A0O();
        CY4 cy4 = new CY4();
        cy4.A00 = strA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C52082Sn c52082Sn = (C52082Sn) c41681s6.A0N(cy4, strA0O, 0);
        if (c52082Sn != null) {
            return c52082Sn;
        }
        C52082Sn c52082Sn2 = new C52082Sn();
        c41681s6.A0U(cy4, c52082Sn2, strA0O, 0);
        return c52082Sn2;
    }

    public static BZ2 A06(C41681s6 c41681s6) {
        C25500Bxc c25500Bxc = new C25500Bxc();
        BZ2 bz2 = new BZ2(c25500Bxc, c41681s6, 0, 0);
        bz2.A03 = new String[]{"data"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        bz2.A02 = bitSetA1D;
        bz2.A01 = c25500Bxc;
        bz2.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bz2;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        } else if (i == 239257522) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            Object obj2 = ((C27075CoS) obj).A00;
            C1GB c1gb = c41681s6.A02;
            C89744Gn c89744Gn2 = c1gb != null ? ((C25500Bxc) c1gb).A04 : null;
            C27075CoS c27075CoS = new C27075CoS();
            c27075CoS.A00 = obj2;
            return c89744Gn2.A00(c27075CoS);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25559ByZ c25559ByZ = (C25559ByZ) AbstractC165617oR.A0K(c41681s6);
        List list = this.A08;
        C1GB c1gb = this.A01;
        C1GB c1gb2 = this.A02;
        C89744Gn c89744Gn = this.A05;
        InterfaceC44603KzN interfaceC44603KzN = this.A07;
        int i = this.A00;
        int i2 = c25559ByZ.A00;
        InterfaceC118555i8 interfaceC118555i8 = c25559ByZ.A01;
        C52082Sn c52082SnA05 = A05(c41681s6);
        C2Sd c2SdA05 = C2SV.A05(new C44101wk(c41681s6));
        C25622Bza c25622Bza = new C25622Bza();
        c25622Bza.A02 = c41681s6.A0D(C25500Bxc.class, "ViewPagerComponent", 239257522);
        c25622Bza.A04 = list;
        c25622Bza.A00 = i;
        c25622Bza.A03 = c89744Gn;
        C1GB c1gb3 = c41681s6.A02;
        c25622Bza.A01 = c1gb3 == null ? null : ((C25500Bxc) c1gb3).A03;
        c2SdA05.A2W(c25622Bza);
        c2SdA05.A2a(true);
        c2SdA05.A0K();
        C2SV c2sv = c2SdA05.A01;
        c2sv.A0O = interfaceC118555i8;
        c2SdA05.A2Y(interfaceC44603KzN);
        c2SdA05.A2X(c52082SnA05);
        c2SdA05.A1J(i2);
        c2sv.A0d = false;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2S(EnumC49622Gn.FLEX_START);
        c26uA01.A2P(c1gb2);
        c26uA01.A2P(c2SdA05.A2N());
        return AbstractC165607oQ.A0X(c26uA01, c1gb);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25559ByZ();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == -892020616) {
            C41681s6 c41681s6 = c52052Sj.A00;
            C4BA c4ba = c52052Sj.A01;
            A05(c41681s6).A05(((C27076CoT) obj).A00, ((C25500Bxc) c4ba).A09);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A06;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25559ByZ c25559ByZ = (C25559ByZ) abstractC64162vT;
        Context context = c41681s6.A0C;
        KAK kak = new KAK();
        kak.A00 = -1;
        kak.A01 = ViewConfiguration.get(context).getScaledTouchSlop();
        int iA01 = AbstractC1732086v.A01(context);
        c25559ByZ.A01 = kak;
        c25559ByZ.A00 = iA01;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Boolean.valueOf(this.A09), this.A08, this.A01, this.A02, this.A07, this.A05, AbstractC93734aB.A10(), AbstractC22354AkF.A0r()};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25500Bxc c25500Bxc = (C25500Bxc) super.makeShallowCopy();
        c25500Bxc.A01 = AbstractC22356AkH.A0L(c25500Bxc.A01);
        C1GB c1gb = c25500Bxc.A02;
        c25500Bxc.A02 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c25500Bxc;
    }
}
