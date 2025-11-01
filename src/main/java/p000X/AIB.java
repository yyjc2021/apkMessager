package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.privacy.zone.policy.ZonePolicy;
import java.util.List;

/* loaded from: classes5.dex */
public final class AIB implements InterfaceC22127AgD {
    public FbUserSession A00;
    public C4H5 A01;
    public C32853FdQ A02;

    public static final boolean A00(C113955Wf c113955Wf) {
        InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
        if (!(interfaceC1519178w instanceof C130906Du)) {
            return false;
        }
        List listA1H = AbstractC16250gj.A1H("xma_external_link", "xma_web_url", "xma_open_native");
        C24750yX.A0K(interfaceC1519178w, AbstractC93724aA.A00(3));
        return listA1H.contains(((C130906Du) interfaceC1519178w).A06);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    @Override // p000X.InterfaceC22127AgD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        C6Ed c6Ed;
        CharSequence charSequence;
        String strA00;
        AbstractC93764aE.A13(c41681s6, c6ba, interfaceC21908AcS);
        C4H5 c4h5 = this.A01;
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        AbstractC165607oQ.A1U(C9ZB.A0O, c4h5, interfaceC164647mX);
        Integer num = null;
        boolean z = false;
        if (!(interfaceC164647mX instanceof C5W2)) {
            if (interfaceC164647mX instanceof C113955Wf) {
                C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
                if (c113955Wf.A0C.length() <= 0 && (((strA00 = C83s.A00(c113955Wf)) == null || strA00.length() == 0) && !A00(c113955Wf))) {
                    C186288pk c186288pkA0U = AbstractC165607oQ.A0U(interfaceC164647mX, C1298569k.A00);
                    if (c186288pkA0U == null || (charSequence = (CharSequence) c186288pkA0U.A00) == null || charSequence.length() == 0) {
                        C18960nH.A0P("CopyMessageActionDrawerListener", "Tried to copy a message that wasn't a TextMessage or CopyableXMAMessage: {%s}", interfaceC164647mX.getClass());
                        return;
                    }
                }
            }
        }
        C131006Ej c131006Ej = c131016Ek.A01;
        C130986Ec c130986Ec = (C130986Ec) c131006Ej.A01.A00(C130986Ec.A01);
        C186428py c186428py = (C186428py) interfaceC164647mX.B09(AnonymousClass692.A00);
        if (c131006Ej.A06) {
            if (c130986Ec != null && (c6Ed = c130986Ec.A00) != null) {
                num = c6Ed.A00;
            }
            if (num == C0RG.A0C) {
                z = true;
            }
        }
        Context contextA00 = C41681s6.A00(c41681s6);
        AbstractC130916Dv.A00(new C21282AFl(C27791Ba.A00(contextA00, 132499), c186428py, c6ba, this, interfaceC164647mX, z), ZonePolicy.A0F);
        AbstractC165617oR.A1T((C133746Pz) C28231Dh.A01(contextA00, 49494), 2132020960);
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
