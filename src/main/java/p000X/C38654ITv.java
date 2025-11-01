package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.ITv */
/* loaded from: classes8.dex */
public final class C38654ITv extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C36798HdS A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44109KrF A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Map A03;

    public C38654ITv() {
        super("FbBloksRootComponent");
    }

    public static C38381IJe A05(C41681s6 c41681s6) {
        C38654ITv c38654ITv = new C38654ITv();
        C38381IJe c38381IJe = new C38381IJe(c38654ITv, c41681s6, 0, 0);
        c38381IJe.A03 = new String[]{"bloksFragment", Property.SYMBOL_Z_ORDER_SOURCE};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c38381IJe.A02 = bitSetA1D;
        c38381IJe.A00 = c38654ITv;
        c38381IJe.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38381IJe;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C36799HdT c36799HdTA0w;
        C36800HdU c36800HdUA0w;
        C36798HdS c36798HdS = this.A00;
        String str = this.A02;
        Map mapA0E = this.A03;
        InterfaceC44109KrF interfaceC44109KrF = this.A01;
        C24750yX.A0G(c41681s6, 0);
        if (c36798HdS == null || c36798HdS.A0w() == null || (c36799HdTA0w = c36798HdS.A0w()) == null || (c36800HdUA0w = c36799HdTA0w.A0w()) == null) {
            return C26D.A01(c41681s6, null, 0).A00;
        }
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(c36798HdS, C37962I2g.class, -822903238, -1153052239);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
        Iterator<E> it = immutableListA0x.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(AbstractC165607oQ.A0H(AbstractC93734aB.A0V(it), I8L.class, 747573145, 791027214));
        }
        Map mapA04 = AbstractC36921HfV.A04(arrayListA1R, C43809Klh.A00, C43810Kli.A00);
        if (mapA0E == null) {
            mapA0E = C05A.A0E();
        }
        HashMap map = new HashMap(mapA0E);
        map.putAll(mapA04);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        IG7 ig7A05 = IUV.A05(c41681s6);
        IUV iuv = ig7A05.A00;
        iuv.A01 = fbUserSessionA09;
        BitSet bitSet = ig7A05.A02;
        bitSet.set(0);
        iuv.A02 = c36800HdUA0w;
        iuv.A05 = map;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        iuv.A04 = str;
        bitSet.set(1);
        iuv.A00 = null;
        iuv.A03 = interfaceC44109KrF;
        AbstractC88894Cm.A00(bitSet, ig7A05.A03);
        ig7A05.A0D();
        IUV iuv2 = ig7A05.A00;
        C24750yX.A0C(iuv2);
        return iuv2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        C36798HdS c36798HdS = this.A00;
        InterfaceC44109KrF interfaceC44109KrF = this.A01;
        Map map = this.A03;
        Boolean boolA0g = C18N.A0g();
        return new Object[]{null, c36798HdS, null, interfaceC44109KrF, map, null, null, boolA0g, this.A02, boolA0g};
    }
}
