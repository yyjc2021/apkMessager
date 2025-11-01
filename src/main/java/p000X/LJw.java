package p000X;

import android.view.View;
import android.view.Window;

/* loaded from: classes9.dex */
public abstract class LJw extends AbstractC48850Nc6 {
    @Override // p000X.OSZ
    public void D5s(View view, Window window, C46820MRk c46820MRk, C46820MRk c46820MRk2, boolean z, boolean z2) {
        C0Kh.A00(window, C24750yX.A0U(c46820MRk, c46820MRk2));
        window.setStatusBarColor(z ? c46820MRk.A00 : c46820MRk.A01);
        window.setNavigationBarColor(z2 ? c46820MRk2.A00 : c46820MRk2.A01);
        C11670Vf c11670Vf = new C11670Vf(view, window);
        c11670Vf.A02(!z);
        c11670Vf.A01(!z2);
    }
}
