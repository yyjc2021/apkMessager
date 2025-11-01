package p000X;

import android.graphics.drawable.Animatable;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DIB implements InterfaceC44586Kz6 {
    public FbUserSession A00;
    public InterfaceC44586Kz6 A01;

    @Override // p000X.InterfaceC44586Kz6
    public void C4d(String str, Throwable th) {
    }

    @Override // p000X.InterfaceC44586Kz6
    public /* bridge */ /* synthetic */ void C5i(Animatable animatable, Object obj, String str) {
        C24750yX.A0G(str, 0);
        InterfaceC44586Kz6 interfaceC44586Kz6 = this.A01;
        if (interfaceC44586Kz6 != null) {
            interfaceC44586Kz6.C5i(animatable, obj, str);
        }
        if (animatable instanceof C6F9) {
            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36316778871402010L)) {
                C6F9 c6f9 = (C6F9) animatable;
                if (c6f9.isRunning()) {
                    c6f9.stop();
                }
                c6f9.start();
            }
        }
    }

    @Override // p000X.InterfaceC44586Kz6
    public void C9t(String str, Throwable th) {
    }

    @Override // p000X.InterfaceC44586Kz6
    public /* bridge */ /* synthetic */ void C9v(String str, Object obj) {
    }

    @Override // p000X.InterfaceC44586Kz6
    public void COm(String str) {
    }

    @Override // p000X.InterfaceC44586Kz6
    public void CXT(String str, Object obj) {
    }
}
