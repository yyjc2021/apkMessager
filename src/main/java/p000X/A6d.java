package p000X;

import android.app.Activity;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class A6d implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f708$t;
    public final Object A00;
    public final Object A01;

    public A6d(Object obj, Object obj2, int i) {
        this.f708$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C6W3 c6w3;
        FbUserSession fbUserSession;
        String str;
        InterfaceC22288Aj8 interfaceC22288Aj8A0m;
        String str2;
        switch (this.f708$t) {
            case 0:
                C24750yX.A0G(dialogInterface, 0);
                AbstractC93754aD.A0I(((C200649fQ) this.A01).A03).post((Runnable) this.A00);
                dialogInterface.dismiss();
                break;
            case 1:
                c6w3 = (C6W3) this.A00;
                fbUserSession = (FbUserSession) this.A01;
                str = "YES_BOUGHT";
                C6W3.A01(fbUserSession, c6w3, str);
                C6W3.A00(fbUserSession, c6w3);
                break;
            case 2:
                c6w3 = (C6W3) this.A00;
                fbUserSession = (FbUserSession) this.A01;
                str = "NOT_BOUGHT";
                C6W3.A01(fbUserSession, c6w3, str);
                C6W3.A00(fbUserSession, c6w3);
                break;
            case 3:
                if (i == -2) {
                    interfaceC22288Aj8A0m = AbstractC165627oS.A0m((C273418w) this.A01);
                    str2 = "SCREEN_SHARE_STOP_AVATAR_REJECT";
                } else if (i == -1) {
                    ((InterfaceC21968AdR) this.A00).BnF();
                    interfaceC22288Aj8A0m = AbstractC165627oS.A0m((C273418w) this.A01);
                    str2 = "SCREEN_SHARE_STOP_AVATAR_ACCEPT";
                }
                interfaceC22288Aj8A0m.BfP(str2);
                break;
            case 4:
                if (i == -2) {
                    interfaceC22288Aj8A0m = AbstractC165627oS.A0m((C273418w) this.A01);
                    str2 = "SCREEN_SHARE_STOP_COPLAY_AVATAR_REJECT";
                } else if (i == -1) {
                    ((InterfaceC21968AdR) this.A00).BnF();
                    interfaceC22288Aj8A0m = AbstractC165627oS.A0m((C273418w) this.A01);
                    str2 = "SCREEN_SHARE_STOP_COPLAY_AVATAR_ACCEPT";
                }
                interfaceC22288Aj8A0m.BfP(str2);
                break;
            case 5:
                if (i == -2) {
                    interfaceC22288Aj8A0m = AbstractC165627oS.A0m((C273418w) this.A01);
                    str2 = "SCREEN_SHARE_STOP_COPLAY_REJECT";
                } else if (i == -1) {
                    ((InterfaceC21968AdR) this.A00).BnF();
                    interfaceC22288Aj8A0m = AbstractC165627oS.A0m((C273418w) this.A01);
                    str2 = "SCREEN_SHARE_STOP_COPLAY_ACCEPT";
                }
                interfaceC22288Aj8A0m.BfP(str2);
                break;
            default:
                Activity activity = ((GRP) this.A01).A01;
                if (activity != null) {
                    if (!activity.isFinishing() && !activity.isDestroyed()) {
                        dialogInterface.dismiss();
                    }
                    activity.finish();
                    break;
                }
                break;
        }
    }
}
