package p000X;

import android.content.Context;
import android.database.ContentObserver;
import android.provider.Settings;

/* loaded from: classes10.dex */
public final class QJX {
    public Context A00;
    public ContentObserver A01;
    public C52834PuD A02;
    public C273418w A03;

    public static final void A00(QJX qjx) {
        ((InterfaceC56152Rwr) R7L.A03(qjx.A02, InterfaceC56152Rwr.A00)).CyR(AbstractC165627oS.A1V(Settings.System.getInt(qjx.A00.getContentResolver(), "accelerometer_rotation", 0)));
    }
}
