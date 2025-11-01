package p000X;

import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.BitSet;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IUV extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public SparseArray A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C36800HdU A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44109KrF A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Map A05;

    public IUV() {
        super("FbBloksBaseComponent");
    }

    public static IG7 A05(C41681s6 c41681s6) {
        IUV iuv = new IUV();
        IG7 ig7 = new IG7(iuv, c41681s6, 0, 0);
        ig7.A03 = new String[]{"fbUserSession", Property.SYMBOL_Z_ORDER_SOURCE};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        ig7.A02 = bitSetA1D;
        ig7.A00 = iuv;
        ig7.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ig7;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        c41681s6.A0I();
        C24750yX.A0G(null, 8);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38717IWg();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        FbUserSession fbUserSession = this.A01;
        String str = this.A04;
        AbstractC22361AkM.A0y(0, c41681s6, fbUserSession, str);
        AbstractC272018e.A05(115286);
        C104284ub c104284ub = (C104284ub) AbstractC272018e.A05(49419);
        C28231Dh.A01(C41681s6.A00(c41681s6), 147604);
        c104284ub.A00 = str;
        c104284ub.A03(c41681s6.A0H());
        throw AnonymousClass001.A0q("Forget to import FbBloksHostProvider or another implementation of FbBloksHostFactory into your app?");
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        C36800HdU c36800HdU = this.A02;
        Boolean boolA0K = AnonymousClass001.A0K();
        InterfaceC44109KrF interfaceC44109KrF = this.A03;
        Map map = this.A05;
        FbUserSession fbUserSession = this.A01;
        SparseArray sparseArray = this.A00;
        Boolean boolA0g = C18N.A0g();
        return new Object[]{null, c36800HdU, null, null, null, boolA0K, null, interfaceC44109KrF, map, fbUserSession, null, null, null, sparseArray, boolA0g, this.A04, boolA0g};
    }
}
