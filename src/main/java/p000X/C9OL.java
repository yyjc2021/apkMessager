package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9OL, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9OL extends C1H4 {
    public final FbUserSession A00;
    public final C89744Gn A01;
    public final MigColorScheme A02;
    public final InterfaceC164647mX A03;
    public final InterfaceC22290AjA A04;
    public final InterfaceC22192AhL A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C08Q A08;

    public C9OL(FbUserSession fbUserSession, MigColorScheme migColorScheme, InterfaceC164647mX interfaceC164647mX, InterfaceC22290AjA interfaceC22290AjA, InterfaceC22192AhL interfaceC22192AhL, C08Q c08q, boolean z) {
        this.A02 = migColorScheme;
        this.A04 = interfaceC22290AjA;
        this.A03 = interfaceC164647mX;
        this.A00 = fbUserSession;
        this.A08 = c08q;
        this.A05 = interfaceC22192AhL;
        Integer num = C0RG.A0C;
        this.A07 = AnonymousClass016.A00(num, new C22430AlU(28, this, z));
        this.A06 = AnonymousClass016.A00(num, new C187728sQ(this, 11));
        this.A01 = AbstractC165607oQ.A0b(C187118rD.A00(this, 24));
    }

    @NeverInline
    public static final void A05(C9OL c9ol) {
        C08Q c08q;
        if (!C18P.A1Z(c9ol.A06) || (c08q = c9ol.A08) == null) {
            return;
        }
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) c9ol.A03;
        c08q.invoke(abstractC187088rA.A08, abstractC187088rA.A0A, C18N.A0g(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0153  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6;
        Context context;
        InterfaceC22290AjA interfaceC22290AjA;
        int iCsG;
        C29V c29v;
        int i;
        C24750yX.A0G(c479229a, 0);
        InterfaceC164647mX interfaceC164647mX = this.A03;
        C2JI.A00(c479229a, new C187728sQ(this, 12), new Object[]{interfaceC164647mX});
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, AbstractC165627oS.A0H());
        Integer num = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num, 1.0f, 1);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        EnumC45451zD enumC45451zD = EnumC45451zD.A07;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC165637oT.A0J(C61682qx.A00(C61682qx.A00(null, C0RG.A1G, 0, C18O.A05(enumC45451zD)), C0RG.A02, 0, C18O.A05(EnumC45451zD.A05)), 32.0d, 0), C0RG.A0u, 2, true);
        C0K4 c0k4 = this.A07;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61692qy.A01(c29xA0R, num, C18P.A1Z(c0k4) ? "android.widget.Button" : "android.view.View", 0), C0RG.A00, C187118rD.A00(this, 23));
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        boolean zA1Z = C18P.A1Z(c0k4);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        if (zA1Z) {
            boolean z = ((AbstractC187088rA) interfaceC164647mX).A0F;
            interfaceC22290AjA = this.A04;
            c41681s6 = c2h4A0V2.A00;
            context = c41681s6.A0C;
            if (z) {
                C24750yX.A0C(context);
                iCsG = interfaceC22290AjA.BIY(context, interfaceC164647mX);
            } else {
                C24750yX.A0C(context);
                iCsG = interfaceC22290AjA.BHJ(context);
            }
        } else {
            MigColorScheme migColorScheme = this.A02;
            c41681s6 = c2h4A0V2.A00;
            context = c41681s6.A0C;
            C24750yX.A0C(context);
            interfaceC22290AjA = this.A04;
            iCsG = migColorScheme.CsG(C0BV.A01(interfaceC22290AjA.AzL(context, interfaceC164647mX)) ? C29V.A0A : C29V.A0B);
        }
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A0G();
        c49312FhA05.A0p(zA1Z ? 24.0f : 32.0f);
        c49312FhA05.A0a(zA1Z ? 24.0f : 32.0f);
        c49312FhA05.A0y(zA1Z ? 2.0f : 0.0f);
        c49312FhA05.A2S(c45761zkA0O.A0A(zA1Z ? EnumC34131dQ.A5m : EnumC34131dQ.A7q, iCsG));
        C89744Gn c89744Gn = this.A01;
        c49312FhA05.A1l(c89744Gn);
        AbstractC165607oQ.A1Q(c2h4A0V2, c49312FhA05);
        MigColorScheme migColorScheme2 = this.A02;
        boolean zA1Z2 = C18P.A1Z(c0k4);
        if (zA1Z2) {
            c29v = !((AbstractC187088rA) interfaceC164647mX).A0F ? C29V.A09 : C29V.A0A;
        } else {
            C24750yX.A0C(context);
            if (!C0BV.A01(interfaceC22290AjA.AzL(context, interfaceC164647mX))) {
                c29v = C29V.A0B;
            }
        }
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme2, 0);
        c2heA0n.A2o(zA1Z2 ? C29T.A0D : C29T.A0C);
        c2heA0n.A2n(c29v);
        if (interfaceC164647mX instanceof C5WZ) {
            if (zA1Z2) {
                i = 2132035302;
            } else {
                boolean z2 = ((AbstractC187088rA) interfaceC164647mX).A0F;
                i = 2132035301;
                if (!z2) {
                    i = 2132035303;
                }
            }
        } else if (!(interfaceC164647mX instanceof C113945We)) {
            i = 2132035305;
        } else if (zA1Z2) {
            i = 2132035308;
        } else {
            boolean z3 = ((AbstractC187088rA) interfaceC164647mX).A0F;
            i = 2132035307;
            if (!z3) {
                i = 2132035309;
            }
        }
        A05(this);
        AbstractC165607oQ.A1S(c2heA0n, c2h4A0V2, i);
        C18O.A13(c2heA0n, enumC45451zD, AnonymousClass277.START);
        c2heA0n.A0G();
        c2heA0n.A1l(c89744Gn);
        AbstractC165627oS.A1H(c2heA0n.A2N(), c41681s63, c2h4A0V2, c2h4A0V, c29xA0Y);
        return C2H5.A06(c41681s62, c2h4A0V, c29xA002);
    }
}
