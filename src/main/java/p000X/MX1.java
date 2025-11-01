package p000X;

import java.io.File;

/* loaded from: classes9.dex */
public final class MX1 {
    public C273418w A00;
    public C273418w A01;

    public final void A00() {
        try {
            File[] fileArrListFiles = ((InterfaceC884049y) C273418w.A0D(this.A00)).AZS(1980926205).listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
        } catch (Exception e) {
            ((NP2) C273418w.A0D(this.A01)).A0L("share_media_error", "Exception while clearing media files", e);
        }
    }
}
