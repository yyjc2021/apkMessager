package p000X;

import android.app.ActivityManager;
import android.content.Context;

/* loaded from: classes8.dex */
public final class J7E {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    public void A00() {
        String glEsVersion = ((ActivityManager) this.A01.get()).getDeviceConfigurationInfo().getGlEsVersion();
        try {
            if (Double.parseDouble(glEsVersion) < 2.0d) {
                C18960nH.A0N("VectorMapVoltronDownloadUtil", "Map requires OpenGL ES 2.0 later, current %s", glEsVersion);
            } else {
                AbstractC272018e.A09(this.A02, 82532);
            }
        } catch (Exception e) {
            C18960nH.A0H("VectorMapVoltronDownloadUtil", "Parse GlEsVersion exception", e);
        }
    }
}
