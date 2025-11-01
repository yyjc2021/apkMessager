package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.model.mustache.MustacheActionMetadata;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9L2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9L2 extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public C181488gO A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass277 anonymousClass277;
        int i;
        C2HE c2heA0c = AbstractC165637oT.A0c(c479229a);
        InterfaceC187048r6.A00(this.A01, c2heA0c);
        C181488gO c181488gO = this.A02;
        MustacheActionMetadata mustacheActionMetadata = c181488gO.A03.A0u;
        c2heA0c.A2q(mustacheActionMetadata != null ? mustacheActionMetadata.A01 : null);
        AbstractC165617oR.A1S(c2heA0c, new ECa(this, 15));
        c2heA0c.A2n(C29V.A07);
        c2heA0c.A2R();
        c2heA0c.A2o(C29T.A05);
        c2heA0c.A2g(1);
        AbstractC165617oR.A1C(c2heA0c, EnumC45451zD.A07);
        if (c181488gO.A0a) {
            c2heA0c.A0H();
            AbstractC165647oU.A19(C29W.A07, c2heA0c);
            anonymousClass277 = AnonymousClass277.END;
            i = C01882._name_removed__res_0x7f190009;
        } else {
            c2heA0c.A0F();
            AbstractC165647oU.A19(C29W.A08, c2heA0c);
            anonymousClass277 = AnonymousClass277.END;
            i = C01882._name_removed__res_0x7f190067;
        }
        c2heA0c.A1z(anonymousClass277, i);
        return c2heA0c.A2N();
    }
}
