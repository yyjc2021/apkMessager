package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.9S1 */
/* loaded from: classes5.dex */
public final class C9S1 extends C94B {
    public Context A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C94B
    public C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        MigColorScheme migColorSchemeB0P;
        C84Y c84yA2N;
        String strA0t;
        String strA0t2;
        C119085j7 c119085j7A0y;
        String strA15;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(c181488gO, interfaceC22305AjS, c41681s6);
        if (interfaceC187048r6 == null || (migColorSchemeB0P = interfaceC187048r6.B0P()) == null) {
            migColorSchemeB0P = (MigColorScheme) C273318u.A05(this.A00, 66203);
        }
        Context context = this.A00;
        C183248jn c183248jn = (C183248jn) AbstractC165627oS.A12(context, 68378);
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        ThreadKey threadKey = message.A0V;
        C8YU c8yu = c181488gO.A04;
        C24750yX.A0B(c8yu);
        C24750yX.A0G(context, 0);
        AnonymousClass834 anonymousClass834A02 = c183248jn.A02(context, fbUserSession, interfaceC22305AjS, message, c8yu, threadKey, interfaceC187018r0, C183208jj.A01(context, fbUserSession), migColorSchemeB0P, "ReelsXmaComponent", false);
        C138736ef c138736efAyI = interfaceC22305AjS.AyI();
        if (c138736efAyI == null || (c119085j7A0y = c138736efAyI.A0y()) == null || (strA15 = AbstractC165607oQ.A15(c119085j7A0y)) == null) {
            c84yA2N = null;
        } else {
            Context context2 = this.A00;
            float dimension = context2.getResources().getDimension(C01882._name_removed__res_0x7f1900e3) / context2.getResources().getDimension(C01882._name_removed__res_0x7f1900e2);
            C84Z c84zA06 = C84Z.A06(fbUserSession, new C41681s6(context2), migColorSchemeB0P);
            C84Y c84y = c84zA06.A01;
            c84y.A09 = strA15;
            c84y.A00 = dimension;
            c84yA2N = c84zA06.A2N();
        }
        C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
        C0C9 c0c9 = (C0C9) C272118f.A01(284);
        Long lA0g = null;
        if (c118275hOAzx != null) {
            strA0t = c118275hOAzx.A0t(243764420);
            strA0t2 = c118275hOAzx.A0t(-1103796227);
            String strA0t3 = c118275hOAzx.A0t(-1383636348);
            if (strA0t3 != null) {
                lA0g = AbstractC18180ln.A0g(strA0t3);
            }
        } else {
            strA0t = null;
            strA0t2 = null;
        }
        String strA04 = c0c9.A04(lA0g, strA0t, strA0t2, false);
        String strA0q = ((HT4) interfaceC22305AjS).A0q();
        Integer num = C0RG.A00;
        C17700kr c17700kr = C17700kr.A00;
        AbstractC165617oR.A1U(num, 6, c17700kr);
        C9HW c9hw = new C9HW();
        c9hw.A03 = null;
        c9hw.A07 = strA0q;
        c9hw.A05 = strA04;
        c9hw.A00 = c84yA2N;
        c9hw.A01 = anonymousClass834A02;
        c9hw.A02 = num;
        c9hw.A06 = null;
        c9hw.A08 = c17700kr;
        c9hw.A04 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C9N8(new C44101wk(this.A00, null, null, null, 6), migColorSchemeB0P, c9hw, C0RG.A0Y);
    }
}
