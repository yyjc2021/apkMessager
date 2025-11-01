package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Jzn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42230Jzn implements View.OnClickListener {
    public final FbUserSession A00;
    public final /* synthetic */ C39152IhS A01;

    public ViewOnClickListenerC42230Jzn(FbUserSession fbUserSession, C39152IhS c39152IhS) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = c39152IhS;
        this.A00 = fbUserSession;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(-1015574207);
        C39152IhS c39152IhS = this.A01;
        L6R l6r = ((AbstractC36482HUz) c39152IhS).A07;
        if (l6r != null) {
            l6r.D1c(EnumC105054wK.A2g, !l6r.BZT());
            C39152IhS.A00(c39152IhS);
        }
        C0DX.A0B(620469709, iA05);
    }
}
