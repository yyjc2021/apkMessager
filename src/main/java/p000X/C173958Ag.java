package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Ag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C173958Ag implements InterfaceC22052Aeo {
    public final InterfaceC22134AgK A00;
    public final C61Y A01;
    public final FbUserSession A02;
    public final ThreadKey A03;

    @NeverInline
    public C173958Ag(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC22134AgK interfaceC22134AgK, C61Y c61y) {
        C18P.A1I(interfaceC22134AgK, c61y);
        this.A00 = interfaceC22134AgK;
        this.A01 = c61y;
        this.A03 = threadKey;
        this.A02 = fbUserSession;
    }

    @Override // p000X.InterfaceC22052Aeo
    public void Bv4(InterfaceC164647mX interfaceC164647mX, List list) {
        C18P.A1I(interfaceC164647mX, list);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = AbstractC165607oQ.A0w((InterfaceC21908AcS) it.next()).A08;
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                String str2 = abstractC187088rA.A08;
                if (C24750yX.areEqual(str, str2)) {
                    this.A01.A00(new C6CW(C0RG.A00, str2, abstractC187088rA.A0A, false));
                    return;
                }
            }
        }
        C2S9 c2s9 = (C2S9) AbstractC29061Hl.A06(this.A02, 65705);
        ThreadKey threadKey = this.A03;
        long jA0x = threadKey.A0x();
        String str3 = ((AbstractC187088rA) interfaceC164647mX).A08;
        Integer numValueOf = Integer.valueOf(ThreadKey.A00(threadKey.A06));
        C21268AEx c21268AEx = new C21268AEx();
        c21268AEx.A00 = interfaceC164647mX;
        c21268AEx.A01 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2s9.A02(c21268AEx, numValueOf, str3, jA0x);
    }
}
