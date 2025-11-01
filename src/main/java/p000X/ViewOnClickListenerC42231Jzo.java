package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Jzo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42231Jzo implements View.OnClickListener {
    public final FbUserSession A00;
    public final /* synthetic */ C39153IhT A01;

    public ViewOnClickListenerC42231Jzo(FbUserSession fbUserSession, C39153IhT c39153IhT) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = c39153IhT;
        this.A00 = fbUserSession;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int iA05 = C0DX.A05(531079107);
        C24750yX.A0G(view, 0);
        C39153IhT c39153IhT = this.A01;
        L6R l6r = ((AbstractC36482HUz) c39153IhT).A07;
        if (l6r == null) {
            i = 98720887;
        } else {
            View.OnClickListener onClickListener = c39153IhT.A01;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                i = 1562470917;
            } else {
                if (l6r.isPlaying()) {
                    L6R l6r2 = ((AbstractC36482HUz) c39153IhT).A07;
                    C24750yX.A0F(l6r2);
                    l6r2.Cgd(EnumC105054wK.A2g);
                } else {
                    C188728ux c188728ux = c39153IhT.A02;
                    C6J9 c6j9A0E = c39153IhT.A0E();
                    c188728ux.A00(c6j9A0E != null ? c6j9A0E.A03().hashCode() : 0, false);
                    L6R l6r3 = ((AbstractC36482HUz) c39153IhT).A07;
                    C24750yX.A0F(l6r3);
                    l6r3.ChJ(EnumC105054wK.A2g);
                }
                i = -385517950;
            }
        }
        C0DX.A0B(i, iA05);
    }
}
