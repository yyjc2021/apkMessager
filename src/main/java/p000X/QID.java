package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QID {
    public boolean A00;
    public final C53489QJu A01;

    public QID(SerialDescriptor serialDescriptor) {
        long[] jArr;
        C51239Oo3 c51239Oo3 = new C51239Oo3(this, 7);
        C53489QJu c53489QJu = new C53489QJu();
        c53489QJu.A02 = serialDescriptor;
        c53489QJu.A01 = c51239Oo3;
        int iAlP = serialDescriptor.AlP();
        if (iAlP <= 64) {
            c53489QJu.A00 = iAlP != 64 ? (-1) << iAlP : 0L;
            jArr = C53489QJu.A04;
        } else {
            c53489QJu.A00 = 0L;
            int i = (iAlP - 1) >>> 6;
            jArr = new long[i];
            if ((iAlP & 63) != 0) {
                jArr[i - 1] = (-1) << iAlP;
            }
        }
        c53489QJu.A03 = jArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c53489QJu;
    }
}
