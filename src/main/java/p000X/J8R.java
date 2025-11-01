package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class J8R {
    public C1Ae A00;
    public C273418w A01;
    public InterfaceC12750aj A02;

    public final InterfaceC163777l0 A00(ImmutableList immutableList) {
        if (immutableList.isEmpty() || ((InterfaceC22305AjS) immutableList.get(0)).BGY() == null) {
            return null;
        }
        InterfaceC12750aj interfaceC12750aj = this.A02;
        InterfaceC163777l0 interfaceC163777l0A00 = ((C140846iN) interfaceC12750aj.get()).A00((InterfaceC22305AjS) immutableList.get(0));
        if (!(interfaceC163777l0A00 instanceof InterfaceC163787l1)) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            InterfaceC22305AjS interfaceC22305AjS = (InterfaceC22305AjS) c4ggA0e.next();
            C24750yX.A0C(interfaceC22305AjS.BGY());
            if (interfaceC163777l0A00 != ((C140846iN) interfaceC12750aj.get()).A00(interfaceC22305AjS)) {
                throw AnonymousClass001.A0P("Check failed.");
            }
        }
        return interfaceC163777l0A00;
    }

    public final void A01(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, String str, int i) {
        AbstractC93754aD.A1L(fbUserSession, interfaceC22305AjS);
        C35291fi c35291fiA08 = ECH.A08(((JO1) C273418w.A0D(this.A01)).A00);
        if (C37647HuM.A00 == null) {
            synchronized (C37647HuM.class) {
                if (C37647HuM.A00 == null) {
                    C37647HuM.A00 = new C37647HuM(c35291fiA08);
                }
            }
        }
        AbstractC62122ri abstractC62122riA3q = C37647HuM.A00.A00.A3q(C18M.A00(1707));
        if (abstractC62122riA3q.A0C()) {
            I8V i8vBHs = interfaceC22305AjS.BHs();
            String strA0m = i8vBHs != null ? i8vBHs.A0m() : null;
            abstractC62122riA3q.A09("pigeon_reserved_keyword_module", "messenger_hscroll");
            abstractC62122riA3q.A09("xma_id", str);
            abstractC62122riA3q.A07("page_position", i);
            abstractC62122riA3q.A09("attachment_target_id", strA0m);
            abstractC62122riA3q.A03();
        }
    }
}
