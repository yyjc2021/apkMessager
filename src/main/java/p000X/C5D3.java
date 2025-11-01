package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5D3 */
/* loaded from: classes4.dex */
public final class C5D3 implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C5D4 c5d4 = (C5D4) e7d;
        C18P.A1I(c41681s6, c5d4);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A0G();
        c49312FhA05.A2T(ImageView.ScaleType.CENTER_CROP);
        c49312FhA05.A0k(c5d4.A00);
        c49312FhA05.A2S(c5d4.A01);
        float fA00 = C5CC.A00(C0RG.A0N);
        c49312FhA05.A0a(fA00);
        c49312FhA05.A0p(fA00);
        c49312FhA05.A2L(c5d4.A02);
        c49312FhA05.A1B(0);
        return c49312FhA05.A2N();
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C5D4.class;
    }
}
