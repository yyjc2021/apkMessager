package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.7ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158837ce implements InterfaceC163657ko {
    public AnonymousClass289 A00;
    public C6D5 A01;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163657ko
    public /* bridge */ /* synthetic */ InterfaceC161477hB A4o(FbUserSession fbUserSession, InterfaceC21890AcA interfaceC21890AcA, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities) {
        Object next;
        C18Q.A0J(0, fbUserSession, interfaceC162797jO, capabilities, interfaceC21890AcA);
        if (capabilities.A00(223)) {
            C6D5 c6d5 = this.A01;
            C02M.A05("ParticipantAdapterUtil.getIndexOfFirstCommunityAdmin", -1549612186);
            try {
                C112345Ob c112345Ob = (C112345Ob) interfaceC21890AcA;
                Iterator it = AbstractC066207a.A09(0, C18N.A04(c112345Ob)).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (C5SX.A01(c112345Ob.mResultSet.getLong(AnonymousClass001.A01(next), 23)) == EnumC182658ij.A02) {
                        break;
                    }
                }
                Integer num = (Integer) next;
                C02M.A00(1993067591);
                if (num != null) {
                    String strA0A = c6d5.A0A(interfaceC21890AcA, num.intValue(), ((ECS) interfaceC162797jO).mResultSet.getInteger(0, 1));
                    AnonymousClass289 anonymousClass289 = C7JP.A01;
                    C24750yX.A0G(strA0A, 1);
                    C7JP c7jp = new C7JP();
                    c7jp.A00 = strA0A;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c7jp;
                }
            } catch (Throwable th) {
                C02M.A00(673891236);
                throw th;
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC163657ko
    public AnonymousClass289 Auy() {
        return this.A00;
    }
}
