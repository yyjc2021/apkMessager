package p000X;

import android.graphics.Bitmap;
import java.io.File;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R6U implements InterfaceC55864RrI {
    public final /* synthetic */ R6F A00;
    public final /* synthetic */ InterfaceC55916RsK A01;
    public final /* synthetic */ RBR A02;
    public final /* synthetic */ File A03;

    public R6U(R6F r6f, InterfaceC55916RsK interfaceC55916RsK, RBR rbr, File file) {
        this.A01 = interfaceC55916RsK;
        this.A03 = file;
        this.A02 = rbr;
        this.A00 = r6f;
    }

    @Override // p000X.InterfaceC55864RrI
    public void Bry(Bitmap bitmap, long j) {
        InterfaceC55916RsK interfaceC55916RsK = this.A01;
        C52469Pnt c52469Pnt = new C52469Pnt();
        c52469Pnt.A00 = j;
        c52469Pnt.A01 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC55916RsK.Brz(bitmap, c52469Pnt);
        if (this.A03 == null) {
            interfaceC55916RsK.Bta();
            this.A02.A0A.AyT().Com(0, this.A00);
        }
    }

    @Override // p000X.InterfaceC55864RrI
    public void C3K(Exception exc) {
        this.A01.C3K(exc);
        this.A02.A0A.AyT().Com(0, this.A00);
    }

    @Override // p000X.InterfaceC55864RrI
    public void CJs(File file, long j) {
        InterfaceC55916RsK interfaceC55916RsK = this.A01;
        C52469Pnt c52469Pnt = new C52469Pnt();
        c52469Pnt.A00 = j;
        c52469Pnt.A01 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC55916RsK.CJt(c52469Pnt, file);
        interfaceC55916RsK.Bta();
        this.A02.A0A.AyT().Com(0, this.A00);
    }
}
