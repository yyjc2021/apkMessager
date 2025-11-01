package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;

/* loaded from: classes8.dex */
public final class K5H implements InterfaceC75623dM {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C55T A01;
    public final /* synthetic */ String A02;

    public K5H(FbUserSession fbUserSession, C55T c55t, String str) {
        this.A01 = c55t;
        this.A00 = fbUserSession;
        this.A02 = str;
    }

    @Override // p000X.InterfaceC75623dM
    public void Bno() {
        C55T c55t = this.A01;
        C41801sJ c41801sJ = (C41801sJ) AbstractC93734aB.A0S(c55t.A02);
        if (c41801sJ.A00.isPresent()) {
            ((C461520y) c41801sJ.A00.get()).A03.remove(this);
        }
        C55T.A00(c55t, this.A02, C01872._name_removed__res_0x7f18020b);
    }
}
