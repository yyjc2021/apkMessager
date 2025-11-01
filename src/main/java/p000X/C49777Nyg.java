package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* renamed from: X.Nyg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49777Nyg implements InterfaceC44459Kx1 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ NP2 A01;
    public final /* synthetic */ C48201Mvq A02;

    public C49777Nyg(FbUserSession fbUserSession, NP2 np2, C48201Mvq c48201Mvq) {
        this.A02 = c48201Mvq;
        this.A01 = np2;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC44459Kx1
    public void CGx() {
        QuicksilverWebviewService quicksilverWebviewService;
        NP2 np2 = this.A01;
        EnumC46668MKu enumC46668MKu = EnumC46668MKu.A10;
        C48201Mvq c48201Mvq = this.A02;
        np2.A0B(enumC46668MKu, c48201Mvq.A02, c48201Mvq.A03);
        C47979MrU c47979MrU = c48201Mvq.A00;
        if (c47979MrU != null && (quicksilverWebviewService = c47979MrU.A00.A0M) != null) {
            quicksilverWebviewService.Cmi(c47979MrU.A01, "User cancelled", "USER_INPUT");
        }
        DialogC37024HhJ dialogC37024HhJ = ((JWG) C273418w.A0D(c48201Mvq.A06)).A00;
        if (dialogC37024HhJ != null) {
            dialogC37024HhJ.dismiss();
        }
        C48291Myi c48291Myi = c48201Mvq.A01;
        if (c48291Myi != null) {
            c48291Myi.A00();
        }
    }

    @Override // p000X.InterfaceC44459Kx1
    public void CLL() {
        QuicksilverWebviewService quicksilverWebviewService;
        C48201Mvq c48201Mvq = this.A02;
        ((NjB) c48201Mvq.A04.get()).A01();
        this.A01.A0B(EnumC46668MKu.A0z, c48201Mvq.A02, c48201Mvq.A03);
        C47979MrU c47979MrU = c48201Mvq.A00;
        if (c47979MrU != null && (quicksilverWebviewService = c47979MrU.A00.A0M) != null) {
            quicksilverWebviewService.CsM(c47979MrU.A01, AnonymousClass001.A15());
        }
        DialogC37024HhJ dialogC37024HhJ = ((JWG) C273418w.A0D(c48201Mvq.A06)).A00;
        if (dialogC37024HhJ != null) {
            dialogC37024HhJ.dismiss();
        }
        C48291Myi c48291Myi = c48201Mvq.A01;
        if (c48291Myi != null) {
            c48291Myi.A00();
        }
    }
}
