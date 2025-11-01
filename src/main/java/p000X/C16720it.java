package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.0it, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16720it extends AbstractC16590ig {
    public boolean A00;

    @Override // p000X.AbstractC16590ig
    public AbstractC16610ii A01(List list, int i) {
        C16730iu c16730iu = new C16730iu();
        ((AbstractC16610ii) c16730iu).A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c16730iu.A00 = AnonymousClass001.A0v(list);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c16730iu;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r11.A00 == false) goto L8;
     */
    @Override // p000X.AbstractC16590ig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C16790j0 A02(C0HO c0ho, int i, long j) {
        int i2 = c0ho.A00;
        if (!AnonymousClass001.A1N(i2 & 4)) {
            boolean z = (i2 & 2) != 0;
            int i3 = i2 | 4;
            if (z && this.A00) {
                i3 &= -3;
            }
            long j2 = c0ho.A01 + j;
            Long lValueOf = Long.valueOf(j2);
            Integer numValueOf = Integer.valueOf(i);
            String str = c0ho.A04;
            if (DalvikInternals.mprotect(j2, i, i3) < 0) {
                AbstractC16560id.A02("MprotectOptimization", "Failed to make 0x%x (%d bytes) executable for %s", lValueOf, numValueOf, str);
                return null;
            }
            String str2 = c0ho.A05;
            C16790j0 c16790j0 = new C16790j0();
            c16790j0.A01 = j2;
            c16790j0.A00 = i;
            c16790j0.A05 = str2;
            c16790j0.A02 = j;
            c16790j0.A04 = Integer.valueOf(i2);
            c16790j0.A03 = Integer.valueOf(i3);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c16790j0;
        }
        return null;
    }
}
