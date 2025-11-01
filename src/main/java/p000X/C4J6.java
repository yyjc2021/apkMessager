package p000X;

import com.google.common.base.Objects;
import com.google.common.collect.CompactHashMap;

/* renamed from: X.4J6, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4J6 extends AbstractC882449f {
    public int A00;
    public final Object A01;
    public final /* synthetic */ CompactHashMap A02;

    public C4J6(final CompactHashMap this$0, int index) {
        this.A02 = this$0;
        Object[] objArr = this$0.A04;
        objArr.getClass();
        this.A01 = objArr[index];
        this.A00 = index;
    }

    public static void A00(C4J6 c4j6) {
        int i = c4j6.A00;
        if (i != -1) {
            CompactHashMap compactHashMap = c4j6.A02;
            if (i < compactHashMap.size()) {
                Object obj = c4j6.A01;
                int i2 = c4j6.A00;
                Object[] objArr = compactHashMap.A04;
                objArr.getClass();
                if (Objects.equal(obj, objArr[i2])) {
                    return;
                }
            }
        }
        c4j6.A00 = CompactHashMap.A00(c4j6.A02, c4j6.A01);
    }
}
