package p000X;

import android.content.Context;

/* loaded from: classes10.dex */
public abstract class QBM {
    public static InterfaceC50548OXz A00;

    public static void A00(Context context) {
        if (A00 == null) {
            try {
                A00 = (InterfaceC50548OXz) Class.forName("DefaultLocationProvider").getDeclaredConstructor(Context.class).newInstance(context);
            } catch (Exception e) {
                throw new C55158RbW("GeoAPI is not available. Please register your own location provider.", e);
            }
        }
    }
}
