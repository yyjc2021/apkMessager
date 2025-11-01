package p000X;

import android.os.Looper;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QIL {
    public static final QIL A02;
    public C52588Ppv A00;
    public ArrayList A01;

    static {
        Looper mainLooper = Looper.getMainLooper();
        QIL qil = new QIL();
        qil.A01 = AnonymousClass001.A0t();
        C52588Ppv c52588Ppv = new C52588Ppv();
        c52588Ppv.A00 = mainLooper;
        c52588Ppv.A01 = mainLooper == null ? null : new HandlerC51354OrX(mainLooper, c52588Ppv);
        c52588Ppv.A02 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qil.A00 = c52588Ppv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = qil;
    }
}
