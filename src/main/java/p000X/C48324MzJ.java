package p000X;

import com.facebook.storage.ionic.fbapps.IonicFBAppConnection;
import java.io.File;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.MzJ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48324MzJ {
    public boolean A00;
    public final MVS A01;

    public C48324MzJ(File file, int i) {
        MVS mvs;
        boolean z = AbstractC38251l8.A03;
        this.A00 = z;
        if (z) {
            mvs = new MVS();
            mvs.A05 = file;
            mvs.A00 = i;
            mvs.A03 = System.currentTimeMillis();
            long jNanoTime = System.nanoTime();
            mvs.A04 = jNanoTime;
            mvs.A02 = jNanoTime;
            mvs.A06 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            mvs = null;
        }
        this.A01 = mvs;
    }

    public final void A00(long j, boolean z) {
        MVS mvs;
        File file;
        String path;
        IonicFBAppConnection ionicFBAppConnection;
        List list;
        int i;
        if (!this.A00 || (mvs = this.A01) == null) {
            return;
        }
        mvs.A01 = j;
        mvs.A06 = z;
        mvs.A02 = System.nanoTime();
        synchronized (this) {
            if (this.A00) {
                if (AbstractC38251l8.A03 && (file = mvs.A05) != null && (path = file.getPath()) != null && path.length() != 0 && (ionicFBAppConnection = AbstractC38251l8.A00) != null) {
                    if (mvs.A00 == 0) {
                        list = ionicFBAppConnection.A07;
                        synchronized (list) {
                            list.add(mvs);
                            i = (list.size() > ionicFBAppConnection.A00 ? 1 : (list.size() == ionicFBAppConnection.A00 ? 0 : -1));
                        }
                    } else {
                        list = ionicFBAppConnection.A08;
                        synchronized (list) {
                            list.add(mvs);
                            i = (list.size() > ionicFBAppConnection.A00 ? 1 : (list.size() == ionicFBAppConnection.A00 ? 0 : -1));
                        }
                    }
                    boolean z2 = i > 0;
                    if (z2) {
                        IonicFBAppConnection.A00(ionicFBAppConnection);
                    }
                }
                this.A00 = false;
            }
        }
    }
}
