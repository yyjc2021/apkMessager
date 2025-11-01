package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.61r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1281361r {
    public static C1281561t A00(ThreadKey threadKey, C1279360w c1279360w, InterfaceC164377m3 interfaceC164377m3, InterfaceC163977lN interfaceC163977lN) {
        return C1281561t.A01(c1279360w, A02(interfaceC164377m3.AXh(threadKey), interfaceC164377m3.AfB(threadKey), interfaceC163977lN));
    }

    public static final C1281461s A01(AnonymousClass798 anonymousClass798) {
        return A02(anonymousClass798.A00(), anonymousClass798 instanceof C145496qn ? new AnonymousClass746(C17700kr.A00) : C112305Nx.A00, anonymousClass798.A01());
    }

    public static final C1281461s A02(HOV hov, InterfaceC163097jt interfaceC163097jt, InterfaceC163977lN interfaceC163977lN) {
        C24750yX.A0G(interfaceC163977lN, 0);
        C24750yX.A0G(hov, 1);
        return new C1281461s(new C112315Ny(hov, interfaceC163097jt, interfaceC163977lN, AbstractC29461Jl.A01()));
    }

    public final C1281461s A03(ThreadKey threadKey, InterfaceC164377m3 interfaceC164377m3) {
        C24750yX.A0G(interfaceC164377m3, 0);
        return A02(interfaceC164377m3.AXh(threadKey), interfaceC164377m3.AfB(threadKey), interfaceC164377m3.Aid(threadKey));
    }
}
