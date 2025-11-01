package p000X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes5.dex */
public final class ASA implements Runnable {
    public static final String __redex_internal_original_name = "RootCallFragment$showScreenCaptureRestrictedDialog$1$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C8G2 A01;

    public ASA(Context context, C8G2 c8g2) {
        this.A00 = context;
        this.A01 = c8g2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC272018e.A05(68401);
        Context context = this.A00;
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66204);
        C8G2 c8g2 = this.A01;
        C24750yX.A0I(context, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        c23061AwO.A0M(2132032347);
        c23061AwO.A05(2132032346);
        c23061AwO.A09(A6t.A00);
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
        dialogInterfaceC37358HogA0L.show();
        c8g2.A05 = dialogInterfaceC37358HogA0L;
    }
}
