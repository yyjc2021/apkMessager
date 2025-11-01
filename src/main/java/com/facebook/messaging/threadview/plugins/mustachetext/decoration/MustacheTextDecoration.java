package com.facebook.messaging.threadview.plugins.mustachetext.decoration;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC165607oQ;
import p000X.C181488gO;
import p000X.C18Q;
import p000X.C1GB;
import p000X.C1H4;
import p000X.C208829w9;
import p000X.C24750yX;
import p000X.C26T;
import p000X.C26u;
import p000X.C272118f;
import p000X.C2A7;
import p000X.C41681s6;
import p000X.InterfaceC187048r6;

/* loaded from: classes5.dex */
public final class MustacheTextDecoration {
    public final FbUserSession A00;
    public final InterfaceC187048r6 A01;
    public final C181488gO A02;

    @NeverInline
    public MustacheTextDecoration(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO) {
        C18Q.A0W(fbUserSession, c181488gO, interfaceC187048r6);
        this.A00 = fbUserSession;
        this.A02 = c181488gO;
        this.A01 = interfaceC187048r6;
    }

    public final C26T A00(C1GB c1gb, C41681s6 c41681s6) {
        C24750yX.A0G(c1gb, 1);
        Context contextA00 = C41681s6.A00(c41681s6);
        C181488gO c181488gO = this.A02;
        final String strA00 = C2A7.A0S(c181488gO.A03) ? ((C208829w9) C272118f.A01(67603)).A00(contextA00, c181488gO.A0K) : c181488gO.A0K;
        if (strA00 == null) {
            return null;
        }
        C26u c26uA0V = AbstractC165607oQ.A0V(c1gb, c41681s6);
        final FbUserSession fbUserSession = this.A00;
        final InterfaceC187048r6 interfaceC187048r6 = this.A01;
        final boolean z = c181488gO.A0a;
        return AbstractC165607oQ.A0X(c26uA0V, new C1H4(fbUserSession, interfaceC187048r6, strA00, z) { // from class: X.94i
            public final FbUserSession A00;
            public final InterfaceC187048r6 A01;
            public final String A02;
            public final boolean A03;

            {
                this.A00 = fbUserSession;
                this.A01 = interfaceC187048r6;
                this.A02 = strA00;
                this.A03 = z;
            }

            @Override // p000X.C1H4
            public C1GB render(C479229a c479229a) {
                AnonymousClass277 anonymousClass277;
                int i;
                C2HE c2heA0c = AbstractC165637oT.A0c(c479229a);
                InterfaceC187048r6.A00(this.A01, c2heA0c);
                c2heA0c.A2q(this.A02);
                c2heA0c.A2V();
                c2heA0c.A2R();
                c2heA0c.A2W();
                c2heA0c.A2g(1);
                AbstractC165617oR.A1C(c2heA0c, EnumC45451zD.A07);
                if (this.A03) {
                    c2heA0c.A0H();
                    c2heA0c.A2l(C29W.A07);
                    c2heA0c.A1z(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f19001c);
                    anonymousClass277 = AnonymousClass277.RIGHT;
                    i = C01882._name_removed__res_0x7f190009;
                } else {
                    c2heA0c.A0F();
                    c2heA0c.A2l(C29W.A08);
                    c2heA0c.A1z(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f190043);
                    anonymousClass277 = AnonymousClass277.RIGHT;
                    i = C01882._name_removed__res_0x7f190067;
                }
                c2heA0c.A1z(anonymousClass277, i);
                return c2heA0c.A2N();
            }
        });
    }
}
