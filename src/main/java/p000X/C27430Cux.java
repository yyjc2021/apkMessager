package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Cux */
/* loaded from: classes6.dex */
public final class C27430Cux {
    public final C273418w A00 = AbstractC22354AkF.A0O();

    public final void A00(Context context, View view, C2ON c2on, FbUserSession fbUserSession, String str, String str2, Function0 function0, boolean z, boolean z2, boolean z3) {
        C18O.A1N(fbUserSession, 2, str2);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        C27862DAx c27862DAx = (C27862DAx) C1C7.A02(null, fbUserSession, 82614);
        C273418w.A0G(this.A00);
        C24750yX.A0I(context, migColorSchemeA0Y);
        C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0Y);
        AbstractC22354AkF.A12(context, c23061AwO, 2132023505);
        AbstractC22354AkF.A11(context, c23061AwO, 2132023502);
        c23061AwO.A0G(new DialogInterfaceOnClickListenerC27866DBg(c2on, c27862DAx, str2, str, function0, z, z2, z3), context.getString(2132023504));
        c23061AwO.A0E(new DBc(c2on, c27862DAx, str2, str, z, z2, z3), context.getString(2132023503));
        c23061AwO.A0K(false);
        c23061AwO.A0H(new DDG(context, view, 1));
        AbstractC22355AkG.A17(c23061AwO);
        C27862DAx.A06(c2on, c27862DAx, AbstractC18180ln.A0g(str), "hide_ai_dialog_shown", str2, C27862DAx.A04(z, z2, z3), C05A.A0E());
    }
}
