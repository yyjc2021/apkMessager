package p000X;

import android.view.MenuItem;

/* renamed from: X.NcC, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48855NcC implements InterfaceC44204Ksm {
    public final /* synthetic */ LT7 A00;
    public final /* synthetic */ C32991Fgp A01;

    public C48855NcC(LT7 lt7, C32991Fgp c32991Fgp) {
        this.A00 = lt7;
        this.A01 = c32991Fgp;
    }

    @Override // p000X.InterfaceC44204Ksm
    public boolean onMenuItemClick(MenuItem menuItem) {
        C32991Fgp c32991Fgp = this.A01;
        AnonymousClass066.A00(this.A00.A01);
        return c32991Fgp.A01(menuItem);
    }
}
