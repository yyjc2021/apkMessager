package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class NyC implements InterfaceC162707jE {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ NDY A02;
    public final /* synthetic */ boolean A03;

    public NyC(Activity activity, FbUserSession fbUserSession, NDY ndy, boolean z) {
        this.A02 = ndy;
        this.A01 = fbUserSession;
        this.A03 = z;
        this.A00 = activity;
    }

    @Override // p000X.InterfaceC162707jE
    public /* bridge */ /* synthetic */ Object get() {
        NDY ndy = this.A02;
        NDY.A00(this.A00, this.A01, ndy, this.A03);
        return C0Es.A00;
    }
}
