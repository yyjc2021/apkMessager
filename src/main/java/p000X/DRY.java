package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class DRY implements HPY {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C6Xc A01;
    public final /* synthetic */ DB5 A02;
    public final /* synthetic */ C28565Dct A03;
    public final /* synthetic */ HashMap A04;

    public DRY(FbUserSession fbUserSession, C6Xc c6Xc, DB5 db5, C28565Dct c28565Dct, HashMap map) {
        this.A02 = db5;
        this.A00 = fbUserSession;
        this.A03 = c28565Dct;
        this.A01 = c6Xc;
        this.A04 = map;
    }

    @Override // p000X.HPY
    public void CA3() {
        DB5 db5 = this.A02;
        C28565Dct c28565Dct = this.A03;
        DB5.A05(CKK.A05, this.A01, db5, c28565Dct, this.A04);
    }

    @Override // p000X.HPY
    public void CeO() {
        DB5 db5 = this.A02;
        C28565Dct c28565Dct = this.A03;
        DB5.A05(CKK.A02, this.A01, db5, c28565Dct, this.A04);
    }
}
