package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class G2W {
    public final HT8 A00;
    public final FbUserSession A01;
    public final MigColorScheme A02;

    public G2W(Context context, DialogInterface.OnDismissListener onDismissListener, FbUserSession fbUserSession) {
        C18P.A1I(fbUserSession, context);
        this.A01 = fbUserSession;
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        this.A02 = migColorSchemeA0Y;
        ECG.A19(68401);
        C24750yX.A0I(context, migColorSchemeA0Y);
        C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0Y);
        this.A00 = c23061AwO;
        AbstractC22354AkF.A11(context, c23061AwO, 2132031250);
        GUS.A01(c23061AwO, context.getString(2132031249), this, 78);
        c23061AwO.A0H(onDismissListener);
    }
}
