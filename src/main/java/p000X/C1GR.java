package p000X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1GR */
/* loaded from: classes2.dex */
public final class C1GR extends C1G3 {
    public final AbstractC70163Jo A01;
    public final C4DJ A02;
    public final String A03;
    public final Map A06 = Collections.synchronizedMap(new HashMap());
    public final Map A05 = Collections.synchronizedMap(new HashMap());
    public final Map A04 = Collections.synchronizedMap(new HashMap());
    public int A00 = 0;
    public final boolean A07 = true;

    public C1GR(AbstractC70163Jo abstractC70163Jo, C4DJ c4dj, String str) {
        this.A01 = abstractC70163Jo;
        this.A03 = str;
        this.A02 = c4dj;
    }

    public static void A00(C1GR c1gr, int i) {
        if (c1gr.A00 != i) {
            c1gr.A06.clear();
            c1gr.A05.clear();
            c1gr.A04.clear();
            c1gr.A00 = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0020 A[PHI: r2
      0x0020: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String), (r2v5 java.lang.String) binds: [B:26:0x002e, B:19:0x0013, B:22:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1G3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A03(int i, int i2) {
        String strA03;
        if (this.A07) {
            A00(this, i2);
            Map map = this.A06;
            Integer numValueOf = Integer.valueOf(i);
            strA03 = (String) map.get(numValueOf);
            if (strA03 != null) {
                this.A02.Bf9(i, i2, this.A03);
            } else {
                strA03 = this.A01.A03(i, i2);
                if (strA03 != null) {
                    map.put(numValueOf, strA03);
                    this.A02.Bf9(i, i2, this.A03);
                }
            }
        } else {
            strA03 = this.A01.A03(i, i2);
            if (strA03 != null) {
            }
        }
        return strA03;
    }
}
