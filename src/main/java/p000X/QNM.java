package p000X;

import android.content.Context;
import android.view.Surface;

/* loaded from: classes10.dex */
public final class QNM {
    public InterfaceC56029Rua A00;
    public boolean A01;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC56024RuU A00(Context context, Surface surface, C53733QZw c53733QZw, C53734QZx c53734QZx, C54044Qmv c54044Qmv, InterfaceC55825RqL interfaceC55825RqL, QRt qRt, QSX qsx) {
        boolean z;
        if (interfaceC55825RqL.BRb()) {
            z = qsx.A1v();
        }
        this.A01 = z;
        return z ? new RBU(context, surface, c53733QZw, c53734QZx, c54044Qmv, interfaceC55825RqL, this, qRt, qsx) : new RBV(context, surface, c53733QZw, c53734QZx, c54044Qmv, interfaceC55825RqL, this, qRt, qsx);
    }
}
