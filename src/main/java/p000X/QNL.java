package p000X;

import java.io.File;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QNL {
    public final File A00;
    public final String A01;

    public QNL(File file, String str) {
        C24750yX.A0G(str, 2);
        this.A00 = file;
        this.A01 = str;
    }

    public final QRb A00(C52816Ptu c52816Ptu) {
        C24750yX.A0G(c52816Ptu, 0);
        File file = this.A00;
        String str = this.A01;
        QRb qRb = new QRb();
        qRb.A03 = str;
        qRb.A00 = c52816Ptu;
        qRb.A01 = AnonymousClass001.A0F(file, "media_accuracy");
        qRb.A02 = AbstractC10760Rg.A0M(str, '_');
        qRb.A04 = AbstractC165607oQ.A1B();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qRb;
    }
}
