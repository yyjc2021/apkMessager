package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.location.foreground.ForegroundLocationFrameworkController;

/* renamed from: X.GzX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC35704GzX implements InterfaceC09450Kv {
    public final /* synthetic */ ForegroundLocationFrameworkController A00;

    public AbstractC35704GzX(ForegroundLocationFrameworkController foregroundLocationFrameworkController) {
        this.A00 = foregroundLocationFrameworkController;
    }

    public abstract void A00(Context context, Intent intent);

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00 = C0D8.A00(1679850560);
        AbstractC93764aE.A13(context, intent, c0nl);
        C1BN.A0A();
        if (!C18N.A1X(C1CO.A03(), 72342947372213543L) ? !(!AbstractC93754aD.A1X(this.A00.A08) || c0nl.isInitialStickyBroadcast()) : !(c0nl.isInitialStickyBroadcast() || !AbstractC93754aD.A1X(this.A00.A08))) {
            A00(context, intent);
        }
        C0D8.A01(119187290, iA00);
    }
}
