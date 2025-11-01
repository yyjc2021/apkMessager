package p000X;

import android.content.Context;

/* renamed from: X.Pvv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52933Pvv {
    public static InterfaceC56056Rv4 A00(Context context, boolean z) throws ClassNotFoundException {
        InterfaceC56056Rv4 interfaceC56056Rv4 = InterfaceC56056Rv4.A01;
        try {
            Class<?> cls = Class.forName("com.facebook.cameracore.camerasdk.optic.arcore.PreviewSetupDelegateImpl");
            Class cls2 = Boolean.TYPE;
            return (InterfaceC56056Rv4) cls.getConstructor(Context.class, cls2, cls2).newInstance(context, false, Boolean.valueOf(z));
        } catch (Exception unused) {
            return interfaceC56056Rv4;
        }
    }
}
