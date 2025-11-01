package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.GTi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class DialogInterfaceOnClickListenerC34453GTi implements DialogInterface.OnClickListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ C33802Fvx A03;
    public final /* synthetic */ C34085G3y A04;
    public final /* synthetic */ C93784aG A05;
    public final /* synthetic */ MigColorScheme A06;

    public DialogInterfaceOnClickListenerC34453GTi(FbUserSession fbUserSession, C273418w c273418w, C41681s6 c41681s6, C33802Fvx c33802Fvx, C34085G3y c34085G3y, C93784aG c93784aG, MigColorScheme migColorScheme) {
        this.A02 = c41681s6;
        this.A00 = fbUserSession;
        this.A04 = c34085G3y;
        this.A01 = c273418w;
        this.A03 = c33802Fvx;
        this.A05 = c93784aG;
        this.A06 = migColorScheme;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C41681s6 c41681s6 = this.A02;
        C32039Exz.A05(c41681s6);
        C32886Fe0 c32886Fe0 = (C32886Fe0) C273418w.A0D(this.A01);
        FbUserSession fbUserSession = this.A00;
        c32886Fe0.A00(fbUserSession, new Gm4(0, fbUserSession, this.A05, c41681s6, this.A03, this.A06), this.A04.A03);
    }
}
