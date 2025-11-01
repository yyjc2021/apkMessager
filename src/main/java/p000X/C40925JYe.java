package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.JYe */
/* loaded from: classes8.dex */
public final class C40925JYe {
    public final C273418w A01 = C273518x.A00(16691);
    public final C273418w A00 = C18N.A0L();

    public final void A00(Context context, FbUserSession fbUserSession, InterfaceC44417KwL interfaceC44417KwL) {
        C24750yX.A0G(fbUserSession, 0);
        C37329Hno c37329Hno = new C37329Hno(context);
        C37893Hzj c37893Hzj = new C37893Hzj(context);
        c37893Hzj.A0C(false);
        JXT jxt = ((C41804Jnv) c37893Hzj).A01;
        jxt.A0A = c37329Hno;
        jxt.A0K = true;
        DialogC37024HhJ dialogC37024HhJA00 = c37893Hzj.A00();
        String string = context.getString(2132029632);
        String string2 = context.getString(2132029631);
        String string3 = context.getString(2132029630);
        C24750yX.A0F(dialogC37024HhJA00);
        C37329Hno.A00(null, new ViewOnClickListenerC42241Jzy(0, interfaceC44417KwL, this, fbUserSession, dialogC37024HhJA00), new K0A(interfaceC44417KwL, dialogC37024HhJA00, 9), null, null, c37329Hno, null, null, null, null, null, string2, string3, context.getString(2132029629), null, string, "", C01872._name_removed__res_0x7f180278, 0, false, false, false);
        dialogC37024HhJA00.show();
    }

    public final boolean A01() {
        return C18N.A1W(C273418w.A0B(this.A00), C18N.A0T(((AnonymousClass498) AbstractC272018e.A05(69207)).A07));
    }

    public final boolean A02() {
        C1BN.A0A();
        return C273418w.A0B(this.A00).Atr(C18N.A0T(((AnonymousClass498) AbstractC272018e.A05(69207)).A0A), 0) >= C1Vd.A00(JIJ.A00, C1CO.A08(), 3) && ((C40691qE) C273418w.A0D(this.A01)).A06("optout_upgrade_dialog_interstitial");
    }
}
