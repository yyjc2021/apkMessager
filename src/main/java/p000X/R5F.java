package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class R5F implements E7E {
    public FbUserSession A00;
    public C273418w A01;

    @Override // p000X.E7E
    public void CeL(EnumC135576Xf enumC135576Xf, Op1 op1, C51268Op2 c51268Op2, P11 p11, String str, boolean z) {
        InterfaceC55946Rsz interfaceC55946Rsz = op1.A02;
        if (z && AbstractC93724aA.A00(418).equals(str)) {
            EnumC39845Ivq enumC39845Ivq = EnumC39845Ivq.A08;
            if (interfaceC55946Rsz == null || enumC39845Ivq != interfaceC55946Rsz.DEY()) {
                return;
            }
            FbUserSession fbUserSession = this.A00;
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(379));
            if (c62112rgA0A.isSampled()) {
                C184568mC c184568mC = (C184568mC) interfaceC55946Rsz;
                List list = op1.A07;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC11850Vz.A05(((C1518478p) it.next()).A01.A04, arrayListA0t);
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    AbstractC11850Vz.A05(((C1518478p) it2.next()).A01.A03, arrayListA0t2);
                }
                long jA00 = AbstractC51269Op3.A00(AbstractC12100Xa.A0e(arrayListA0t2, arrayListA0t));
                C273418w.A0G(this.A01);
                if (jA00 >= ((MobileConfigUnsafeContext) C1CO.A0B(fbUserSession, 0)).AxJ(36604863802580378L, 250L)) {
                    c62112rgA0A.A6X("thread_id", Long.valueOf(c184568mC.A02));
                    c62112rgA0A.A7f("message_id", c184568mC.A03);
                    c62112rgA0A.A5q(EnumC51278OpC.A01, "event");
                    c62112rgA0A.Beo();
                }
            }
        }
    }
}
