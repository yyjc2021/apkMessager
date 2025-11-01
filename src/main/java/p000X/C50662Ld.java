package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stash.core.Stash;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.2Ld */
/* loaded from: classes2.dex */
public final class C50662Ld implements InterfaceC89584Fv {
    public final FbUserSession A00;
    public final C273418w A01;

    public C50662Ld(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(67578);
    }

    @Override // p000X.InterfaceC89584Fv
    public Stash AMI(int i) {
        return ((C50722Lj) this.A01.A00.get()).A0A(this.A00, i);
    }
}
