package p000X;

import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QOC {
    public int A00;
    public TSF A01;
    public final ArrayList A04 = AnonymousClass001.A0u(4);
    public final QET A03 = new QET();
    public boolean A02 = true;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0008  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A00(boolean z) {
        boolean z2;
        if (this.A02) {
            z2 = z;
        }
        this.A02 = z2;
        int i = this.A00;
        if (i <= 0) {
            throw C18O.A0V("depth=", i);
        }
        if (i == 1) {
            ArrayList arrayList = this.A04;
            if (0 < arrayList.size()) {
                arrayList.get(0);
                throw AnonymousClass001.A0R("onActualCommit");
            }
            if (this.A02) {
                QET qet = this.A03;
                QIL qil = QIL.A02;
                QHM qhm = qet.A00;
                PnL pnL = new PnL();
                pnL.A00 = AnonymousClass001.A0v(qhm.A00);
                pnL.A01 = AnonymousClass001.A0v(qhm.A01);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C52588Ppv c52588Ppv = qil.A00;
                C52367Pm5 c52367Pm5 = new C52367Pm5();
                c52367Pm5.A00 = pnL;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                HandlerC51354OrX handlerC51354OrX = c52588Ppv.A01;
                if (handlerC51354OrX == null) {
                    throw AnonymousClass001.A0P("To dispatch asynchronously constructor must be provided a looper");
                }
                C18N.A1C(handlerC51354OrX, c52367Pm5, 1);
            }
            arrayList.clear();
            this.A03.A00 = new QHM();
            this.A01 = null;
            this.A02 = true;
        }
        int i2 = this.A00 - 1;
        this.A00 = i2;
        return i2;
    }
}
