package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.Jzx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42240Jzx implements View.OnClickListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C37518HsD A01;
    public final /* synthetic */ Emoji A02;
    public final /* synthetic */ C201289gp A03;
    public final /* synthetic */ boolean A04;

    public ViewOnClickListenerC42240Jzx(FbUserSession fbUserSession, C37518HsD c37518HsD, Emoji emoji, C201289gp c201289gp, boolean z) {
        this.A01 = c37518HsD;
        this.A02 = emoji;
        this.A04 = z;
        this.A03 = c201289gp;
        this.A00 = fbUserSession;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(582718266);
        C37518HsD c37518HsD = this.A01;
        C27568Cxm c27568Cxm = c37518HsD.A08;
        if (c27568Cxm != null) {
            c27568Cxm.A00(this.A02);
        }
        if (this.A04) {
            this.A03.A01(((InterfaceC77103i2) c37518HsD.A04.get()).BEL(this.A02));
        }
        c37518HsD.A09.A07();
        C0DX.A0B(799407833, iA05);
    }
}
