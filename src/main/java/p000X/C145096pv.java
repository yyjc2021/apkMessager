package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.video.exoserviceclient.FbVpsController;

/* renamed from: X.6pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145096pv implements InterfaceC30531Og {
    public final FbUserSession A00;

    public C145096pv(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
            throw C18P.A0c(str);
        }
        InterfaceC88614Az interfaceC88614Az = (InterfaceC88614Az) C272118f.A01(147528);
        final C273418w c273418wA00 = C273518x.A00(49291);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        Runnable runnable = new Runnable() { // from class: X.6pw
            public static final String __redex_internal_original_name = "StartVideoPlayerServiceEventHandler$onCreate$1";

            @Override // java.lang.Runnable
            public final void run() {
                ((FbVpsController) c273418wA00.A00.get()).A0D();
            }
        };
        Integer num = C0RG.A01;
        interfaceC88614Az.DDo(num, num, runnable, "Video Player Service");
    }
}
