package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9S2 */
/* loaded from: classes5.dex */
public final class C9S2 extends C94B {
    public C1Ae A00;
    public C140916iU A01;

    @Override // p000X.C94B
    public C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        ImmutableList immutableListA0c;
        C121885oW c121885oW;
        int iA04 = AbstractC93754aD.A04(fbUserSession, interfaceC22305AjS, 0);
        C24750yX.A0G(c41681s6, 3);
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(c41681s6.A0C, 66203);
        C9P5 c9p5 = new C9P5();
        C9Ig c9Ig = new C9Ig(c9p5, c41681s6, 0, 0);
        c9Ig.A03 = new String[]{"attachment", "callback", "colorScheme", "fbUserSession", "maxEntriesToDisplay"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c9Ig.A02 = bitSetA1D;
        c9Ig.A01 = c9p5;
        c9Ig.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9p5.A01 = fbUserSession;
        bitSetA1D.set(3);
        I8V i8vBHs = interfaceC22305AjS.BHs();
        C200189dV c200189dV = null;
        if (i8vBHs != null && (immutableListA0c = i8vBHs.A0c(452557152, C58462jc.class, 1018294889)) != null && !immutableListA0c.isEmpty() && (c121885oW = (C121885oW) i8vBHs.A0L(-436633838, C121885oW.class, 423528630)) != null) {
            String strA0t = i8vBHs.A0t(-573449501);
            CallToAction callToActionA00 = AbstractC121895oX.A00(c121885oW);
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C4GG c4ggA0e = C18N.A0e(immutableListA0c);
            while (c4ggA0e.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                String strA0l = ht4A0V.A0l();
                String strA0t2 = ht4A0V.A0t(178029017);
                int intValue = ht4A0V.getIntValue(3492908);
                String strA0t3 = ht4A0V.A0t(109264530);
                boolean booleanValue = ht4A0V.getBooleanValue(-441923862);
                ht4A0V.A0t(-147132913);
                C200489ed c200489ed = new C200489ed();
                c200489ed.A01 = strA0l;
                c200489ed.A00 = intValue;
                c200489ed.A03 = strA0t3;
                c200489ed.A02 = strA0t2;
                c200489ed.A04 = booleanValue;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) c200489ed);
            }
            ImmutableList immutableListA01 = C1C4.A01(builderA0x);
            c200189dV = new C200189dV();
            c200189dV.A02 = strA0t;
            c200189dV.A01 = immutableListA01;
            c200189dV.A00 = callToActionA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        C9P5 c9p52 = c9Ig.A01;
        c9p52.A02 = c200189dV;
        BitSet bitSet = c9Ig.A02;
        bitSet.set(0);
        c9p52.A03 = interfaceC187018r0;
        bitSet.set(1);
        c9p52.A00 = 3;
        bitSet.set(4);
        c9p52.A04 = migColorSchemeA0Z;
        bitSet.set(iA04);
        AbstractC88894Cm.A05(bitSet, c9Ig.A03, 5);
        c9Ig.A0D();
        C9P5 c9p53 = c9Ig.A01;
        C24750yX.A0C(c9p53);
        return c9p53;
    }
}
