package p000X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;

/* renamed from: X.Osl */
/* loaded from: classes10.dex */
public final class C51410Osl extends AbstractC12040Wu {
    public final /* synthetic */ FrameLayout A00;
    public final /* synthetic */ Fragment A01;
    public final /* synthetic */ C51327Oqf A02;

    public C51410Osl(FrameLayout frameLayout, Fragment fragment, C51327Oqf c51327Oqf) {
        this.A02 = c51327Oqf;
        this.A01 = fragment;
        this.A00 = frameLayout;
    }

    @Override // p000X.AbstractC12040Wu
    public void A05(View view, Fragment fragment, C0X0 c0x0) {
        if (fragment == this.A01) {
            c0x0.A1H(this);
            C51327Oqf.A02(view, this.A00);
        }
    }
}
