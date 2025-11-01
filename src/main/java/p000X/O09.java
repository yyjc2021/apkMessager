package p000X;

import com.facebook.smartcapture.logging.SmartCaptureLogger;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class O09 implements InterfaceC50481OUs {
    public SmartCaptureLogger A00;
    public Collection A01;

    @Override // p000X.InterfaceC50481OUs
    public void BuQ() {
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            try {
                AbstractC44811L6q.A1O(AnonymousClass001.A0h(it));
            } catch (Exception e) {
                SmartCaptureLogger smartCaptureLogger = this.A00;
                if (smartCaptureLogger != null) {
                    smartCaptureLogger.logError("Unable to delete temp file", e);
                }
            }
        }
    }
}
