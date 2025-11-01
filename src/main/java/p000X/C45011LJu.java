package p000X;

import android.view.View;
import android.view.Window;

/* renamed from: X.LJu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public class C45011LJu extends C45012LJv {
    @Override // p000X.LJw, p000X.OSZ
    public void D5s(View view, Window window, C46820MRk c46820MRk, C46820MRk c46820MRk2, boolean z, boolean z2) {
        boolean zA0Q = C24750yX.A0Q(0, c46820MRk, c46820MRk2);
        C0Kh.A00(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(zA0Q);
        C11670Vf c11670Vf = new C11670Vf(view, window);
        c11670Vf.A02(!z);
        c11670Vf.A01(!z2);
    }
}
