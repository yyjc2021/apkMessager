package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.ANd */
/* loaded from: classes5.dex */
public final class C21449ANd implements InterfaceC165467o1 {
    public static final C21449ANd A04 = new C21449ANd();
    public InterfaceC21901AcL A00 = EnumC149266xR.A0t;
    public C206549qu A01 = new C206549qu(new C21390AKq());
    public InterfaceC22050Aem A02 = C165947oy.A01;
    public boolean A03;

    public C21449ANd() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C6ER c6er;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(c6ba, c1gb, interfaceC21908AcS);
        C24750yX.A0G(list, 5);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        if (abstractC187088rA.A0F) {
            return c1gb;
        }
        if (this.A03 && ((c6er = c131016Ek.A01.A02) == C6ER.A02 || c6er == C6ER.A04)) {
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c44101wk);
            anonymousClass273A00.A2P(c1gb);
            anonymousClass273A00.A1t(AnonymousClass277.START, 60.0f);
            return anonymousClass273A00.A00;
        }
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        Iterator it = this.A01.A00.iterator();
        if (!it.hasNext() || it.next() == null) {
            throw C18P.A0d(interfaceC164647mX, "No applicable provider for ", AnonymousClass001.A0k());
        }
        C5W0 c5w0 = abstractC187088rA.A05;
        String str = c5w0.A09;
        C24750yX.A0C(str);
        String str2 = c5w0.A07;
        C24750yX.A0C(str2);
        BT1 bt1 = new BT1(str, str2, 23);
        int iCsF = this.A02.CsF(C18N.A0F(context), fbUserSessionA0G, interfaceC164647mX, null, list, i);
        C9LA c9la = new C9LA();
        c9la.A02 = c1gb;
        c9la.A01 = bt1;
        c9la.A03 = interfaceC164647mX;
        c9la.A00 = iCsF;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9la;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
