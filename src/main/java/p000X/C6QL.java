package p000X;

import android.graphics.BitmapFactory;
import java.nio.ByteBuffer;

/* renamed from: X.6QL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QL extends C58364TBq implements InterfaceC162237iP {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC162237iP
    public void AMd(int i, ByteBuffer byteBuffer) {
        Sf3 sf3;
        int iA00 = C6Q8.A00(byteBuffer, i, 0);
        if (iA00 != 0) {
            InterfaceC162237iP interfaceC162237iP = (InterfaceC162237iP) C6Q7.class.newInstance();
            interfaceC162237iP.AMd(iA00, byteBuffer);
            sf3 = interfaceC162237iP;
        } else {
            sf3 = null;
        }
        Sf3 sf32 = sf3;
        if (sf32 == null) {
            throw AnonymousClass001.A0L("bitmap size cannot be null");
        }
        this.A01 = sf32;
        byte[] bArrA04 = C6Q8.A04(byteBuffer, i, 1);
        if (bArrA04 == null) {
            throw AnonymousClass001.A0L("bitmap content cannot be null");
        }
        this.A00 = BitmapFactory.decodeByteArray(bArrA04, 0, bArrA04.length);
        C6Q8.A03(byteBuffer, i, 2);
    }
}
