package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.EnumMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.9PE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PE extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6BA A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22178Ah7 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22032AeU A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22033AeV A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22133AgJ A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC164647mX A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21908AcS A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumMap A07;

    public C9PE() {
        super("ActionDrawerMenuComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            C209489xe c209489xe = (C209489xe) c89744Gn.A03[0];
            C9PE c9pe = (C9PE) c4aq;
            InterfaceC22032AeU interfaceC22032AeU = c9pe.A02;
            InterfaceC21908AcS interfaceC21908AcS = c9pe.A06;
            C6BA c6ba = c9pe.A00;
            C24750yX.A0G(c41681s6, 0);
            C18Q.A0J(1, interfaceC22032AeU, interfaceC21908AcS, c6ba, c209489xe);
            interfaceC22032AeU.onDismiss();
            c209489xe.A05.CEn(c41681s6, c6ba, c209489xe, interfaceC21908AcS);
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1803022739) {
            C1GF c1gf2 = c89744Gn.A00;
            C4AQ c4aq2 = c1gf2.A01;
            C41681s6 c41681s62 = c1gf2.A00;
            C209489xe c209489xe2 = (C209489xe) c89744Gn.A03[0];
            C9PE c9pe2 = (C9PE) c4aq2;
            InterfaceC21908AcS interfaceC21908AcS2 = c9pe2.A06;
            C6BA c6ba2 = c9pe2.A00;
            C24750yX.A0G(c41681s62, 0);
            C18Q.A0W(interfaceC21908AcS2, c6ba2, c209489xe2);
            c209489xe2.A05.CEq(AbstractC93764aE.A09(c41681s62), interfaceC21908AcS2);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Drawable drawable;
        InterfaceC22178Ah7 interfaceC22178Ah7 = this.A01;
        InterfaceC164647mX interfaceC164647mX = this.A05;
        InterfaceC22133AgJ interfaceC22133AgJ = this.A04;
        String strA0O = c41681s6.A0O();
        InterfaceC21908AcS interfaceC21908AcS = this.A06;
        InterfaceC22033AeV interfaceC22033AeV = this.A03;
        EnumMap enumMap = this.A07;
        C201519hK c201519hK = new C201519hK();
        c201519hK.A02 = strA0O;
        c201519hK.A01 = interfaceC21908AcS;
        c201519hK.A00 = interfaceC22033AeV;
        c201519hK.A03 = enumMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C201379gy c201379gyAL3 = (C201379gy) c41681s6.A0N(c201519hK, strA0O, 0);
        if (c201379gyAL3 == null) {
            InterfaceC21908AcS interfaceC21908AcS2 = this.A06;
            InterfaceC22033AeV interfaceC22033AeV2 = this.A03;
            EnumMap enumMap2 = this.A07;
            C24750yX.A0G(interfaceC21908AcS2, 0);
            C18P.A1I(interfaceC22033AeV2, enumMap2);
            c201379gyAL3 = interfaceC22033AeV2.AL3(interfaceC21908AcS2, enumMap2);
            c41681s6.A0U(c201519hK, c201379gyAL3, strA0O, 0);
        }
        AbstractC93764aE.A0j(1, interfaceC22178Ah7, interfaceC164647mX, interfaceC22133AgJ);
        Context contextA00 = C41681s6.A00(c41681s6);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0T();
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2S(EnumC49622Gn.SPACE_AROUND);
        anonymousClass273A01.A0T();
        AbstractC1283062i.A01(c26uA01, 2132344832);
        AbstractC1283062i.A00(c26uA01);
        if (interfaceC22133AgJ.BWl(interfaceC164647mX)) {
            c26uA01.A2P(interfaceC22133AgJ.AlU(AbstractC93764aE.A08(contextA00)));
        }
        ImmutableList immutableList = c201379gyAL3.A01;
        C24750yX.A0C(immutableList);
        for (C209489xe c209489xe : AbstractC12100Xa.A0p(immutableList, c201379gyAL3.A00)) {
            int i = c209489xe.A01;
            int i2 = c209489xe.A03;
            Drawable drawable2 = null;
            if (i2 != 0 && (drawable = contextA00.getDrawable(i2)) != null) {
                if (AbstractC204249mj.A00(contextA00)) {
                    drawable = HV4.A00(drawable);
                    C24750yX.A0F(drawable);
                }
                drawable2 = drawable;
            }
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2T(drawable2);
            c2ggA05.A1P(c209489xe.A02);
            if (!c209489xe.A09) {
                c2ggA05.A2P(i != 0 ? contextA00.getColor(i) : interfaceC22178Ah7.Aj5(contextA00));
            }
            C2IM c2imA05 = C2IK.A05(c41681s6, 0);
            String str = c209489xe.A08;
            if (str.length() == 0) {
                c2imA05.A2r(c209489xe.A04);
            } else {
                c2imA05.A34(str);
            }
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            c26uA012.A14(c209489xe.A00);
            c26uA012.A1A(C01882._name_removed__res_0x7f19001c);
            c26uA012.A0K();
            c26uA012.A2U();
            c26uA012.A2V();
            AbstractC165607oQ.A1M(c26uA012);
            c2ggA05.A0D();
            c26uA012.A2P(c2ggA05.A00);
            c2imA05.A2l(1);
            c2imA05.A2o(interfaceC22178Ah7.AXB(contextA00));
            c2imA05.A2t(C01882._name_removed__res_0x7f19001d);
            c2imA05.A2v(C43911wQ.A01(contextA00, C0RG.A01));
            c26uA012.A2P(c2imA05.A2N());
            c26uA012.A1a(c41681s6.A0F(C9PE.class, "ActionDrawerMenuComponent", new Object[]{c209489xe}));
            c26uA012.A1l(c41681s6.A0G(C9PE.class, "ActionDrawerMenuComponent", new Object[]{c209489xe}, 1803022739));
            c26uA012.A2A("action_drawer_menu_item");
            anonymousClass273A01.A2P(c26uA012.A00);
        }
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, this.A01, this.A02, this.A03, this.A05, this.A04, this.A06, this.A00};
    }
}
