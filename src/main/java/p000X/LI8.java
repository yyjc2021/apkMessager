package p000X;

import android.os.FileObserver;
import java.io.File;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class LI8 extends FileObserver {
    public int A00;
    public final String A01;
    public final C47982MrX A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LI8(C47982MrX c47982MrX, String str, int i) {
        super(str, 963);
        C24750yX.A0G(c47982MrX, 2);
        this.A01 = str;
        this.A02 = c47982MrX;
        this.A00 = i;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, String str) {
        if ((i & 963) == i) {
            try {
                int i2 = this.A00;
                if (i2 <= 0) {
                    stopWatching();
                    return;
                }
                this.A00 = i2 - 1;
                C47982MrX c47982MrX = this.A02;
                String strA0e = (str == null || str.length() == 0) ? this.A01 : AbstractC44811L6q.A0e(new File(this.A01, str));
                C24750yX.A0G(strA0e, 1);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c47982MrX.A01), "fb_file_utilization");
                if (c62112rgA0A.isSampled()) {
                    String str2 = i != 1 ? i != 2 ? i != 64 ? i != 128 ? i != 256 ? i != 512 ? null : "delete" : "create" : "moved_to" : "moved_from" : "modify" : "access";
                    try {
                        String strA0Z = AbstractC10760Rg.A0Z("data_dir", AbstractC93734aB.A18(strA0e, AnonymousClass001.A0G(c47982MrX.A00.getApplicationInfo().dataDir).getCanonicalPath().length()));
                        c62112rgA0A.A7f("file_event", str2);
                        c62112rgA0A.A7f("path", strA0Z);
                        c62112rgA0A.Beo();
                    } catch (IOException e) {
                        C18960nH.A0H("FBFileMetricsReporter", "logEvent errors", e);
                    }
                }
            } catch (IOException e2) {
                C18960nH.A0H("FileListener", "onEvent errors", e2);
            }
        }
    }
}
