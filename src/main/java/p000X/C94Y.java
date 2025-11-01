package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.94Y */
/* loaded from: classes5.dex */
public abstract class C94Y {
    public static final C26T A00(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO) {
        AbstractC93764aE.A0k(0, fbUserSession, c181488gO, interfaceC187048r6);
        String strA01 = c181488gO.A04.A01("seenCountsV2", " ");
        C26u c26uA0V = AbstractC165607oQ.A0V(c1gb, c41681s6);
        if (AbstractC93744aC.A0r(strA01).length() == 0) {
            strA01 = " ";
        }
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        InterfaceC187048r6.A00(interfaceC187048r6, c2heA05);
        c2heA05.A2q(strA01);
        c2heA05.A2W();
        AbstractC165617oR.A1R(c2heA05, interfaceC187048r6.BOW());
        boolean z = c181488gO.A0a;
        c2heA05.A2l(z ? C29W.A06 : C29W.A05);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
        c2heA05.A1z(anonymousClass277, z ? 0 : 2132344848);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.RIGHT;
        c2heA05.A1z(anonymousClass2772, z ? C01882._name_removed__res_0x7f190014 : 0);
        c2heA05.A1z(AnonymousClass277.TOP, 2132344837);
        c2heA05.A1t(anonymousClass277, 1.0f);
        c2heA05.A21(anonymousClass2772, c181488gO.A0U ? C01882._name_removed__res_0x7f19002c : 0);
        AbstractC165607oQ.A1L(c26uA0V, c2heA05);
        return c26uA0V.A00;
    }
}
