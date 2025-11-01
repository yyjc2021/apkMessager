package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5C4 */
/* loaded from: classes4.dex */
public final class C5C4 implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A0G();
        c49312FhA05.A2T(ImageView.ScaleType.CENTER_CROP);
        c49312FhA05.A2S(((C5C5) interfaceC162277iT).A00);
        float fA00 = C5CC.A00(C0RG.A0N);
        c49312FhA05.A0a(fA00);
        c49312FhA05.A0p(fA00);
        return c49312FhA05.A2N();
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5C5.class;
    }
}
