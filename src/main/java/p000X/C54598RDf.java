package p000X;

import java.nio.charset.Charset;
import redex.C$StoreFenceHelper;

/* renamed from: X.RDf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54598RDf implements InterfaceC55565RkY {
    public static final InterfaceC55831RqW A01 = new C54593RDa();
    public final InterfaceC55831RqW A00;

    public C54598RDf() {
        C54594RDb c54594RDb = C54594RDb.A00;
        InterfaceC55831RqW interfaceC55831RqW = A01;
        QYT qyt = QYT.A02;
        InterfaceC55831RqW[] interfaceC55831RqWArr = {c54594RDb, interfaceC55831RqW};
        RDZ rdz = new RDZ();
        rdz.A00 = interfaceC55831RqWArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Charset charset = AbstractC53327QCj.A00;
        this.A00 = rdz;
    }
}
