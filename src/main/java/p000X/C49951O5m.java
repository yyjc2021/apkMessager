package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.O5m, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49951O5m implements InterfaceC50493OVg {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC50452OTi A01;
    public final /* synthetic */ Function0 A02;

    public C49951O5m(FbUserSession fbUserSession, InterfaceC50452OTi interfaceC50452OTi, Function0 function0) {
        this.A02 = function0;
        this.A01 = interfaceC50452OTi;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC50493OVg
    public final void Csx(int i) {
        this.A02.invoke();
        this.A01.Bvm(this.A00);
    }
}
