package p000X;

import android.content.DialogInterface;
import android.webkit.GeolocationPermissions;

/* loaded from: classes9.dex */
public final class NQf implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2801$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public NQf(Object obj, Object obj2, String str, int i) {
        this.f2801$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A02 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f2801$t) {
            case 0:
                ((GeolocationPermissions.Callback) this.A01).invoke(this.A02, false, false);
                break;
            case 1:
                ((GeolocationPermissions.Callback) this.A01).invoke(this.A02, true, false);
                break;
            case 2:
                C69913Ie c69913Ie = (C69913Ie) this.A01;
                c69913Ie.A01 = false;
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c69913Ie.A00;
                if (dialogInterfaceC37358Hog != null) {
                    dialogInterfaceC37358Hog.dismiss();
                }
                c69913Ie.A01 = false;
                ((C49Y) C273418w.A0D(c69913Ie.A03)).Cur(AbstractC76803hP.A03().setAction("com.facebook.LOGOUT_WORK_USER"));
                C47857MpS c47857MpS = (C47857MpS) C273418w.A0D(c69913Ie.A05);
                ((C48326MzL) C273418w.A0D(c47857MpS.A00)).A00(AnonymousClass397.POST_LOGIN_CHECKPOINT, "LOGOUT", this.A02);
                break;
        }
    }
}
