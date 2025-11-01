package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.7rj */
/* loaded from: classes5.dex */
public final class C167107rj {
    public final InterfaceC22178Ah7 A00;
    public final InterfaceC22033AeV A01;
    public final InterfaceC22133AgJ A02;
    public final boolean A03;

    public C167107rj(InterfaceC22178Ah7 interfaceC22178Ah7, InterfaceC22033AeV interfaceC22033AeV, InterfaceC22133AgJ interfaceC22133AgJ, boolean z) {
        C24750yX.A0G(interfaceC22178Ah7, 1);
        C24750yX.A0G(interfaceC22033AeV, 2);
        C24750yX.A0G(interfaceC22133AgJ, 4);
        this.A00 = interfaceC22178Ah7;
        this.A01 = interfaceC22033AeV;
        this.A03 = z;
        this.A02 = interfaceC22133AgJ;
    }

    public static final List A00(C41681s6 c41681s6, C6BA c6ba, C167107rj c167107rj, InterfaceC22032AeU interfaceC22032AeU, InterfaceC21908AcS interfaceC21908AcS, EnumMap enumMap) {
        ImmutableList immutableList = c167107rj.A01.AL3(interfaceC21908AcS, enumMap).A01;
        C24750yX.A0C(immutableList);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            C209489xe c209489xe = (C209489xe) it.next();
            int i = c209489xe.A01;
            arrayListA1R.add(new BS0(c209489xe.A06, Integer.valueOf(c209489xe.A04), i != 0 ? Integer.valueOf(i) : null, Integer.valueOf(c209489xe.A03), (String) null, (String) null, new C22534AnD(26, c41681s6, interfaceC22032AeU, interfaceC21908AcS, c6ba, c209489xe), 3));
        }
        return arrayListA1R;
    }

    public C1GB A01(C41681s6 c41681s6, C6BA c6ba, InterfaceC22032AeU interfaceC22032AeU, InterfaceC21908AcS interfaceC21908AcS, EnumMap enumMap) {
        boolean zA0U = C24750yX.A0U(c41681s6, interfaceC21908AcS);
        C24750yX.A0G(c6ba, 2);
        if (this.A03) {
            Context context = c41681s6.A0C;
            FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
            List listA00 = A00(c41681s6, c6ba, this, interfaceC22032AeU, interfaceC21908AcS, enumMap);
            int i = C6EI.A0A(((C131016Ek) interfaceC21908AcS).A00) ? 4 : 3;
            C24750yX.A0G(fbUserSessionA0G, zA0U ? 1 : 0);
            return new C9OH(fbUserSessionA0G, null, (MigColorScheme) new C271918d(context, 66203).get(), null, null, listA00, i);
        }
        C9PE c9pe = new C9PE();
        C9JG c9jg = new C9JG(c9pe, c41681s6, zA0U ? 1 : 0, zA0U ? 1 : 0);
        c9jg.A03 = new String[]{"actionDrawerParams", "colorStrategy", "dismissHandler", "menuFactory", "message", "noticeEligibility", "renderableMessage", "vaultContext"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(8);
        c9jg.A02 = bitSetA1D;
        c9jg.A01 = c9pe;
        c9jg.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9pe.A07 = enumMap;
        bitSetA1D.set(zA0U ? 1 : 0);
        InterfaceC22178Ah7 interfaceC22178Ah7 = this.A00;
        c9jg.A15(interfaceC22178Ah7.AX9(C41681s6.A00(c41681s6)));
        C9PE c9pe2 = c9jg.A01;
        c9pe2.A01 = interfaceC22178Ah7;
        BitSet bitSet = c9jg.A02;
        bitSet.set(1);
        c9pe2.A02 = interfaceC22032AeU;
        bitSet.set(2);
        c9pe2.A03 = this.A01;
        bitSet.set(3);
        c9pe2.A05 = ((C131016Ek) interfaceC21908AcS).A00;
        bitSet.set(4);
        c9pe2.A06 = interfaceC21908AcS;
        bitSet.set(6);
        c9pe2.A04 = this.A02;
        bitSet.set(5);
        c9pe2.A00 = c6ba;
        bitSet.set(7);
        c9jg.A0T();
        AbstractC88894Cm.A05(bitSet, c9jg.A03, 8);
        c9jg.A0D();
        C9PE c9pe3 = c9jg.A01;
        C24750yX.A0C(c9pe3);
        return c9pe3;
    }
}
