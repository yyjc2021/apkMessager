package p000X;

import java.io.File;

/* loaded from: classes9.dex */
public final class L9Q {
    public final File A00;
    public final boolean A01;

    public L9Q(File file, boolean z) {
        this.A00 = file;
        this.A01 = z;
    }

    public void A00() {
        if (this.A01) {
            this.A00.delete();
        }
    }
}
