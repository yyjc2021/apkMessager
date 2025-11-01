package p000X;

import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.AzI */
/* loaded from: classes6.dex */
public final class C23224AzI extends AbstractC27207Cqc {
    public BitSet A00;

    public DHK A00() {
        if (this.A00.nextClearBit(0) < 0) {
            throw AbstractC165607oQ.A0z();
        }
        Map map = this.A02;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA10, entryA13, DHK.A03);
        }
        Map mapA0A = C05A.A0A(map);
        long j = super.A00;
        Boolean bool = this.A01;
        DHK dhk = new DHK();
        dhk.A02 = new C48944Ndo(bool, "com.bloks.www.gen_ai.ai_studio.BloksGenAIStudioHomeScreenQuery", null, mapA0A, linkedHashMapA10, 719983200, j, true);
        dhk.A00 = mapA0A;
        dhk.A01 = linkedHashMapA10;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return dhk;
    }
}
