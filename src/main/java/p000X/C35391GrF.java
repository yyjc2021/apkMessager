package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.GrF, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35391GrF implements InterfaceC36382HQh {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DKn(G3Q g3q) {
        return C18N.A0c();
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DKt(C30246EEu c30246EEu) {
        C24750yX.A0G(c30246EEu, 0);
        C273418w.A0G(this.A02);
        Object objA08 = c30246EEu.A08(new C35407GrX(this.A01, this.A00));
        return objA08 == null ? C18N.A0c() : objA08;
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DL3(Integer num) {
        return C18N.A0c();
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DL5() {
        return C18N.A0c();
    }
}
