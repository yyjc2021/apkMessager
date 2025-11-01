package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.DEy */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27925DEy implements View.OnClickListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC881248q A01;
    public final /* synthetic */ C120075lL A02;
    public final /* synthetic */ C27498CwB A03;
    public final /* synthetic */ C24735Bka A04;
    public final /* synthetic */ boolean A05;

    public ViewOnClickListenerC27925DEy(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C120075lL c120075lL, C27498CwB c27498CwB, C24735Bka c24735Bka, boolean z) {
        this.A05 = z;
        this.A04 = c24735Bka;
        this.A00 = fbUserSession;
        this.A01 = interfaceC881248q;
        this.A03 = c27498CwB;
        this.A02 = c120075lL;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(-12763);
        boolean z = this.A05;
        C24735Bka c24735Bka = this.A04;
        FbUserSession fbUserSession = this.A00;
        Context contextA00 = AbstractC480329m.A00(this.A01);
        if (z) {
            C24750yX.A0G(fbUserSession, 0);
            Object objA07 = AbstractC272018e.A07(contextA00, 66274);
            HXU.A00(contextA00);
            GPN.A02(contextA00, AbstractC44889LAi.A00(contextA00, fbUserSession), "APP_SETTINGS", "login_activities", C05A.A07(AbstractC22356AkH.A1b("platform", ConstantsKt.CAMERA_ID_FRONT, C18N.A17("identity_id", objA07))));
        } else {
            C120075lL c120075lL = this.A02;
            C27498CwB c27498CwB = this.A03;
            if (!c120075lL.A01()) {
                c120075lL.A00(new C28047DJs(contextA00, fbUserSession, c27498CwB, c24735Bka));
            } else {
                c27498CwB.A00(fbUserSession, contextA00);
            }
        }
        C0DX.A0B(1248913747, iA05);
    }
}
