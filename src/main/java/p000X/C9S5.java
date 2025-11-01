package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9S5 */
/* loaded from: classes5.dex */
public final class C9S5 extends C94B {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.C94B
    public C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c181488gO);
        int iA0A = AbstractC165627oS.A0A(interfaceC22305AjS, c41681s6, 2);
        UserKey userKey = (UserKey) C273418w.A0D(this.A01);
        C209199wy c209199wy = new C209199wy();
        c209199wy.A00 = userKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList immutableListAZo = interfaceC22305AjS.AZo();
        C24750yX.A0C(immutableListAZo);
        c209199wy.A00(immutableListAZo);
        C208089uI c208089uI = new C208089uI(c209199wy);
        C196829Pb c196829Pb = new C196829Pb();
        C195179Iq c195179Iq = new C195179Iq(c196829Pb, c41681s6, 0, 0);
        c195179Iq.A03 = new String[]{"colorScheme", "fbUserSession", "properties", "storyAttachment", "threadKey"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c195179Iq.A02 = bitSetA1D;
        c195179Iq.A01 = c196829Pb;
        c195179Iq.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c196829Pb.A00 = fbUserSession;
        bitSetA1D.set(zA0Q ? 1 : 0);
        MigColorScheme migColorSchemeA0m = interfaceC187048r6 != null ? AbstractC93734aB.A0m(interfaceC187048r6) : AbstractC165627oS.A0o(this.A02);
        C196829Pb c196829Pb2 = c195179Iq.A01;
        c196829Pb2.A04 = migColorSchemeA0m;
        BitSet bitSet = c195179Iq.A02;
        bitSet.set(0);
        c196829Pb2.A01 = interfaceC22305AjS;
        bitSet.set(iA0A);
        c196829Pb2.A03 = c208089uI;
        bitSet.set(2);
        c196829Pb2.A02 = c181488gO.A03.A0V;
        bitSet.set(4);
        AbstractC88894Cm.A05(bitSet, c195179Iq.A03, 5);
        c195179Iq.A0D();
        C196829Pb c196829Pb3 = c195179Iq.A01;
        C24750yX.A0C(c196829Pb3);
        return c196829Pb3;
    }
}
