package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.7sJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167337sJ implements InterfaceC44631Kzp {
    public FbUserSession A00;

    @NeverInline
    public C167337sJ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) throws NoSuchMethodException, SecurityException {
        List list;
        C186318pn c186318pn;
        C24750yX.A0G(interfaceC21908AcS, 0);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C169437vw c169437vw = (C169437vw) c131016Ek.A01.A01.A00(C169437vw.A01);
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        if (!(interfaceC164647mX instanceof C113955Wf)) {
            return false;
        }
        C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
        if (c113955Wf.B09(C130106Aj.A00) == null) {
            return false;
        }
        Integer num = c113955Wf.A09;
        if (num != null && num.intValue() == 17) {
            return false;
        }
        FbUserSession fbUserSession = this.A00;
        if (c169437vw == null) {
            C186288pk c186288pk = (C186288pk) ((AbstractC187088rA) interfaceC164647mX).B09(C69U.A00);
            InterfaceC21909AcT interfaceC21909AcT = null;
            if (c186288pk != null && (list = (List) c186288pk.A00) != null && (c186318pn = (C186318pn) AbstractC12100Xa.A0a(list, 0)) != null) {
                interfaceC21909AcT = (InterfaceC21909AcT) c186318pn.A01;
            }
            C9DC c9dcA00 = AbstractC210189zT.A00(interfaceC21909AcT);
            if (c9dcA00 == null) {
                return false;
            }
            C40977Ja7 c40977Ja7A09 = new C6SF().A09(c9dcA00);
            if (!C18N.A1X(C1CO.A0B(fbUserSession, 0), 36325351627708721L)) {
                return false;
            }
            if (C41960JsV.A00.A02(c40977Ja7A09, C18N.A08(C1CO.A0B(fbUserSession, 0), 36606826604470267L)) != null) {
                return false;
            }
        } else if (!C18O.A1Y(c169437vw.A00, false)) {
            return false;
        }
        return true;
    }
}
