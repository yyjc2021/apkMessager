package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.6Q4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6Q4 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4  */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.6Q6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.SHC, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.55P] */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.55P, X.6Q5, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C55P A00(ByteBuffer byteBuffer) throws C79373mT {
        ?? shc;
        C24750yX.A0G(byteBuffer, 0);
        if ("KEYF".length() != 4) {
            if ("KYF3".length() == 4) {
            }
            throw new C79373mT("unrecognized asset format");
        }
        int i = 0;
        while ("KEYF".charAt(i) == ((char) byteBuffer.get(byteBuffer.position() + 4 + i))) {
            i++;
            if (i >= 4) {
                shc = new C6Q5();
                try {
                    ?? c6q6 = new C6Q6();
                    byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBuffer.position();
                    c6q6.AMd(byteBuffer.getInt(iPosition) + iPosition, byteBuffer);
                    c6q6.A00(shc);
                    List list = shc.A01;
                    if (list != null) {
                        AbstractC57168Sha[] abstractC57168ShaArr = new AbstractC57168Sha[list.size()];
                        shc.A05 = abstractC57168ShaArr;
                        shc.A05 = (AbstractC57168Sha[]) shc.A01.toArray(abstractC57168ShaArr);
                        shc.A01 = null;
                        shc.A00 = 0;
                    }
                    List list2 = shc.A00;
                    if (list2 != null) {
                        C58363TBp c58363TBp = shc.A01;
                        if (c58363TBp == null) {
                            c58363TBp = new C58363TBp();
                            shc.A01 = c58363TBp;
                        }
                        c58363TBp.A00 = list2;
                        shc.A00 = null;
                    }
                    if (shc.A03 == null) {
                        shc.A03 = new byte[]{0};
                    }
                    shc.A02 = new HashMap();
                    for (AbstractC57168Sha abstractC57168Sha : shc.A05) {
                        abstractC57168Sha.A02.A02(shc.A02, shc.A04);
                    }
                } catch (Exception e) {
                    throw new C79373mT(e);
                }
            }
        }
        if ("KYF3".length() == 4) {
            int i2 = 0;
            while ("KYF3".charAt(i2) == ((char) byteBuffer.get(byteBuffer.position() + 4 + i2))) {
                i2++;
                if (i2 >= 4) {
                    shc = new SHC();
                    try {
                        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
                        int iPosition2 = byteBuffer.position();
                        shc.AMd(byteBuffer.getInt(iPosition2) + iPosition2, byteBuffer);
                    } catch (Exception e2) {
                        throw new C79373mT(e2);
                    }
                }
            }
        }
        throw new C79373mT("unrecognized asset format");
        return shc;
    }
}
