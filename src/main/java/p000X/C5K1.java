package p000X;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* renamed from: X.5K1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5K1 implements Runnable {
    public static final String __redex_internal_original_name = "TimedMicroStorage$read$1";
    public final /* synthetic */ C111255Jn A00;
    public final /* synthetic */ C5K0 A01;

    public C5K1(C111255Jn c111255Jn, C5K0 c5k0) {
        this.A00 = c111255Jn;
        this.A01 = c5k0;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        C111255Jn c111255Jn = this.A00;
        c111255Jn.A04.set(true);
        try {
            File fileA00 = C111255Jn.A00(c111255Jn);
            if (fileA00 == null || !fileA00.exists()) {
                this.A01.A00(new byte[0]);
                return;
            }
            FileInputStream fileInputStream = new FileInputStream(C111255Jn.A00(c111255Jn));
            try {
                byte[] bArrA01 = AbstractC112445Ot.A01(new BufferedInputStream(fileInputStream));
                C5K0 c5k0 = this.A01;
                if (bArrA01 == null) {
                    C24750yX.A0F(bArrA01);
                }
                c5k0.A00(bArrA01);
            } finally {
                fileInputStream.close();
            }
        } catch (IOException e) {
            C18960nH.A0R(C111255Jn.A07, e, "Cannot read from storage file");
            this.A01.A00(new byte[0]);
        }
    }
}
