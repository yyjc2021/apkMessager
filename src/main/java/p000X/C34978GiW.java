package p000X;

import com.facebook.messaging.accountswitch.pagereply.PageAccountSwitchActivity;

/* renamed from: X.GiW */
/* loaded from: classes7.dex */
public final class C34978GiW implements InterfaceC93344Yu {
    public final /* synthetic */ PageAccountSwitchActivity A00;
    public final /* synthetic */ Runnable A01;

    public C34978GiW(PageAccountSwitchActivity pageAccountSwitchActivity, Runnable runnable) {
        this.A00 = pageAccountSwitchActivity;
        this.A01 = runnable;
    }

    @Override // p000X.InterfaceC93344Yu
    public final void BnO() {
        this.A00.A0L.A00 = null;
        this.A01.run();
    }
}
