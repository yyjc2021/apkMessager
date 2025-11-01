package p000X;

import android.content.Context;
import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.QCc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53320QCc {
    public static volatile C52738PsW A00;
    public static volatile QYF A01;

    public static QYF A00(Context context) {
        QYF qyf;
        final Context applicationContext = context.getApplicationContext();
        QYF qyf2 = A01;
        if (qyf2 != null) {
            return qyf2;
        }
        synchronized (QYF.class) {
            qyf = A01;
            if (qyf == null) {
                InterfaceC55615Rlc interfaceC55615Rlc = new InterfaceC55615Rlc() { // from class: X.R1N
                    @Override // p000X.InterfaceC55615Rlc
                    public final File Acz() {
                        return AnonymousClass001.A0F(applicationContext.getCacheDir(), "lottie_network_cache");
                    }
                };
                qyf = new QYF();
                qyf.A00 = interfaceC55615Rlc;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A01 = qyf;
            }
        }
        return qyf;
    }
}
