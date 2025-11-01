package p000X;

import android.content.Intent;
import com.facebook.base.fragment.NavigableFragment;

/* renamed from: X.NfF */
/* loaded from: classes9.dex */
public final class C49025NfF implements InterfaceC50504OVv {
    public final /* synthetic */ LSz A00;

    public C49025NfF(LSz lSz) {
        this.A00 = lSz;
    }

    @Override // p000X.InterfaceC50504OVv
    public void C5p(Intent intent, NavigableFragment navigableFragment) {
        LSz.A02(intent, this.A00, navigableFragment);
    }

    @Override // p000X.InterfaceC50504OVv
    public boolean COa() {
        return this.A00.A1X();
    }
}
