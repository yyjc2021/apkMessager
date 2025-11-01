package p000X;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QXf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53696QXf {
    public static final void A00(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) it.next();
            EnumC52185Peq enumC52185Peq = EnumC52185Peq.NATIVE_PHOTOSNAPSHOT_SOURCE_ERROR;
            C55173Rbm c55173Rbm = new C55173Rbm(str);
            c55173Rbm.mErrorCode = enumC52185Peq;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractC62992t9.setException(c55173Rbm);
        }
    }

    public final ByteBuffer getDirectByteBuffer(int i) {
        ByteBuffer byteBufferA0l = AbstractC44813L6s.A0l(i);
        C24750yX.A0C(byteBufferA0l);
        return byteBufferA0l;
    }
}
