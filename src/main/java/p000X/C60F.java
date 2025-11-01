package p000X;

import android.content.Context;
import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.60F, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C60F {
    public static Integer A00 = C0RG.A00;
    public static volatile C52738PsW A01;
    public static volatile QYF A02;

    public static QYF A00(Context context) {
        QYF qyf;
        final Context applicationContext = context.getApplicationContext();
        QYF qyf2 = A02;
        if (qyf2 != null) {
            return qyf2;
        }
        synchronized (QYF.class) {
            qyf = A02;
            if (qyf == null) {
                InterfaceC55615Rlc interfaceC55615Rlc = new InterfaceC55615Rlc() { // from class: X.R1M
                    @Override // p000X.InterfaceC55615Rlc
                    public final File Acz() {
                        return AnonymousClass001.A0F(applicationContext.getCacheDir(), "lottie_network_cache");
                    }
                };
                qyf = new QYF();
                qyf.A00 = interfaceC55615Rlc;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A02 = qyf;
            }
        }
        return qyf;
    }
}
