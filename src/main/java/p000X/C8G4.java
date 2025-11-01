package p000X;

import android.view.Window;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;

/* renamed from: X.8G4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8G4 {
    public final /* synthetic */ C8G2 A00;

    public C8G4(C8G2 c8g2) {
        this.A00 = c8g2;
    }

    public void A00() {
        InterfaceC22020AeI interfaceC22020AeI = this.A00.A0L;
        if (interfaceC22020AeI == null) {
            throw AnonymousClass001.A0O();
        }
        ((C8JE) ((InCallActivity) interfaceC22020AeI).A0X.getValue()).A00.setRequestedOrientation(-1);
    }

    public void A01() {
        Object obj = this.A00.A0L;
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        Window window = ((FbFragmentActivity) obj).getWindow();
        if (window == null) {
            throw AnonymousClass001.A0O();
        }
        window.clearFlags(128);
    }
}
