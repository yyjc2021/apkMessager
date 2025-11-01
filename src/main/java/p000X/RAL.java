package p000X;

import android.graphics.Bitmap;
import java.io.File;

/* loaded from: classes10.dex */
public final class RAL implements InterfaceC55916RsK {
    public final InterfaceC55916RsK A00;
    public final /* synthetic */ RBW A01;

    public RAL(InterfaceC55916RsK interfaceC55916RsK, RBW rbw) {
        this.A01 = rbw;
        this.A00 = interfaceC55916RsK;
    }

    @Override // p000X.InterfaceC55916RsK
    public void Brz(Bitmap bitmap, C52469Pnt c52469Pnt) {
        c52469Pnt.A01.put("player_session_id", this.A01.A0s);
        this.A00.Brz(bitmap, c52469Pnt);
    }

    @Override // p000X.InterfaceC55916RsK
    public void Bta() {
        this.A00.Bta();
    }

    @Override // p000X.InterfaceC55916RsK
    public void C3K(Exception exc) {
        this.A00.C3K(exc);
    }

    @Override // p000X.InterfaceC55916RsK
    public void CJt(C52469Pnt c52469Pnt, File file) {
        c52469Pnt.A01.put("player_session_id", this.A01.A0s);
        this.A00.CJt(c52469Pnt, file);
    }
}
