package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AJ2 implements InterfaceC30102E8o {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    @Override // p000X.InterfaceC30102E8o
    public Message A4r(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0I(interfaceC164647mX, threadKey);
        if (interfaceC164647mX instanceof C113935Wc) {
            FbUserSession fbUserSession = this.A00;
            C113935Wc c113935Wc = (C113935Wc) interfaceC164647mX;
            String str = c113935Wc.A03;
            if (!C5x9.A03(str)) {
                return null;
            }
            A6P a6p = (A6P) C273418w.A0D(this.A03);
            String strA00 = c113935Wc.A0A;
            if (strA00 == null) {
                strA00 = C51X.A00(this.A02);
            }
            if (strA00 == null) {
                throw AnonymousClass001.A0P("Attempting to create without offline threading id");
            }
            C7RM c7rm = new C7RM();
            c7rm.A00 = null;
            c7rm.A01 = null;
            c7rm.A02 = str;
            c7rm.A03 = strA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C5QF c5qfA05 = A6P.A05(fbUserSession, threadKey, a6p, strA00, 0L);
            c5qfA05.A1w = c7rm.A02;
            return AbstractC93734aB.A0g(c5qfA05);
        }
        if (!(interfaceC164647mX instanceof C5W2)) {
            return null;
        }
        FbUserSession fbUserSession2 = this.A00;
        C5W2 c5w2 = (C5W2) interfaceC164647mX;
        if (!c5w2.A04) {
            return null;
        }
        A6P a6p2 = (A6P) C273418w.A0D(this.A03);
        String str2 = c5w2.A03;
        String strA002 = c5w2.A0A;
        if (strA002 == null) {
            strA002 = C51X.A00(this.A02);
        }
        String str3 = ((C6DU) C273418w.A0D(this.A01)).A01(c5w2.A00).textSize;
        if (strA002 == null) {
            throw AnonymousClass001.A0P("Attempting to create without offline threading id");
        }
        C7RM c7rm2 = new C7RM();
        c7rm2.A00 = str3;
        c7rm2.A01 = str2;
        c7rm2.A02 = null;
        c7rm2.A03 = strA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return A6P.A07(fbUserSession2, threadKey, a6p2, c7rm2);
    }
}
