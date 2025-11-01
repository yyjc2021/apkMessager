package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DJ4 implements C0M4 {
    public final /* synthetic */ C23368B5o A00;

    public DJ4(C23368B5o c23368B5o) {
        this.A00 = c23368B5o;
    }

    @Override // p000X.C0M4, p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        C5J c5j;
        String str;
        C23368B5o c23368B5o = this.A00;
        C273418w.A0G(c23368B5o.A08);
        Context contextRequireContext = c23368B5o.requireContext();
        C0X0 childFragmentManager = c23368B5o.getChildFragmentManager();
        InterfaceC875145m interfaceC875145m = c23368B5o.A01;
        if (interfaceC875145m == null) {
            str = "contentViewManager";
        } else {
            FbUserSession fbUserSession = c23368B5o.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                D96 d96A00 = ((C23106AxD) c23368B5o.A0D.getValue()).A03.A00(CLL.A05);
                if (!(d96A00 instanceof C5J) || (c5j = (C5J) d96A00) == null) {
                    throw AnonymousClass001.A0O();
                }
                C27791D4j c27791D4j = c23368B5o.A06;
                if (c27791D4j != null) {
                    C24750yX.A0G(childFragmentManager, 2);
                    C26173CVz c26173CVz = new C26173CVz();
                    c26173CVz.A00 = contextRequireContext;
                    c26173CVz.A01 = childFragmentManager;
                    c26173CVz.A03 = interfaceC875145m;
                    c26173CVz.A02 = fbUserSession;
                    c26173CVz.A08 = c5j;
                    c26173CVz.A09 = c27791D4j;
                    c26173CVz.A04 = AbstractC29061Hl.A02(fbUserSession, 82499);
                    c26173CVz.A07 = (C26406Ccx) AbstractC272018e.A05(82509);
                    C27517CwZ c27517CwZ = new C27517CwZ();
                    c27517CwZ.A00 = contextRequireContext;
                    c27517CwZ.A01 = childFragmentManager;
                    c27517CwZ.A02 = AbstractC165607oQ.A0J();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c26173CVz.A06 = c27517CwZ;
                    c26173CVz.A05 = AbstractC29061Hl.A02(fbUserSession, 82500);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c26173CVz;
                }
                str = "peopleTabPYMKHandler";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
