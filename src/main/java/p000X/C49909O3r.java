package p000X;

import android.content.Context;
import android.content.IntentFilter;
import redex.C$StoreFenceHelper;

/* renamed from: X.O3r, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49909O3r implements InterfaceC163317kF {
    public InterfaceC163317kF A00;

    @Override // p000X.InterfaceC163317kF
    public final /* bridge */ /* synthetic */ Object DNX() {
        Context context = ((C49910O3s) this.A00).A00.A00;
        if (context == null) {
            throw AnonymousClass001.A0R(C18M.A00(18));
        }
        new C48644NEd("AppUpdateListenerRegistry");
        IntentFilter intentFilter = new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS");
        MTB mtb = new MTB();
        mtb.A02 = AnonymousClass001.A0x();
        mtb.A01 = intentFilter;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        mtb.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mtb;
    }
}
