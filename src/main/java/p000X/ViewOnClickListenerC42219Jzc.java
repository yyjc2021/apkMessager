package p000X;

import android.os.Build;
import android.view.View;
import android.widget.PopupMenu;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Jzc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42219Jzc implements View.OnClickListener {
    public final FbUserSession A00;
    public final /* synthetic */ KCQ A01;

    public ViewOnClickListenerC42219Jzc(FbUserSession fbUserSession, KCQ kcq) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = kcq;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        KCQ kcq;
        int iA05 = C0DX.A05(-906207731);
        if (Build.VERSION.SDK_INT >= 29) {
            kcq = this.A01;
            if (C18N.A1X(C273418w.A09(kcq.A08), 36319317196946616L)) {
                KCQ.A03(kcq);
                PopupMenu popupMenu = kcq.A03;
                if (popupMenu != null) {
                    popupMenu.show();
                }
            } else {
                kcq = this.A01;
                FbUserSession fbUserSession = this.A00;
                if (KCQ.A04(fbUserSession, kcq)) {
                    ((C27647CzI) C273418w.A0D(kcq.A0B)).A05(kcq.A0F, new C22383Akj(39, fbUserSession, kcq));
                } else {
                    KCQ.A01(fbUserSession, kcq);
                }
            }
        }
        InterfaceC44613KzX interfaceC44613KzX = kcq.A0E;
        if (interfaceC44613KzX != null) {
            interfaceC44613KzX.BQZ();
        }
        C0DX.A0B(1914710352, iA05);
    }
}
