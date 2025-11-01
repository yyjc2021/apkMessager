package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.favicon.MigFaviconColorMapping;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.AMu, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21440AMu implements InterfaceC22152Agc {
    public final MigColorScheme A00;
    public final InterfaceC21903AcN A01;
    public final InterfaceC22348Ak9 A02;
    public final C168107tg A03;
    public final boolean A04;

    @NeverInline
    public C21440AMu(MigColorScheme migColorScheme, InterfaceC22348Ak9 interfaceC22348Ak9, boolean z) {
        C18P.A1J(migColorScheme, interfaceC22348Ak9);
        this.A00 = migColorScheme;
        this.A04 = z;
        this.A02 = interfaceC22348Ak9;
        this.A01 = AnonymousClass709.A08;
        this.A03 = new C168107tg();
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0H(c44101wk, 0, interfaceC21908AcS);
        if (!this.A03.BZY(interfaceC21908AcS, i)) {
            return null;
        }
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        List list2 = ((C6BV) interfaceC164647mX).A00;
        C138526eC c138526eC = (C138526eC) C272118f.A01(49496);
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        boolean zA1S = AnonymousClass001.A1S(abstractC187088rA.B09(AM9.A00));
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c44101wk);
        anonymousClass837A05.A2R(this.A00);
        C83K c83kA00 = C83J.A00(EnumC34131dQ.A2j, MigFaviconColorMapping.A0H, MigFaviconColorMapping.A0B);
        AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
        anonymousClass835.A0F = c83kA00;
        anonymousClass835.A0P = ((Doc) list2.get(0)).A03;
        anonymousClass835.A0D = (zA1S && abstractC187088rA.A0F) ? C29V.A0G : C29V.A09;
        anonymousClass835.A04 = 3;
        anonymousClass835.A0O = c138526eC.A01((int) ((Doc) list2.get(0)).A01);
        anonymousClass835.A0C = zA1S ? abstractC187088rA.A0F ? C29V.A0G : C29V.A09 : C29V.A0B;
        anonymousClass835.A03 = 3;
        anonymousClass837A05.A0p(240.0f);
        anonymousClass835.A0H = AnonymousClass833.A00(new C28263DSj(fbUserSessionA0G, (Doc) list2.get(0), this, zA1S));
        anonymousClass835.A0a = this.A04;
        if (zA1S) {
            anonymousClass835.A02 = this.A02.AzL(context, interfaceC164647mX);
        }
        return anonymousClass837A05.A2N();
    }
}
